package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BusinessCenter
import androidx.compose.material.icons.outlined.CloudQueue
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material.icons.outlined.VideoSettings
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.AccentAdmin
import com.example.ui.theme.AccentAi
import com.example.ui.theme.AccentAppStore
import com.example.ui.theme.AccentBusiness
import com.example.ui.theme.AccentCloud
import com.example.ui.theme.AccentCommunity
import com.example.ui.theme.AccentCreator
import com.example.ui.theme.AccentLearning
import com.example.ui.theme.AccentLive
import com.example.ui.theme.AccentMarket
import com.example.ui.theme.AccentMessenger
import com.example.ui.theme.AccentProductivity
import com.example.ui.theme.AccentReels
import com.example.ui.theme.AccentSearch
import com.example.ui.theme.AccentSecurity
import com.example.ui.theme.AccentSocial
import com.example.ui.theme.AccentWatch

enum class ServiceCategory(val label: String) {
  ALL("All"),
  SOCIAL_MEDIA("Social & Media"),
  AI_WORK("AI & Work"),
  COMMERCE("Commerce"),
  PLATFORM("Platform"),
}

data class UnivoService(
  val id: String,
  val name: String,
  val shortTagline: String,
  val description: String,
  val category: ServiceCategory,
  val phase: Int,
  val readinessLabel: String,
  val icon: ImageVector,
  val accentColor: Color,
  val plannedCapabilities: List<String>,
  val requiredIntegrations: List<String>,
  val isFeatured: Boolean = false,
)

data class DevelopmentPhase(
  val number: Int,
  val title: String,
  val summary: String,
  val status: PhaseStatus,
)

enum class PhaseStatus(val label: String) {
  IN_PROGRESS("Active"),
  PLANNED("Planned"),
}

data class ExternalIntegrationItem(
  val name: String,
  val purpose: String,
  val requiredPhase: String,
  val isConfigured: Boolean,
)

data class CreateOption(
  val id: String,
  val title: String,
  val subtitle: String,
  val phaseLabel: String,
  val serviceId: String,
  val icon: ImageVector,
  val accentColor: Color,
)

object UnivoEcosystemCatalog {

  val services: List<UnivoService> =
    listOf(
      UnivoService(
        id = "social",
        name = "Social",
        shortTagline = "Feed, stories & connections",
        description =
          "Unified social graph featuring personal profiles, rich media posts, reactions, comments, stories, polls, and privacy controls.",
        category = ServiceCategory.SOCIAL_MEDIA,
        phase = 2,
        readinessLabel = "Phase 2",
        icon = Icons.Outlined.Public,
        accentColor = AccentSocial,
        plannedCapabilities =
          listOf(
            "User profiles, avatars & cover banners",
            "Text, photo, multi-image & video posts",
            "Reactions, nested comments & sharing",
            "Stories, highlights, memories & polls",
            "Friends, followers, blocking & reporting",
          ),
        requiredIntegrations = listOf("Firebase Auth", "Cloud Firestore", "Firebase Storage"),
        isFeatured = true,
      ),
      UnivoService(
        id = "messenger",
        name = "Messenger",
        shortTagline = "Chats, voice & video calls",
        description =
          "Secure real-time 1:1 and group messaging with rich media sharing, voice notes, replies, reactions, and WebRTC calling.",
        category = ServiceCategory.SOCIAL_MEDIA,
        phase = 3,
        readinessLabel = "Phase 3",
        icon = Icons.AutoMirrored.Outlined.Chat,
        accentColor = AccentMessenger,
        plannedCapabilities =
          listOf(
            "1:1 & group chats with membership checks",
            "Text, image, video, file & voice messages",
            "Replies, forwarding, reactions & themes",
            "Read receipts, typing & presence status",
            "Voice and video calls via WebRTC",
          ),
        requiredIntegrations =
          listOf("Cloud Firestore", "Firebase Cloud Messaging", "WebRTC Signaling"),
        isFeatured = true,
      ),
      UnivoService(
        id = "reels",
        name = "Reels",
        shortTagline = "Vertical short-form video",
        description =
          "Immersive full-screen vertical video feed engineered for fast streaming, creator discovery, and real-time interaction.",
        category = ServiceCategory.SOCIAL_MEDIA,
        phase = 4,
        readinessLabel = "Phase 4",
        icon = Icons.Outlined.Movie,
        accentColor = AccentReels,
        plannedCapabilities =
          listOf(
            "Vertical swipe feed with smooth preloading",
            "Creator video uploads & hashtags",
            "Likes, comments, shares & saves",
            "Category discovery & creator follows",
            "Content reporting & moderation queue",
          ),
        requiredIntegrations = listOf("Firebase Storage", "Video CDN / Streaming Infra"),
        isFeatured = true,
      ),
      UnivoService(
        id = "watch",
        name = "Watch",
        shortTagline = "Long-form video platform",
        description =
          "Channel-based long-form video hub with playlists, watch history, quality selection, and creator recommendations.",
        category = ServiceCategory.SOCIAL_MEDIA,
        phase = 4,
        readinessLabel = "Phase 4",
        icon = Icons.Outlined.PlayArrow,
        accentColor = AccentWatch,
        plannedCapabilities =
          listOf(
            "Creator channels & video uploads",
            "Playlists, watch history & watch later",
            "Video search, categories & descriptions",
            "Threaded comments & adaptive playback",
          ),
        requiredIntegrations = listOf("Video Streaming CDN", "Cloud Firestore"),
      ),
      UnivoService(
        id = "live",
        name = "Live",
        shortTagline = "Real-time broadcasting",
        description =
          "Live video broadcasting backed by dedicated external streaming infrastructure, viewer chat, reactions, and moderation.",
        category = ServiceCategory.SOCIAL_MEDIA,
        phase = 4,
        readinessLabel = "Phase 4",
        icon = Icons.Outlined.LiveTv,
        accentColor = AccentLive,
        plannedCapabilities =
          listOf(
            "Dedicated external broadcast ingestion",
            "Live viewer counts & chat moderation",
            "Real-time reactions & follower alerts",
            "Creator live analytics dashboard",
          ),
        requiredIntegrations = listOf("External Live Streaming Service", "Cloud Functions"),
      ),
      UnivoService(
        id = "ai",
        name = "UNIVO AI",
        shortTagline = "Multi-modal AI assistant",
        description =
          "Server-secured AI suite covering chat, writing, translation, document/PDF analysis, coding, research, and study coaching.",
        category = ServiceCategory.AI_WORK,
        phase = 5,
        readinessLabel = "Phase 5",
        icon = Icons.Outlined.AutoAwesome,
        accentColor = AccentAi,
        plannedCapabilities =
          listOf(
            "AI Chat, Voice & Writing Assistant",
            "Translation & Content Generation",
            "Image understanding & PDF summarization",
            "Code, Research & Study Tutor modes",
            "Strict credential checks with zero mock outputs",
          ),
        requiredIntegrations = listOf("Firebase AI Logic (Gemini)", "App Check"),
        isFeatured = true,
      ),
      UnivoService(
        id = "market",
        name = "Market",
        shortTagline = "Digital marketplace",
        description =
          "End-to-end buyer and seller marketplace with listings, categories, seller dashboards, reviews, messaging, and verified orders.",
        category = ServiceCategory.COMMERCE,
        phase = 6,
        readinessLabel = "Phase 6",
        icon = Icons.Outlined.Storefront,
        accentColor = AccentMarket,
        plannedCapabilities =
          listOf(
            "Product listings, galleries & search",
            "Buyer-seller messaging & reviews",
            "Order management & seller dashboard",
            "Listing moderation & payment gateway",
          ),
        requiredIntegrations =
          listOf("Configured Payment Provider", "Cloud Firestore", "Firebase Storage"),
        isFeatured = true,
      ),
      UnivoService(
        id = "app_store",
        name = "App Store",
        shortTagline = "Verified app discovery",
        description =
          "Curated application catalog with developer profiles, screenshots, version logs, integrity validation, and user reviews.",
        category = ServiceCategory.COMMERCE,
        phase = 6,
        readinessLabel = "Phase 6",
        icon = Icons.Outlined.Apps,
        accentColor = AccentAppStore,
        plannedCapabilities =
          listOf(
            "Categories, listings & developer pages",
            "Ratings, reviews & version changelogs",
            "Screenshot carousels & update alerts",
            "Verified downloads & integrity checks",
          ),
        requiredIntegrations = listOf("Cloud Storage", "Backend Integrity Verification"),
      ),
      UnivoService(
        id = "learning",
        name = "Learning",
        shortTagline = "Courses, library & quizzes",
        description =
          "Modern education suite combining online courses, PDF e-books, flashcards, quizzes, study groups, and progress tracking.",
        category = ServiceCategory.AI_WORK,
        phase = 7,
        readinessLabel = "Phase 7",
        icon = Icons.Outlined.School,
        accentColor = AccentLearning,
        plannedCapabilities =
          listOf(
            "Structured courses & educational videos",
            "Digital library, PDF reader & e-books",
            "Interactive quizzes & flashcard decks",
            "Study groups, progress & AI tutor",
          ),
        requiredIntegrations = listOf("Cloud Firestore", "Firebase Storage", "AI Logic"),
        isFeatured = true,
      ),
      UnivoService(
        id = "creator_studio",
        name = "Creator Studio",
        shortTagline = "Analytics & monetization",
        description =
          "Professional studio empowering creators with post/video analytics, audience insights, drafts, scheduling, and collaborations.",
        category = ServiceCategory.PLATFORM,
        phase = 8,
        readinessLabel = "Phase 8",
        icon = Icons.Outlined.VideoSettings,
        accentColor = AccentCreator,
        plannedCapabilities =
          listOf(
            "Post & video performance analytics",
            "Audience demographics & growth insights",
            "Content calendar & draft management",
            "Collaborations & monetization eligibility",
          ),
        requiredIntegrations = listOf("Cloud Firestore", "Cloud Functions Analytics"),
      ),
      UnivoService(
        id = "cloud",
        name = "Cloud",
        shortTagline = "Personal cloud workspace",
        description =
          "Secure personal cloud storage for photos, videos, and documents with folder trees, quotas, sharing, and version history.",
        category = ServiceCategory.AI_WORK,
        phase = 7,
        readinessLabel = "Phase 7",
        icon = Icons.Outlined.CloudQueue,
        accentColor = AccentCloud,
        plannedCapabilities =
          listOf(
            "Files, photos, videos & doc folders",
            "Storage quotas & access permissions",
            "Encrypted sharing & search",
            "Sync status & file version history",
          ),
        requiredIntegrations = listOf("Firebase Storage", "Firestore Metadata Rules"),
      ),
      UnivoService(
        id = "productivity",
        name = "Productivity",
        shortTagline = "Notes, tasks & calendar",
        description =
          "All-in-one personal and team workspace uniting notes, documents, reminders, calendar scheduling, tasks, and projects.",
        category = ServiceCategory.AI_WORK,
        phase = 7,
        readinessLabel = "Phase 7",
        icon = Icons.Outlined.TaskAlt,
        accentColor = AccentProductivity,
        plannedCapabilities =
          listOf(
            "Notes, rich docs & quick capture",
            "Calendar events & smart reminders",
            "Task boards & project tracking",
            "Shared team workspaces",
          ),
        requiredIntegrations = listOf("Cloud Firestore", "Local Notification Scheduling"),
      ),
      UnivoService(
        id = "business",
        name = "Business",
        shortTagline = "Pages, catalogs & bookings",
        description =
          "Business management suite featuring verified brand pages, product catalogs, support messaging, bookings, and analytics.",
        category = ServiceCategory.COMMERCE,
        phase = 6,
        readinessLabel = "Phase 6",
        icon = Icons.Outlined.BusinessCenter,
        accentColor = AccentBusiness,
        plannedCapabilities =
          listOf(
            "Business profiles & public brand pages",
            "Catalogs & appointment scheduling",
            "Customer support inbox & CRM",
            "Revenue & engagement dashboards",
          ),
        requiredIntegrations = listOf("Cloud Firestore", "Cloud Functions"),
      ),
      UnivoService(
        id = "community",
        name = "Community",
        shortTagline = "Groups, events & polls",
        description =
          "Dedicated public and private community hubs with events, announcements, polls, role-based admins, and moderation tools.",
        category = ServiceCategory.SOCIAL_MEDIA,
        phase = 8,
        readinessLabel = "Phase 8",
        icon = Icons.Outlined.Groups,
        accentColor = AccentCommunity,
        plannedCapabilities =
          listOf(
            "Public & private membership groups",
            "Community posts, events & polls",
            "Pinned announcements & search",
            "Admin roles & moderation queue",
          ),
        requiredIntegrations = listOf("Cloud Firestore", "Security Rules"),
      ),
      UnivoService(
        id = "search",
        name = "Universal Search",
        shortTagline = "Cross-universe discovery",
        description =
          "Permission-aware unified search across people, posts, videos, reels, groups, products, apps, courses, and communities.",
        category = ServiceCategory.PLATFORM,
        phase = 2,
        readinessLabel = "Local Index",
        icon = Icons.Outlined.Search,
        accentColor = AccentSearch,
        plannedCapabilities =
          listOf(
            "Local Phase 1 service search active now",
            "People, posts, reels & video indexing",
            "Products, apps, courses & groups filters",
            "Paginated permission-aware results",
          ),
        requiredIntegrations = listOf("Search Indexing Service", "Cloud Firestore"),
      ),
      UnivoService(
        id = "security",
        name = "Security Center",
        shortTagline = "Privacy, 2FA & device audit",
        description =
          "Centralized account safety hub covering 2FA, active sessions, login history, privacy controls, reports, and data export.",
        category = ServiceCategory.PLATFORM,
        phase = 9,
        readinessLabel = "Phase 9",
        icon = Icons.Outlined.Security,
        accentColor = AccentSecurity,
        plannedCapabilities =
          listOf(
            "Account recovery & two-factor auth",
            "Device management & login history",
            "Blocked users & report tracking",
            "Data export, deactivation & deletion",
          ),
        requiredIntegrations = listOf("Firebase Auth", "Cloud Functions Audit Logs"),
      ),
      UnivoService(
        id = "admin",
        name = "Admin Dashboard",
        shortTagline = "Server-verified moderation",
        description =
          "Role-gated administration console for Super Admins, Admins, and Moderators with server-verified security claims.",
        category = ServiceCategory.PLATFORM,
        phase = 9,
        readinessLabel = "Phase 9",
        icon = Icons.Outlined.AdminPanelSettings,
        accentColor = AccentAdmin,
        plannedCapabilities =
          listOf(
            "User, post, video & market moderation",
            "App verification & report queues",
            "Super Admin, Admin & Moderator RBAC",
            "Security audit logs & system settings",
          ),
        requiredIntegrations = listOf("Server-Verified Custom Claims", "Cloud Functions"),
      ),
    )

  val featuredServices: List<UnivoService> = services.filter { it.isFeatured }

  val createOptions: List<CreateOption> =
    listOf(
      CreateOption(
        id = "post",
        title = "Social Post",
        subtitle = "Text, photos, polls & public/private visibility",
        phaseLabel = "Phase 2",
        serviceId = "social",
        icon = Icons.Outlined.Public,
        accentColor = AccentSocial,
      ),
      CreateOption(
        id = "reel",
        title = "Short Reel",
        subtitle = "Vertical short video with captions & hashtags",
        phaseLabel = "Phase 4",
        serviceId = "reels",
        icon = Icons.Outlined.Movie,
        accentColor = AccentReels,
      ),
      CreateOption(
        id = "video",
        title = "Watch Video",
        subtitle = "Long-form upload to your creator channel",
        phaseLabel = "Phase 4",
        serviceId = "watch",
        icon = Icons.Outlined.PlayArrow,
        accentColor = AccentWatch,
      ),
      CreateOption(
        id = "live",
        title = "Live Broadcast",
        subtitle = "Start a moderated live stream with viewer chat",
        phaseLabel = "Phase 4",
        serviceId = "live",
        icon = Icons.Outlined.LiveTv,
        accentColor = AccentLive,
      ),
      CreateOption(
        id = "listing",
        title = "Market Listing",
        subtitle = "Publish a product or digital item for sale",
        phaseLabel = "Phase 6",
        serviceId = "market",
        icon = Icons.Outlined.Storefront,
        accentColor = AccentMarket,
      ),
      CreateOption(
        id = "course",
        title = "Learning Course",
        subtitle = "Create lessons, quizzes, flashcards & PDFs",
        phaseLabel = "Phase 7",
        serviceId = "learning",
        icon = Icons.Outlined.School,
        accentColor = AccentLearning,
      ),
      CreateOption(
        id = "note",
        title = "Workspace Note",
        subtitle = "Capture tasks, documents & project ideas",
        phaseLabel = "Phase 7",
        serviceId = "productivity",
        icon = Icons.Outlined.TaskAlt,
        accentColor = AccentProductivity,
      ),
    )

  val phases: List<DevelopmentPhase> =
    listOf(
      DevelopmentPhase(1, "Foundation & Design System", "Project setup, theme engine, navigation, Universe hub, Auth UI & reusable components", PhaseStatus.IN_PROGRESS),
      DevelopmentPhase(2, "Auth, Profiles & Social", "Firebase Auth, Firestore profiles, feed, posts, reactions, stories & blocking", PhaseStatus.PLANNED),
      DevelopmentPhase(3, "Messenger & Calls", "Real-time 1:1 & group chat, voice notes, media sharing & WebRTC calling", PhaseStatus.PLANNED),
      DevelopmentPhase(4, "Reels, Watch & Live", "Short video feed, long-form channels & external live streaming infrastructure", PhaseStatus.PLANNED),
      DevelopmentPhase(5, "UNIVO AI Ecosystem", "Server-secured Gemini AI chat, writing, translation, PDF & code assistants", PhaseStatus.PLANNED),
      DevelopmentPhase(6, "Market, App Store & Business", "Commerce listings, verified downloads, payments & business pages", PhaseStatus.PLANNED),
      DevelopmentPhase(7, "Learning, Cloud & Productivity", "Courses, e-books, quizzes, cloud file folders, notes & tasks", PhaseStatus.PLANNED),
      DevelopmentPhase(8, "Creator Studio & Community", "Analytics dashboards, calendars, groups, events & polls", PhaseStatus.PLANNED),
      DevelopmentPhase(9, "Admin & Security Center", "Server-verified RBAC, moderation queues, 2FA & audit logs", PhaseStatus.PLANNED),
      DevelopmentPhase(10, "Testing & Deployment", "Performance optimization, Robolectric tests, security audit & release", PhaseStatus.PLANNED),
    )

  val integrations: List<ExternalIntegrationItem> =
    listOf(
      ExternalIntegrationItem("Theme Preferences (DataStore)", "Persists Light, Dark & System mode locally", "Phase 1", isConfigured = true),
      ExternalIntegrationItem("Firebase Authentication (Google)", "Google Sign-In via Credential Manager (Email/Password requires manual console toggle)", "Phase 2", isConfigured = true),
      ExternalIntegrationItem("Cloud Firestore", "Named Enterprise DB with zero-trust /users & /profiles rules", "Phase 2", isConfigured = true),
      ExternalIntegrationItem("Firebase Storage", "Photos, videos, documents & cloud folders", "Phase 2", isConfigured = false),
      ExternalIntegrationItem("Firebase Cloud Messaging", "Real-time push alerts for chat & activity", "Phase 3", isConfigured = false),
      ExternalIntegrationItem("Live Streaming / Video CDN", "Adaptive playback & large-scale live broadcasts", "Phase 4", isConfigured = false),
      ExternalIntegrationItem("Firebase AI Logic (Gemini)", "Server-secured multi-modal AI capabilities", "Phase 5", isConfigured = false),
      ExternalIntegrationItem("Payment Provider", "Marketplace checkout & order settlement", "Phase 6", isConfigured = false),
    )

  fun findById(id: String): UnivoService? = services.firstOrNull { it.id == id }
}
