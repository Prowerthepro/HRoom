package com.hroom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Diversity3
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Feed
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HRoomApp()
        }
    }
}

@Composable
fun HRoomApp() {
    MaterialTheme(
        colorScheme = HRoomTheme.colorScheme
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            AppShell()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppShell() {
    var currentDestination by remember { mutableStateOf(AppDestination.Onboarding) }
    val destinations = listOf(
        AppDestination.HRDashboard,
        AppDestination.EmployeeDashboard,
        AppDestination.Community,
        AppDestination.Settings
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = currentDestination.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = {}) {
                        BadgedBox(badge = { Badge { Text("3") } }) {
                            Icon(imageVector = Icons.Default.Notifications, contentDescription = "Notifications")
                        }
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                destinations.forEach { destination ->
                    NavigationBarItem(
                        selected = currentDestination == destination,
                        onClick = { currentDestination = destination },
                        icon = { Icon(destination.icon, contentDescription = destination.title) },
                        label = { Text(destination.shortTitle) }
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (currentDestination) {
                AppDestination.Onboarding -> OnboardingScreen(onContinue = {
                    currentDestination = AppDestination.HRDashboard
                })
                AppDestination.HRDashboard -> HRDashboardScreen()
                AppDestination.EmployeeDashboard -> EmployeeDashboardScreen()
                AppDestination.Community -> CommunityScreen()
                AppDestination.Settings -> SettingsScreen()
            }
        }
    }
}

sealed class AppDestination(val title: String, val shortTitle: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    data object Onboarding : AppDestination("Welcome to HRoom", "Welcome", Icons.Default.Home)
    data object HRDashboard : AppDestination("HR Dashboard", "HR", Icons.Default.Hub)
    data object EmployeeDashboard : AppDestination("Employee Dashboard", "Employee", Icons.Default.Person)
    data object Community : AppDestination("Community", "Community", Icons.Default.Feed)
    data object Settings : AppDestination("Settings", "Settings", Icons.Default.Settings)
}

@Composable
fun OnboardingScreen(onContinue: () -> Unit) {
    val accent = Brush.linearGradient(
        listOf(Color(0xFFE8F1F2), Color(0xFFF3F6FF))
    )
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(accent)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "All-in-one HR workspace",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Google sign-in, role-based access, and a calm, professional space for hiring and collaboration.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Get started with Google", fontWeight = FontWeight.SemiBold)
                    FeatureRow(icon = Icons.Default.Email, title = "Google authentication only", description = "Sign up and log in securely with your Google account.")
                    FeatureRow(icon = Icons.Default.Face, title = "Profile essentials", description = "Name, bio, and gender required. Add age, photo, or company details anytime.")
                    FeatureRow(icon = Icons.Default.Groups, title = "Choose your role", description = "Select Employee or HR to unlock the right tools and dashboards.")
                    Button(onClick = onContinue, modifier = Modifier.fillMaxWidth()) {
                        Text("Continue to dashboard")
                    }
                }
            }
        }
        item {
            SectionHeader(title = "Core pillars")
        }
        items(
            listOf(
                "Recruitment + CV management",
                "AI assistance and smart scheduling",
                "Private HR community and employee community",
                "Security, privacy, and wellbeing controls"
            )
        ) { item ->
            Card(shape = RoundedCornerShape(16.dp)) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.size(12.dp))
                    Text(text = item, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
fun HRDashboardScreen() {
    val priorities = listOf(
        "Review 4 new CVs for Product Designer",
        "Schedule interview with Noor Al-Khatib",
        "Follow up on data analyst shortlist"
    )
    val interviews = listOf(
        InterviewCard("8:30 AM", "Layla M.", "Senior Recruiter", "CV: Shortlisted"),
        InterviewCard("11:00 AM", "Adel K.", "Data Analyst", "CV: Viewed"),
        InterviewCard("2:00 PM", "Rania S.", "People Ops", "CV: Sent")
    )
    val cvInbox = listOf(
        CVInboxItem("Noura El-Sayed", "Marketing Lead", "92% match"),
        CVInboxItem("Tariq Al-Hassan", "Engineering Manager", "88% match"),
        CVInboxItem("Mina Abdel", "People Analytics", "82% match")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            DashboardHero(
                title = "Good morning, Hala",
                subtitle = "AI prioritised today’s focus and highlighted new candidates.",
                cta = "Open AI brief"
            )
        }
        item {
            SectionHeader(title = "AI-generated daily priorities")
            priorities.forEach { priority ->
                FeatureRow(icon = Icons.Default.Lightbulb, title = priority, description = "Tap to update or assign.")
            }
        }
        item {
            SectionHeader(title = "Upcoming interviews")
            interviews.forEach { interview ->
                InterviewCardView(interview)
            }
        }
        item {
            SectionHeader(title = "New CVs ranked by relevance")
            cvInbox.forEach { item ->
                CVInboxCard(item)
            }
        }
        item {
            SectionHeader(title = "Community highlights")
            CommunityHighlightCard()
        }
        item {
            SectionHeader(title = "Gentle reminders")
            ReminderRow("Send feedback to Amal", "Due today")
            ReminderRow("Update hiring plan", "Pending 2 days")
        }
    }
}

@Composable
fun EmployeeDashboardScreen() {
    val status = listOf(
        "Product Designer at EdenLab — Viewed",
        "Talent Ops at Haven — Shortlisted",
        "People Partner at Synk — Sent"
    )
    val interviews = listOf(
        "Thu 3:00 PM — People Partner interview",
        "Mon 10:00 AM — Portfolio review"
    )
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            DashboardHero(
                title = "Welcome back, Omar",
                subtitle = "Your CVs are progressing — stay ready for interviews.",
                cta = "Update profile"
            )
        }
        item {
            SectionHeader(title = "CV status")
            status.forEach { text ->
                FeatureRow(icon = Icons.Default.Inbox, title = text, description = "Track the latest update in your inbox.")
            }
        }
        item {
            SectionHeader(title = "Upcoming interviews")
            interviews.forEach { item ->
                FeatureRow(icon = Icons.Default.CalendarToday, title = item, description = "Meeting link will appear 15 minutes prior.")
            }
        }
        item {
            SectionHeader(title = "Saved job posts")
            FeatureRow(icon = Icons.Default.Work, title = "People Experience Lead", description = "Remote · 2 days ago")
            FeatureRow(icon = Icons.Default.Work, title = "Talent Ops Coordinator", description = "Dubai · Applied")
        }
        item {
            SectionHeader(title = "Profile completeness")
            ProfileCompletionCard(percentage = 78)
        }
    }
}

@Composable
fun CommunityScreen() {
    val hrFeed = listOf(
        CommunityPost("Policy updates", "How are you handling new remote compliance rules?", "HR Community"),
        CommunityPost("Interview kits", "Share your best structured interview templates.", "HR Community")
    )
    val employeeFeed = listOf(
        CommunityPost("CV tips", "How to tailor CVs for People Ops roles.", "Employee Community"),
        CommunityPost("Career advice", "Preparing for behavioral interviews in HR.", "Employee Community")
    )
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            SectionHeader(title = "HR Community (private)")
            hrFeed.forEach { post ->
                CommunityPostCard(post)
            }
        }
        item {
            SectionHeader(title = "Employee Community")
            employeeFeed.forEach { post ->
                CommunityPostCard(post)
            }
        }
        item {
            SectionHeader(title = "Saved threads & knowledge")
            FeatureRow(icon = Icons.Default.Bookmark, title = "Hiring laws", description = "23 curated discussions")
            FeatureRow(icon = Icons.Default.Bookmark, title = "Onboarding", description = "12 playbooks")
            FeatureRow(icon = Icons.Default.Bookmark, title = "Conflict handling", description = "9 expert threads")
        }
    }
}

@Composable
fun SettingsScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionHeader(title = "Account & privacy")
            SettingRow(Icons.Default.Lock, "Private account", "Approval required for profile access")
            SettingRow(Icons.Default.Message, "Direct messages", "Connections only")
            SettingRow(Icons.Default.Report, "Report a problem", "Email asserfarra11@gmail.com")
        }
        item {
            SectionHeader(title = "Security")
            SettingRow(Icons.Default.Shield, "Two-step verification", "Enabled")
            SettingRow(Icons.Default.Verified, "Verified HR account", "Company email verified")
            SettingRow(Icons.Default.Hub, "Audit logs", "Track CV views & AI access")
        }
        item {
            SectionHeader(title = "Notifications & wellbeing")
            SettingRow(Icons.Default.Notifications, "Push notifications", "Custom schedule")
            SettingRow(Icons.Default.Timer, "Screen time", "Daily usage limit: 2h")
        }
        item {
            SectionHeader(title = "Content preferences")
            SettingRow(Icons.Default.Diversity3, "Topics", "Hiring laws, onboarding, culture")
            SettingRow(Icons.Default.ChatBubbleOutline, "Keyword filters", "Optional filters")
            SettingRow(Icons.Default.Feed, "Restricted mode", "Off")
        }
    }
}

@Composable
fun DashboardHero(title: String, subtitle: String, cta: String) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold)
            Text(text = subtitle, style = MaterialTheme.typography.bodyMedium)
            TextButton(onClick = {}) {
                Text(cta)
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
}

@Composable
fun FeatureRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, description: String) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer)
        }
        Spacer(modifier = Modifier.size(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            Text(text = description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
    Spacer(modifier = Modifier.height(10.dp))
    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
}

@Composable
fun InterviewCardView(interview: InterviewCard) {
    Card(shape = RoundedCornerShape(16.dp)) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column(modifier = Modifier.weight(1f)) {
                Text(interview.time, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                Text(interview.candidate, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
                Text(interview.role, style = MaterialTheme.typography.bodySmall)
            }
            Text(
                interview.status,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }
    }
}

@Composable
fun CVInboxCard(item: CVInboxItem) {
    Card(shape = RoundedCornerShape(16.dp)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(item.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
                Text(item.role, style = MaterialTheme.typography.bodySmall)
            }
            Text(
                item.match,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun CommunityHighlightCard() {
    Card(shape = RoundedCornerShape(18.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Anonymous thread: burnout signals", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
            Text("AI clustered 12 posts on healthy scheduling. 3 new responses today.", style = MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = {}) {
                    Text("View thread")
                }
                TextButton(onClick = {}) {
                    Text("Save")
                }
            }
        }
    }
}

@Composable
fun ReminderRow(title: String, subtitle: String) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = Icons.Default.CalendarToday, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.size(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null)
    }
}

@Composable
fun ProfileCompletionCard(percentage: Int) {
    Card(shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Profile completeness", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(percentage / 100f)
                        .height(8.dp)
                        .background(MaterialTheme.colorScheme.primary)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("$percentage% complete", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun SettingRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Card(shape = RoundedCornerShape(16.dp)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.tertiaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null)
            }
            Spacer(modifier = Modifier.size(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                if (subtitle.isNotBlank()) {
                    Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun CommunityPostCard(post: CommunityPost) {
    Card(shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(post.category, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            Text(post.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
            Text(post.summary, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TextButton(onClick = {}) { Text("Open") }
                TextButton(onClick = {}) { Text("Save") }
            }
        }
    }
}

data class InterviewCard(
    val time: String,
    val candidate: String,
    val role: String,
    val status: String
)

data class CVInboxItem(
    val name: String,
    val role: String,
    val match: String
)

data class CommunityPost(
    val category: String,
    val title: String,
    val summary: String
)

object HRoomTheme {
    val colorScheme = androidx.compose.material3.lightColorScheme(
        primary = Color(0xFF4A6D7C),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFDDE7EA),
        onPrimaryContainer = Color(0xFF1C2C33),
        secondary = Color(0xFF7B8C93),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFE6ECEF),
        onSecondaryContainer = Color(0xFF2C3A40),
        tertiary = Color(0xFF64748B),
        onTertiary = Color.White,
        tertiaryContainer = Color(0xFFE1E6F0),
        onTertiaryContainer = Color(0xFF1F2933),
        background = Color(0xFFF7F8FA),
        onBackground = Color(0xFF1B1E1F),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF1B1E1F),
        surfaceVariant = Color(0xFFE9EEF1),
        onSurfaceVariant = Color(0xFF4C5B61)
    )
}
