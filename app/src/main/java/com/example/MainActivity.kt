package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Lottery
import com.example.data.LotteryDataSource
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    contentWindowInsets = WindowInsets.safeDrawing
                ) { innerPadding ->
                    LiquidLotteryApp(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

enum class NavigationTab(val subtitleSi: String, val labelEn: String) {
    RESULTS("ප්‍රතිඵල ලැයිස්තුව", "Results"),
    CHECKER("ප්‍රතිඵල පරීක්‍ෂක", "Ticket Checker"),
    LUCKY_GEN("වාසනා අංක", "Lucky Generator"),
    CONTACT("සම්බන්ධතා", "Contact Info")
}

@Composable
fun LiquidLotteryApp(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()

    var currentTab by remember { mutableStateOf(NavigationTab.RESULTS) }
    var searchQuery by remember { mutableStateOf("") }
    
    // Pulse animation logic for liquid accents
    val infiniteTransition = rememberInfiniteTransition(label = "LiquidGlow")
    val waveOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "WaveOffset"
    )
    val breatheGlow by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "BreatheGlow"
    )

    // Main Layout Frame wrapped in high density light themed layout
    Box(
        modifier = modifier
            .background(HighDensityBg)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            
            // 1. HEADER (High Density M3 Light Style)
            Surface(
                modifier = Modifier
                    .fillMaxWidth(),
                color = HighDensityHeaderBg,
                shadowElevation = 2.dp,
                border = BorderStroke(1.dp, HighDensityBorder.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Circular Avatar based on Spec HTML: w-10 h-10 bg-[#6750A4] rounded-full
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(HighDensityPrimary, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "JPK",
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "JPK ලොතරැයි",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary,
                                    fontFamily = FontFamily.SansSerif,
                                    letterSpacing = (-0.5).sp
                                )
                                Text(
                                    text = "ලොතරැයි ප්රතිඵල කේන්ද්‍රස්ථානය",
                                    fontSize = 11.sp,
                                    color = TextSecondary,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                        
                        // Contact phone pill in header
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable {
                                    val intent = Intent(Intent.ACTION_DIAL).apply {
                                        data = Uri.parse("tel:0766922589")
                                    }
                                    context.startActivity(intent)
                                },
                            color = HighDensityPrimaryContainer,
                            border = BorderStroke(1.dp, HighDensityPrimary.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Phone,
                                    contentDescription = "Call JPK",
                                    tint = HighDensityPrimary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "076 6922589",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = HighDensityPrimary
                                )
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(10.dp))
                    
                    // Official Drawing Date & Agent Info Card matching High Density Cards
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = HighDensityCardBg
                        ),
                        border = BorderStroke(1.dp, HighDensityOutline.copy(alpha = 0.15f)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(LiquidPrimarySoft, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CalendarToday,
                                        contentDescription = "Date",
                                        tint = LiquidPrimary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = LotteryDataSource.dateTextSi,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = LotteryDataSource.dateTextEn,
                                        fontSize = 11.sp,
                                        color = TextSecondary
                                    )
                                }
                            }
                            
                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = LiquidSurfaceVariant.copy(alpha = 0.5f)
                            )
                            
                            // Agent description matches dotted box in the picture
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.VerifiedUser,
                                        contentDescription = "Agent",
                                        tint = LiquidTertiary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "නියෝජිත: ${LotteryDataSource.agentNameSi}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = TextPrimary
                                    )
                                }
                                Text(
                                    text = "JPK Exclusive",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = LiquidTertiary
                                )
                            }
                        }
                    }
                }
            }

            // 2. TABS BAR (Liquid Glass Pill tabs)
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items(NavigationTab.values()) { tab ->
                    val isSelected = tab == currentTab
                    val backgroundTabColor by animateColorAsState(
                        if (isSelected) HighDensityPrimaryContainer else Color.White
                    )
                    val textAndIconColor by animateColorAsState(
                        if (isSelected) HighDensityOnPrimaryContainer else TextSecondary
                    )
                    
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable {
                                haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                                currentTab = tab
                            }
                            .testTag("tab_${tab.name.lowercase()}"),
                        color = backgroundTabColor,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) HighDensityPrimary else HighDensityBorder
                        ),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = when (tab) {
                                    NavigationTab.RESULTS -> Icons.Default.Stars
                                    NavigationTab.CHECKER -> Icons.Default.Search
                                    NavigationTab.LUCKY_GEN -> Icons.Default.AutoAwesome
                                    NavigationTab.CONTACT -> Icons.Default.Info
                                },
                                contentDescription = tab.labelEn,
                                tint = textAndIconColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text(
                                    text = tab.subtitleSi,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textAndIconColor
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // 3. MAIN CONTENT DISPLAY
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                AnimatedContent(
                    targetState = currentTab,
                    transitionSpec = {
                        slideInHorizontally { width -> width / 2 } + fadeIn() togetherWith
                                slideOutHorizontally { width -> -width / 2 } + fadeOut()
                    },
                    label = "TabContentTransition"
                ) { targetTab ->
                    when (targetTab) {
                        NavigationTab.RESULTS -> {
                            ResultsTab(
                                searchQuery = searchQuery,
                                onSearchQueryChange = { searchQuery = it }
                            )
                        }
                        NavigationTab.CHECKER -> {
                            TicketCheckerTab()
                        }
                        NavigationTab.LUCKY_GEN -> {
                            LuckyGeneratorTab()
                        }
                        NavigationTab.CONTACT -> {
                            ContactTab()
                        }
                    }
                }
            }
            
            // High Density Bottom Footer from Spec HTML
            Surface(
                modifier = Modifier
                    .fillMaxWidth(),
                color = HighDensityHeaderBg,
                border = BorderStroke(1.dp, HighDensityOutline.copy(alpha = 0.15f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "📞 076 6922589",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "ජයන්ති මාවත ඉගල, ඇල්පිටිය.",
                        fontSize = 10.sp,
                        color = TextSecondary,
                        lineHeight = 14.sp
                    )
                }
            }
        }
    }
}

// =================== TAB 1: RESULTS LIST ===================
@Composable
fun ResultsTab(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit
) {
    val lotteries = remember { LotteryDataSource.lotteries }
    
    val filteredLotteries = remember(searchQuery) {
        if (searchQuery.isBlank()) {
            lotteries
        } else {
            lotteries.filter {
                it.nameSi.contains(searchQuery, ignoreCase = true) ||
                        it.nameEn.contains(searchQuery, ignoreCase = true) ||
                        it.drawNumber.contains(searchQuery)
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Search Header
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .testTag("search_field"),
            placeholder = { Text("නම හෝ දිනුම් වාරය සොයන්න... (Search lotteries)", color = TextSecondary, fontSize = 13.sp) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = LiquidPrimary) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchQueryChange("") }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear", tint = TextSecondary)
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                focusedBorderColor = LiquidPrimary,
                unfocusedBorderColor = LiquidSurfaceVariant,
                focusedContainerColor = LiquidSurface.copy(alpha = 0.5f),
                unfocusedContainerColor = LiquidSurface.copy(alpha = 0.3f)
            ),
            shape = RoundedCornerShape(24.dp),
            singleLine = true
        )

        if (filteredLotteries.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Empty",
                        tint = TextSecondary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "ගැලපෙන ප්‍රතිඵල කිසිවක් හමු නොවීය.",
                        color = TextSecondary,
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(filteredLotteries, key = { it.id }) { lottery ->
                    LotteryResultCard(lottery = lottery)
                }
            }
        }
    }
}

@Composable
fun LotteryResultCard(lottery: Lottery) {
    val lotteryId = lottery.id
    val isTeal = lotteryId.contains("govisetha", ignoreCase = true)
    val isCoral = lotteryId.contains("wasana", ignoreCase = true) || 
                  lotteryId.contains("jaya", ignoreCase = true) || 
                  lotteryId.contains("sampatha", ignoreCase = true) || 
                  lotteryId.contains("power", ignoreCase = true) || 
                  lotteryId.contains("kapruka", ignoreCase = true)
                  
    val accentColor = when {
        isTeal -> HighDensityTeal
        isCoral -> HighDensityCoral
        else -> HighDensityPrimary
    }
    val accentContainerColor = when {
        isTeal -> HighDensityTealContainer
        isCoral -> HighDensityCoralContainer
        else -> HighDensityPrimaryContainer
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("lottery_${lottery.id}"),
        colors = CardDefaults.cardColors(
            containerColor = HighDensityCardBg
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, HighDensityOutline.copy(alpha = 0.15f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Row 1: Name and Draw Number
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = lottery.nameSi,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentColor
                    )
                    Text(
                        text = lottery.nameEn,
                        fontSize = 11.sp,
                        color = TextSecondary,
                        fontWeight = FontWeight.Medium
                    )
                }
                
                // Draw pill
                Surface(
                    color = HighDensityHeaderBg,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, HighDensityBorder.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "වාරය (Draw)",
                            fontSize = 8.sp,
                            color = TextSecondary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = lottery.drawNumber,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = accentColor
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Row 2: Letters / Signs + Numbers
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                // 1. Draw Letter (e.g. Q) if present
                if (lottery.letter != null) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .background(
                                color = Color.White,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .border(BorderStroke(2.dp, accentColor), RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = lottery.letter,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            color = accentColor
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                }

                // 2. Draw Zodiac sign if present
                if (lottery.zodiac != null) {
                    Box(
                        modifier = Modifier
                            .wrapContentWidth()
                            .height(38.dp)
                            .background(
                                color = Color.White,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .border(BorderStroke(2.dp, accentColor), RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = lottery.zodiac,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = accentColor
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                }

                // 3. Main Draw Numbers
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    lottery.numbers.forEach { num ->
                        // Standard numbers are shown in rounded floating bubbles matching HTML
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(
                                    color = accentContainerColor,
                                    shape = CircleShape
                                )
                                .border(BorderStroke(1.dp, accentColor.copy(alpha = 0.1f)), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = num,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }
                    }
                    
                    // 4. Bonus ball (if exists) matches styled circles from image
                    if (lottery.bonus != null) {
                        val ringColor = if (lottery.bonusColor == "yellow") AlertGold else HighDensityCoral
                        
                        Box(
                            modifier = Modifier
                                .wrapContentWidth()
                                .height(34.dp)
                                .background(
                                    color = ringColor.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(17.dp)
                                )
                                .border(BorderStroke(1.5.dp, ringColor), RoundedCornerShape(17.dp))
                                .padding(horizontal = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = lottery.bonus,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = ringColor
                            )
                        }
                    }
                }
            }
        }
    }
}

// =================== TAB 2: TICKET CHECKER ===================
@Composable
fun TicketCheckerTab() {
    val lotteries = remember { LotteryDataSource.lotteries }
    var selectedLotteryIndex by remember { mutableStateOf(0) }
    
    val currentLottery = lotteries[selectedLotteryIndex]
    
    var enteredDrawNo by remember { mutableStateOf("") }
    var enteredLetter by remember { mutableStateOf("") }
    var enteredZodiac by remember { mutableStateOf("") }
    var num1 by remember { mutableStateOf("") }
    var num2 by remember { mutableStateOf("") }
    var num3 by remember { mutableStateOf("") }
    var num4 by remember { mutableStateOf("") }
    var num5 by remember { mutableStateOf("") }
    var num6 by remember { mutableStateOf("") }
    var enteredBonus by remember { mutableStateOf("") }
    
    var matchResultTitle by remember { mutableStateOf<String?>(null) }
    var matchResultMessage by remember { mutableStateOf<String?>(null) }
    var prizeTier by remember { mutableStateOf<String?>(null) }
    var successChecker by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Text(
            text = "ලොතරැයිපත පරීක්‍ෂා කරමු (Verify Your Ticket)",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = LiquidPrimary,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = LiquidSurface.copy(alpha = 0.8f)),
            border = BorderStroke(1.dp, LiquidSurfaceVariant),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Dropdown Select Lottery
                Text(
                    text = "ලොතරැයි වර්ගය තෝරන්න (Select Lottery)",
                    fontSize = 12.sp,
                    color = TextSecondary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                
                // Horizontal list to choose lottery comfortably with nice items
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(lotteries.size) { index ->
                        val item = lotteries[index]
                        val isPicked = index == selectedLotteryIndex
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
                                    selectedLotteryIndex = index
                                    // Reset inputs on switch
                                    enteredLetter = ""
                                    enteredZodiac = ""
                                    enteredBonus = ""
                                    num1 = ""
                                    num2 = ""
                                    num3 = ""
                                    num4 = ""
                                    num5 = ""
                                    num6 = ""
                                    matchResultTitle = null
                                    matchResultMessage = null
                                    prizeTier = null
                                    successChecker = false
                                }
                                .testTag("pick_${item.id}"),
                            color = if (isPicked) LiquidPrimarySoft else LiquidSurfaceVariant.copy(alpha = 0.5f),
                            border = BorderStroke(1.5.dp, if (isPicked) LiquidPrimary else Color.Transparent),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = item.nameSi,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isPicked) LiquidPrimary else TextSecondary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                // Grid of inputs based on active fields
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Draw Number
                    OutlinedTextField(
                        value = enteredDrawNo,
                        onValueChange = { enteredDrawNo = it },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("input_draw"),
                        label = { Text("වාරය (Draw)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            focusedBorderColor = LiquidPrimary
                        )
                    )

                    // Letter (Optional)
                    if (currentLottery.letter != null) {
                        OutlinedTextField(
                            value = enteredLetter,
                            onValueChange = { enteredLetter = it.uppercase() },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_letter"),
                            label = { Text("අකුර (Letter)") },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedBorderColor = LiquidPrimary
                            ),
                            singleLine = true
                        )
                    }

                    // Zodiac (Optional)
                    if (currentLottery.zodiac != null) {
                        OutlinedTextField(
                            value = enteredZodiac,
                            onValueChange = { enteredZodiac = it },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_zodiac"),
                            label = { Text("ලග්නය (Zodiac)") },
                            placeholder = { Text("සිංහ / තුලා") },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedBorderColor = LiquidPrimary
                            ),
                            singleLine = true
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Number Inputs Header
                val totalNumbersNeeded = currentLottery.numbers.size
                Text(
                    text = "ලොතරැයිපත් අංක $totalNumbersNeeded ඇතුලත් කරන්න (Enter Numbers)",
                    fontSize = 12.sp,
                    color = TextSecondary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )

                // Render matching number of slots dynamically
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val inputs = listOf(
                        Triple(num1, { v: String -> num1 = v }, "n1"),
                        Triple(num2, { v: String -> num2 = v }, "n2"),
                        Triple(num3, { v: String -> num3 = v }, "n3"),
                        Triple(num4, { v: String -> num4 = v }, "n4"),
                        Triple(num5, { v: String -> num5 = v }, "n5"),
                        Triple(num6, { v: String -> num6 = v }, "n6")
                    )

                    for (i in 0 until totalNumbersNeeded) {
                        val item = inputs[i]
                        OutlinedTextField(
                            value = item.first,
                            onValueChange = { if (it.length <= 4) item.second(it) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_${item.third}"),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedBorderColor = LiquidPrimary,
                                unfocusedBorderColor = LiquidSurfaceVariant
                            ),
                            singleLine = true
                        )
                    }
                }

                // Bonus (Optional)
                if (currentLottery.bonus != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "විශේෂ / බෝනස් අංකය (Bonus Ball)",
                        fontSize = 12.sp,
                        color = TextSecondary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    OutlinedTextField(
                        value = enteredBonus,
                        onValueChange = { enteredBonus = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_bonus"),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        placeholder = { Text("උදා: 35") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            focusedBorderColor = LiquidPrimary
                        ),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Submit button
                Button(
                    onClick = {
                        haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                        if (enteredDrawNo.isBlank()) {
                            Toast.makeText(context, "කරුණාකර දිනුම් වාරය ඇතුලත් කරන්න.", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        
                        // Parse entered numbers
                        val enteredNumbers = listOfNotNull(
                            num1.takeIf { it.isNotBlank() },
                            num2.takeIf { it.isNotBlank() },
                            num3.takeIf { it.isNotBlank() },
                            num4.takeIf { it.isNotBlank() },
                            num5.takeIf { it.isNotBlank() },
                            num6.takeIf { it.isNotBlank() }
                        ).map { it.trim().padStart(2, '0') }
                        
                        val officialNumbersFormatted = currentLottery.numbers.map { it.trim().padStart(2, '0') }
                        
                        // Calculate matches
                        val numberMatches = enteredNumbers.filter { officialNumbersFormatted.contains(it) }.size
                        val letterMatches = currentLottery.letter != null && enteredLetter.trim().equals(currentLottery.letter, ignoreCase = true)
                        val zodiacMatches = currentLottery.zodiac != null && enteredZodiac.trim().equals(currentLottery.zodiac, ignoreCase = true)
                        val bonusMatches = currentLottery.bonus != null && enteredBonus.trim().padStart(2, '0') == currentLottery.bonus.trim().padStart(2, '0')

                        successChecker = true
                        
                        // Formulate prize outcomes based on standard rules
                        if (numberMatches == totalNumbersNeeded && (currentLottery.letter == null || letterMatches) && (currentLottery.zodiac == null || zodiacMatches)) {
                            matchResultTitle = "සුපිරි ජයග්‍රහණයක්! (Jackpot Winner!)"
                            matchResultMessage = "ඔබ සියලුම අංක සහ ගැලපීම් නිවැරදිව ලබාගෙන ඇත!"
                            prizeTier = "ලක්ෂ 50 කට අධික මහා කෝටිපති තෑග්ගක්!"
                        } else if (numberMatches >= 3) {
                            matchResultTitle = "දිස්වන ජයග්‍රහණයක්! (Major Prize!)"
                            matchResultMessage = "අංක $numberMatches ක් සහ අනෙකුත් ලක්ෂණ ගැලපේ!"
                            prizeTier = "රුපියල් 25,000/-  හෝ 50,000/- වටිනා ත්‍යාගයකි!"
                        } else if (numberMatches >= 1 || letterMatches || zodiacMatches || bonusMatches) {
                            matchResultTitle = "සුළු ජයග්‍රහණයක්! (Lucky Winner)"
                            val matchParts = mutableListOf<String>()
                            if (numberMatches > 0) matchParts.add("අංක $numberMatches")
                            if (letterMatches) matchParts.add("අකුර")
                            if (zodiacMatches) matchParts.add("ලග්නය")
                            if (bonusMatches) matchParts.add("බෝනස් අංකය")
                            
                            matchResultMessage = "${matchParts.joinToString(" සහ ")} ගැලපීමක් ඇත."
                            prizeTier = "රුපියල් 20/- , 100/- හෝ 500/- දිනා ඇත!"
                        } else {
                            matchResultTitle = "ත්‍යාගයක් නැත (Try Again)"
                            matchResultMessage = "කරුණාකර වෙනත් සීට්ටුවකින් උත්සාහ කරන්න. අද දින ඔබට වාසනාව පතමු!"
                            prizeTier = "නැවත උත්සාහ කරන්න!"
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("submit_checker"),
                    colors = ButtonDefaults.buttonColors(containerColor = LiquidPrimary)
                ) {
                    Text("ප්‍රතිඵලය පරීක්‍ෂා කරන්න (Verify Live)", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Result displays using smooth fade in
        AnimatedVisibility(
            visible = successChecker,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
                    .testTag("checker_output_card"),
                colors = CardDefaults.cardColors(
                    containerColor = if (prizeTier?.contains("නැවත") == true) LiquidSurfaceVariant.copy(alpha = 0.5f) else LiquidPrimarySoft
                ),
                border = BorderStroke(1.5.dp, if (prizeTier?.contains("නැවත") == true) TextSecondary else LiquidPrimary),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = if (prizeTier?.contains("නැවත") == true) Icons.Default.SentimentDissatisfied else Icons.Default.EmojiEvents,
                        contentDescription = "Result Icon",
                        tint = if (prizeTier?.contains("නැවත") == true) TextSecondary else AlertGold,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = matchResultTitle ?: "",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = matchResultMessage ?: "",
                        fontSize = 13.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                    
                    Spacer(modifier = Modifier.height(10.dp))
                    
                    Surface(
                        color = LiquidSurface,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "ඇස්තමේන්තුගත ත්‍යාගය:  ${prizeTier ?: ""}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = LiquidPrimary,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

// =================== TAB 3: LUCKY PICK GENERATOR ===================
@Composable
fun LuckyGeneratorTab() {
    val lotteries = LotteryDataSource.lotteries
    val zodiacs = LotteryDataSource.zodiacs
    
    var pickedLotteryIndex by remember { mutableStateOf(0) }
    var pickedZodiacIndex by remember { mutableStateOf(0) }
    
    var isGenerating by remember { mutableStateOf(false) }
    var generatedNumbers by remember { mutableStateOf<List<String>>(emptyList()) }
    var generatedLetter by remember { mutableStateOf<String?>(null) }
    var generatedBonus by remember { mutableStateOf<String?>(null) }
    
    val scope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "ඔබේ වාසනාවන්ත අංක ජනනය කරමු (Liquid Luck generator)",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = LiquidPrimary,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = LiquidSurface.copy(alpha = 0.8f)),
            border = BorderStroke(1.dp, LiquidSurfaceVariant),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Select Lottery
                Text(
                    text = "ලොතරැයි වර්ගය තෝරන්න (Select Lottery)",
                    fontSize = 12.sp,
                    color = TextSecondary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                LazyRow(
                    modifier = Modifier.padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(lotteries.size) { idx ->
                        val item = lotteries[idx]
                        val isPicked = idx == pickedLotteryIndex
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
                                    pickedLotteryIndex = idx
                                    generatedNumbers = emptyList()
                                    generatedLetter = null
                                    generatedBonus = null
                                }
                                .testTag("luck_lottery_${item.id}"),
                            color = if (isPicked) LiquidPrimarySoft else LiquidSurfaceVariant.copy(alpha = 0.5f),
                            border = BorderStroke(1.5.dp, if (isPicked) LiquidPrimary else Color.Transparent),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = item.nameSi,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isPicked) LiquidPrimary else TextSecondary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                HorizontalDivider(color = LiquidSurfaceVariant, modifier = Modifier.padding(vertical = 8.dp))

                // Select Zodiac
                Text(
                    text = "ඔබේ උපන් ලග්නය තෝරන්න (Select Zodiac / Rashi)",
                    fontSize = 12.sp,
                    color = TextSecondary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                LazyRow(
                    modifier = Modifier.padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(zodiacs.size) { idx ->
                        val (zodiacSi, zodiacEn) = zodiacs[idx]
                        val isPicked = idx == pickedZodiacIndex
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
                                    pickedZodiacIndex = idx
                                    generatedNumbers = emptyList()
                                    generatedLetter = null
                                    generatedBonus = null
                                }
                                .testTag("zodiac_${zodiacEn.lowercase()}"),
                            color = if (isPicked) LiquidPrimarySoft else LiquidSurfaceVariant.copy(alpha = 0.5f),
                            border = BorderStroke(1.5.dp, if (isPicked) LiquidPrimary else Color.Transparent),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = zodiacSi,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isPicked) LiquidPrimary else TextPrimary
                                )
                                Text(
                                    text = zodiacEn,
                                    fontSize = 9.sp,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Generate button with progress oscillation to resemble liquid bubbling
                Button(
                    onClick = {
                        scope.launch {
                            haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                            isGenerating = true
                            generatedNumbers = emptyList()
                            generatedLetter = null
                            generatedBonus = null
                            
                            // Simulate cosmic energy calculation delay
                            delay(1500)
                            
                            val targetLottery = lotteries[pickedLotteryIndex]
                            val listSize = targetLottery.numbers.size
                            
                            // Generate lucky numbers
                            val luckList = mutableListOf<String>()
                            while (luckList.size < listSize) {
                                val randomNum = Random.nextInt(1, 80).toString().padStart(2, '0')
                                if (!luckList.contains(randomNum)) {
                                    luckList.add(randomNum)
                                }
                            }
                            generatedNumbers = luckList.sorted()
                            
                            if (targetLottery.letter != null) {
                                val letters = listOf("Q", "B", "O", "P", "T", "C", "K", "Y", "J", "A", "M", "S")
                                generatedLetter = letters[Random.nextInt(letters.size)]
                            }
                            
                            if (targetLottery.bonus != null) {
                                generatedBonus = Random.nextInt(1, 99).toString().padStart(2, '0')
                            }
                            isGenerating = false
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("submit_lucky_gen"),
                    enabled = !isGenerating,
                    colors = ButtonDefaults.buttonColors(containerColor = LiquidTertiary)
                ) {
                    if (isGenerating) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                    } else {
                        Text("වාසනාවන්ත අංක ජනනය කරන්න (Cosmic Pick)", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Display results
        AnimatedVisibility(
            visible = generatedNumbers.isNotEmpty(),
            enter = expandVertically() + fadeIn()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "ඔබේ වාසනාවන්ත ජයග්‍රාහී සංකලනය:",
                    fontSize = 14.sp,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Custom letter
                    if (generatedLetter != null) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .background(LiquidPrimarySoft, CircleShape)
                                .border(BorderStroke(2.dp, LiquidPrimary), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = generatedLetter ?: "",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = LiquidPrimary
                            )
                        }
                    }

                    // Numeric bubbles
                    generatedNumbers.forEach { num ->
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(LiquidSurfaceVariant, CircleShape)
                                .border(BorderStroke(1.dp, TextSecondary.copy(alpha = 0.4f)), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = num,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }
                    }
                    
                    // Bonus ball if applicable
                    if (generatedBonus != null) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(LiquidTertiary.copy(alpha = 0.15f), CircleShape)
                                .border(BorderStroke(1.5.dp, LiquidTertiary), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = generatedBonus ?: "",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = LiquidTertiary
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = "*විශ්වීය ශක්තියෙන් ජනනය වූ වාසනා අංක.",
                    fontSize = 11.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

// =================== TAB 4: ABOUT & CONTACT INFO ===================
@Composable
fun ContactTab() {
    val context = LocalContext.current
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = LiquidSurface.copy(alpha = 0.8f)),
            border = BorderStroke(1.dp, LiquidSurfaceVariant),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Glass Logo
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(LiquidPrimarySoft, CircleShape)
                        .border(BorderStroke(1.5.dp, LiquidPrimary), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Language,
                        contentDescription = "JPK Web logo",
                        tint = LiquidPrimary,
                        modifier = Modifier.size(40.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "JPK ලොතරැයි අලෙවි සහ සහය සේවාව",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Elpitiya's Authorized Lottery Agent & Info Hub",
                    fontSize = 12.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = LiquidSurfaceVariant)

                // Detail item 1: Address
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Map,
                        contentDescription = "Address Icon",
                        tint = LiquidTertiary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "සම්බන්ධවන ලිපිනය (Address)",
                            fontSize = 11.sp,
                            color = TextSecondary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "ජයන්ති මාවත ඉගල, ඇල්පිටිය.",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Detail item 2: Phone
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = "Phone Icon",
                        tint = LiquidPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "දුරකථන අංකය (Phone Support)",
                            fontSize = 11.sp,
                            color = TextSecondary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "076 6922589",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Detail item 3: Official Dealer
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Verified,
                        contentDescription = "Certified Icon",
                        tint = AlertGold,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "නියෝජිතයා (Primary Dealer)",
                            fontSize = 11.sp,
                            color = TextSecondary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "කේ.කේ.ජගත් පුෂ්පකුමාර (Elpitiya Agent)",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )
                    }
                }
            }
        }

        // Clickable actions
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:0766922589")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("contact_call_button"),
                colors = ButtonDefaults.buttonColors(containerColor = LiquidPrimary)
            ) {
                Icon(Icons.Default.Call, contentDescription = "Call JPK", tint = Color.Black)
                Spacer(modifier = Modifier.width(6.dp))
                Text("ඇමතුමක් ගන්න", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }

            Button(
                onClick = {
                    // Opens Elpitiya Jayanthi Mawatha on map
                    val gmmIntentUri = Uri.parse("geo:0,0?q=Jayanthi+Mawatha,+Igala,+Elpitiya")
                    val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
                        setPackage("com.google.android.apps.maps")
                    }
                    try {
                        context.startActivity(mapIntent)
                    } catch (e: Exception) {
                        Toast.makeText(context, "Google Maps App not found", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("contact_map_button"),
                colors = ButtonDefaults.buttonColors(containerColor = LiquidSurfaceVariant)
            ) {
                Icon(Icons.Default.Navigation, contentDescription = "Address Map", tint = Color.White)
                Spacer(modifier = Modifier.width(6.dp))
                Text("සිතියම (Map)", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "ලොතරැයි මණ්ඩලයේ රීතින්ට යටත් වේ. ත්‍යාගය ලබා ගැනීමට පෙර නිල ප්‍රතිඵල සහ පිටපත තහවුරු කරගන්න.",
            fontSize = 10.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
