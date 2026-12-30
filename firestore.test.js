const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validUserPayload(uid, override = {}) {
  const ts = new Date(Date.now() - 1000);
  return {
    userId: uid,
    email: "alice@example.com",
    displayName: "Alice Nova",
    provider: "google",
    accountStatus: "active",
    themeMode: "DARK",
    createdAt: ts,
    updatedAt: ts,
    ...override,
  };
}

function validProfilePayload(uid, override = {}) {
  const ts = new Date(Date.now() - 1000);
  return {
    userId: uid,
    username: "alice_nova",
    displayName: "Alice Nova",
    bio: "Building in UNIVO 3.0",
    visibility: "public",
    followersCount: 0,
    followingCount: 0,
    postsCount: 0,
    createdAt: ts,
    updatedAt: ts,
    ...override,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) await testEnv.cleanup();
});

beforeEach(async () => {
  if (testEnv) await testEnv.clearFirestore();
});

test("Unauthenticated users cannot read or write /users or /profiles", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set(validUserPayload(ALICE_UID))
  );
  await assertFails(unauthDb.collection("profiles").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("profiles").doc(ALICE_UID).set(validProfilePayload(ALICE_UID))
  );
  await assertFails(
    unauthDb.collection("profiles").where("visibility", "==", "public").get()
  );
});

test("Owner can create, read, and partially update /users/{uid}", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const docRef = aliceDb.collection("users").doc(ALICE_UID);

  await assertSucceeds(docRef.set(validUserPayload(ALICE_UID)));
  await assertSucceeds(docRef.get());
  await assertSucceeds(
    docRef.update({
      displayName: "Alice V2",
      themeMode: "LIGHT",
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("User account PII isolation & anti-tampering checks", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validUserPayload(ALICE_UID))
  );

  // Cross-user read/update/delete denied
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      displayName: "Hijacked",
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(bobDb.collection("users").doc(ALICE_UID).delete());

  // Listing /users is always denied
  await assertFails(aliceDb.collection("users").get());

  // Ghost field / privilege escalation blocked
  await assertFails(
    bobDb
      .collection("users")
      .doc(BOB_UID)
      .set(validUserPayload(BOB_UID, { role: "admin" }))
  );

  // Including @DocumentId "id" key blocked
  await assertFails(
    bobDb
      .collection("users")
      .doc(BOB_UID)
      .set(validUserPayload(BOB_UID, { id: BOB_UID }))
  );

  // Future timestamp blocked
  await assertFails(
    bobDb
      .collection("users")
      .doc(BOB_UID)
      .set(validUserPayload(BOB_UID, { createdAt: new Date(Date.now() + 60000) }))
  );

  // Immutable createdAt/email/userId mutations blocked
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      email: "tampered@example.com",
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 200),
      updatedAt: new Date(Date.now() - 200),
    })
  );
});

test("Public profiles: create, filtered list, visibility isolation, and immutable counters", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();

  await assertSucceeds(
    aliceDb.collection("profiles").doc(ALICE_UID).set(validProfilePayload(ALICE_UID))
  );
  await assertSucceeds(
    bobDb
      .collection("profiles")
      .doc(BOB_UID)
      .set(validProfilePayload(BOB_UID, { username: "bob_private", visibility: "friends" }))
  );

  // Bob can read Alice's public profile and query public profiles
  await assertSucceeds(bobDb.collection("profiles").doc(ALICE_UID).get());
  await assertSucceeds(
    bobDb.collection("profiles").where("visibility", "==", "public").get()
  );

  // Unfiltered list query denied
  await assertFails(bobDb.collection("profiles").get());

  // Alice cannot read Bob's friends-only profile
  await assertFails(aliceDb.collection("profiles").doc(BOB_UID).get());

  // Owner can update allowed profile fields
  await assertSucceeds(
    aliceDb.collection("profiles").doc(ALICE_UID).update({
      bio: "Updated UNIVO bio",
      location: "Global",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Owner cannot inflate follower counters or inject ghost field
  await assertFails(
    aliceDb.collection("profiles").doc(ALICE_UID).update({
      followersCount: 9999,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("profiles").doc(ALICE_UID).update({
      isVerified: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Cross-user update denied
  await assertFails(
    bobDb.collection("profiles").doc(ALICE_UID).update({
      bio: "Vandalized",
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("Default deny blocks undeclared collections", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("admins").doc(ALICE_UID).set({ role: "super" }));
  await assertFails(aliceDb.collection("random_collection").doc("x").get());
});
