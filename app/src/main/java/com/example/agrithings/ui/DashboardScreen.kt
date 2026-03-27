package com.example.agrithings.ui
    
    import androidx.compose.foundation.background
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Box
    import androidx.compose.foundation.layout.BoxScope
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.RowScope
    import androidx.compose.foundation.layout.Spacer
    import androidx.compose.foundation.layout.aspectRatio
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.height
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.layout.size
    import androidx.compose.foundation.layout.width
    import androidx.compose.foundation.lazy.LazyColumn
    import androidx.compose.foundation.lazy.LazyRow
    import androidx.compose.foundation.lazy.items
    import androidx.compose.foundation.lazy.itemsIndexed
    import androidx.compose.foundation.shape.CircleShape
    import androidx.compose.foundation.shape.RoundedCornerShape
    import androidx.compose.material.icons.Icons
    import androidx.compose.material.icons.filled.Star
    import androidx.compose.material.icons.outlined.Home
    import androidx.compose.material.icons.outlined.Notifications
    import androidx.compose.material.icons.outlined.Person
    import androidx.compose.material.icons.outlined.Settings
    import androidx.compose.material3.Card
    import androidx.compose.material3.CardDefaults
    import androidx.compose.material3.ExperimentalMaterial3Api
    import androidx.compose.material3.Icon
    import androidx.compose.material3.IconButton
    import androidx.compose.material3.MaterialTheme
    import androidx.compose.material3.NavigationBar
    import androidx.compose.material3.NavigationBarItem
    import androidx.compose.material3.NavigationBarItemDefaults
    import androidx.compose.material3.OutlinedTextField
    import androidx.compose.material3.OutlinedTextFieldDefaults
    import androidx.compose.material3.Scaffold
    import androidx.compose.material3.Surface
    import androidx.compose.material3.Text
    import androidx.compose.material3.TopAppBar
    import androidx.compose.material3.TopAppBarDefaults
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
    import androidx.compose.ui.graphics.vector.ImageVector
    import androidx.compose.ui.text.font.FontWeight
    import androidx.compose.ui.text.style.TextOverflow
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.Dp
    import androidx.compose.ui.unit.dp
    import androidx.compose.ui.unit.sp
    import androidx.compose.ui.layout.ContentScale
    import coil.compose.AsyncImage
    import com.example.agrithings.ui.theme.AGRITHINGSTheme
    
    private data class HighlightArticle(
        val title: String,
        val rating: Double,
        val tag: String,
        val imageKey: String
    )
    
    private data class ArticleSummary(
        val title: String,
        val description: String,
        val imageKey: String
    )
    
    private data class BookmarkEntry(
        val title: String,
        val category: String
    )
    
    private data class ActivitySnapshot(
        val articlesRated: Int,
        val articlesRead: Int
    )
    
    private enum class BottomNavDestination(val label: String, val icon: ImageVector) {
        Home("Home", Icons.Outlined.Home),
        Bookmarks("Bookmarks", Icons.Filled.Star),
        Profile("Profile", Icons.Outlined.Person),
        Settings("Settings", Icons.Outlined.Settings)
    }
    
    private val highlightArticles = listOf(
        HighlightArticle("Top Tips for Growing Healthy Corn", 4.8, "Corn", "corn"),
        HighlightArticle("Soil Health Best Practices", 4.7, "Soil", "soil"),
        HighlightArticle("Regenerative Farming Playbook", 4.9, "Sustainability", "sustainability")
    )
    
    private val latestArticles = listOf(
        ArticleSummary("Effective Pest Management in Crops", "Control outbreaks early with predictive scouting across fields.", "pest"),
        ArticleSummary("Environment", "“A simple guide to help new farmers learn the basics of planting, soil care, and crop growth for a successful start in agriculture.", "environment"),
        ArticleSummary("Urban Farming", "Urban farming promotes growing fresh produce in city spaces using small areas like rooftops, backyards, and containers to create a sustainable and healthy food source..", "urban"),
        ArticleSummary("Crop Care", "Crop care focuses on keeping plants healthy through proper watering, pest control, and soil management to ensure better growth and higher yields.", "cropcare"),
        ArticleSummary("Fertilizer Tips", "Know which fertilizer works best for every crop.", "fertilizer")
    
    )
    
    private val bookmarkEntries = listOf(
        BookmarkEntry("Organic Farming Benefits", "Sustainability"),
        BookmarkEntry("5 Tips for Vegetable Gardening", "Crop Care"),
        BookmarkEntry("Rainwater Harvest Setup", "Water"),
        BookmarkEntry("Seasonal Planting Calendar", "Planning")
    )
    
    private val activitySnapshot = ActivitySnapshot(articlesRated = 21, articlesRead = 32)
    
    private val articleImageUrls = mapOf(
        "corn" to "https://plus.unsplash.com/premium_photo-1664299124175-e2c793325bfa?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&q=80&w=801",
        "soil" to "https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=800&q=80",
        "sustainability" to "https://media.istockphoto.com/id/1439234189/photo/close-up-woman-hand-holding-plant-ecological-sustainable-save-earth-futuristic-concept.jpg?s=612x612&w=0&k=20&c=XyqZg9CbsRA2IZC7G68mJSsDScEiSfXCGSmnChnISNE=",
        "pest" to "https://images.unsplash.com/photo-1530836369250-ef72a3f5cda8?w=800&q=80",
        "environment" to "https://images.unsplash.com/photo-1533576228315-348d91b938f8?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&q=80&w=869",
        "market" to "https://images.unsplash.com/photo-1542838132-92c53300491e?w=800&q=80",
        "urban" to "https://images.unsplash.com/photo-1734111535105-2e4d98e42db5?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&q=80&w=387",
        "cropcare" to "https://images.unsplash.com/photo-1562778380-180f296dd897?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&q=80&w=871",
        "fertilizer" to "https://images.unsplash.com/photo-1637500980709-6e65a6c2418a?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&q=80&w=464"
    )
    
    private val placeholderGradients = listOf(
        listOf(Color(0xFF1B8E5A), Color(0xFF0D5C3D)),
        listOf(Color(0xFF1E6A8F), Color(0xFF0D3E63)),
        listOf(Color(0xFF8B5CF6), Color(0xFF5B21B6)),
        listOf(Color(0xFFF59E0B), Color(0xFFD97706))
    )
    
    @Composable
    fun DashboardScreen(modifier: Modifier = Modifier) {
        var selectedDestination by remember { mutableStateOf(BottomNavDestination.Home) }
        var searchQuery by remember { mutableStateOf("") }
    
        Scaffold(
            modifier = modifier.fillMaxSize(),
            containerColor = Color(0xFFF4F9F2),
            topBar = { DashboardTopBar() },
            bottomBar = {
                DashboardBottomBar(
                    selected = selectedDestination,
                    onSelect = { selectedDestination = it }
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                item { DashboardSearchField(query = searchQuery, onQueryChange = { searchQuery = it }) }
                item { PopularArticlesSection(highlightArticles) }
                item { LatestArticlesSection(latestArticles) }
                item { BookmarksSection(bookmarkEntries) }
                item { RatingsHistorySection(activitySnapshot) }
                item { Spacer(modifier = Modifier.height(72.dp)) }
            }
        }
    }
    
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    private fun DashboardTopBar() {
        TopAppBar(
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(36.dp),
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.2f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("🌱", fontSize = 20.sp)
                        }
                    }
                    Column {
                        Text(
                            text = "AGRITHINGS",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Text(
                            text = "Smart Farming Dashboard",
                            style = MaterialTheme.typography.labelMedium.copy(color = Color(0xFFDAF1DE))
                        )
                    }
                }
            },
            actions = {
                IconButton(onClick = { /* TODO */ }) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = "Notifications",
                        tint = Color.White
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF136A37),
                titleContentColor = Color.White,
                actionIconContentColor = Color.White
            )
        )
    }
    
    @Composable
    private fun DashboardSearchField(query: String, onQueryChange: (String) -> Unit) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp)),
            placeholder = {
                Text("Search agricultural articles...", color = Color(0xFF6B8574))
            },
            leadingIcon = {
                Icon(Icons.Outlined.Home, contentDescription = null, tint = Color(0xFF0F8C46))
            },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF0F8C46),
                unfocusedBorderColor = Color(0xFFB6DCC2),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                cursorColor = Color(0xFF0F8C46)
            )
        )
    }
    
    @Composable
    private fun PopularArticlesSection(items: List<HighlightArticle>) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionHeader("Popular Articles", "View all")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                itemsIndexed(items) { index, article ->
                    PopularArticleCard(article = article)
                }
            }
        }
    }
    
    @Composable
    private fun SectionHeader(title: String, action: String? = null) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            action?.let {
                Text(
                    it,
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = Color(0xFF0F8C46),
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
        }
    }
    
    @Composable
    private fun PopularArticleCard(article: HighlightArticle) {
        Card(
            modifier = Modifier
                .width(240.dp)
                .clip(RoundedCornerShape(28.dp)),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ArticleImagePlaceholder(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f),
                    imageKey = article.imageKey,
                    cornerRadius = 24.dp
                ) {
                    Text(
                        text = article.tag,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(10.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White.copy(alpha = 0.9f))
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color(0xFF0F8C46),
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        article.title,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("★", color = Color(0xFFE7AA2A))
                        Text(
                            String.format("%.1f", article.rating),
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        Text("/5", style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF738C7C)))
                    }
                }
            }
        }
    }
    
    @Composable
    private fun LatestArticlesSection(items: List<ArticleSummary>) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionHeader("Latest Articles", "See more")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                itemsIndexed(items) { index, article ->
                    Card(
                        modifier = Modifier
                            .width(180.dp)
                            .clip(RoundedCornerShape(24.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ArticleImagePlaceholder(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(16f / 11f),
                                imageKey = article.imageKey,
                                cornerRadius = 18.dp
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    article.title,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    article.description,
                                    style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF6D8573)),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Composable
    private fun BookmarksSection(bookmarks: List<BookmarkEntry>) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionHeader("My Bookmarks", "Manage")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(bookmarks) { bookmark ->
                    Card(
                        modifier = Modifier
                            .width(160.dp)
                            .clip(RoundedCornerShape(22.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = Color(0xFF0F8C46)
                            )
                            Text(
                                bookmark.title,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                bookmark.category,
                                style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF6D8573))
                            )
                        }
                    }
                }
            }
        }
    }
    
    @Composable
    private fun RatingsHistorySection(snapshot: ActivitySnapshot) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionHeader("Ratings & History")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ActivityCard(
                    label = "articles rated",
                    value = snapshot.articlesRated,
                    icon = "★"
                )
                ActivityCard(
                    label = "articles read",
                    value = snapshot.articlesRead,
                    icon = "📖"
                )
            }
        }
    }
    
    @Composable
    private fun RowScope.ActivityCard(label: String, value: Int, icon: String) {
        Card(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(24.dp)),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("$icon $value", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                Text(label, style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF6D8372)))
            }
        }
    }
    
    @Composable
    private fun ArticleImagePlaceholder(
        modifier: Modifier,
        imageKey: String,
        cornerRadius: Dp,
        overlayContent: @Composable BoxScope.() -> Unit = {}
    ) {
        Box(
            modifier = modifier.clip(RoundedCornerShape(cornerRadius)),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = articleImageUrls[imageKey.lowercase()],
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            overlayContent()
        }
    }
    
    @Composable
    private fun DashboardBottomBar(
        selected: BottomNavDestination,
        onSelect: (BottomNavDestination) -> Unit
    ) {
        NavigationBar(
            containerColor = Color.White,
            tonalElevation = 6.dp
        ) {
            BottomNavDestination.entries.forEach { item ->
                val isSelected = item == selected
                NavigationBarItem(
                    selected = isSelected,
                    onClick = { onSelect(item) },
                    icon = {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label
                        )
                    },
                    label = {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF0F8C46),
                        selectedTextColor = Color(0xFF0F8C46),
                        indicatorColor = Color(0x330F8C46),
                        unselectedIconColor = Color(0xFF677A6E),
                        unselectedTextColor = Color(0xFF677A6E)
                    )
                )
            }
        }
    }
    
    @Preview(showBackground = true)
    @Composable
    private fun DashboardScreenPreview() {
        AGRITHINGSTheme {
            DashboardScreen()
        }
    }