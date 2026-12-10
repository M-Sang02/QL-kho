package com.kho.glass.ui

import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.ClipData
import android.content.Intent
import android.content.res.Configuration
import android.database.sqlite.SQLiteException
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.MediaStore
import android.provider.OpenableColumns
import android.util.Size
import android.os.Build
import android.os.SystemClock
import android.Manifest
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Warehouse
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.animation.AnimatedContent
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Switch
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.produceState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.content.FileProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import android.widget.Toast
import coil.compose.AsyncImage
import com.kho.glass.data.InventoryBackup
import com.kho.glass.data.InventoryBackupProduct
import com.kho.glass.data.FileExportNames
import com.kho.glass.data.DuplicateImportAction
import com.kho.glass.data.InventoryImportDecision
import com.kho.glass.data.LocalStore
import com.kho.glass.data.MovementSync
import com.kho.glass.data.SettingsBackup
import com.kho.glass.data.SettingsBackupData
import com.kho.glass.data.SettingsQrAccount
import com.kho.glass.data.StockMovementView
import com.kho.glass.data.Product
import com.kho.glass.data.SalesOrder
import com.kho.glass.data.SalesOrderLine
import com.kho.glass.data.UnitBranch
import com.kho.glass.data.UnitType
import com.kho.glass.data.calculateAmount
import com.kho.glass.data.formatCurrencyInput
import com.kho.glass.data.parseCurrencyInput
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.Date
import java.util.Calendar
import java.util.Locale
import java.util.UUID
import org.json.JSONException
import org.json.JSONArray
import org.json.JSONObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import android.content.ContentUris
import android.content.pm.PackageManager
import com.canhub.cropper.CropImageOptions
import com.canhub.cropper.CropImageView

private enum class ProductFilter {
    ALL,
    LOW_STOCK,
    ARCHIVED
}

private enum class SortField(val title: String) {
    NAME("Tên"),
    STOCK("Số lượng"),
    PRICE("Giá")
}

private enum class StockUnitFilter(val title: String) {
    PIECE("Cái"),
    WEIGHT("Kg"),
    ALL("Tất cả")
}

private data class GalleryImage(val uri: Uri, val name: String, val dateAdded: Long)

private data class WarehouseInfo(val id: String, val name: String, val cloudId: String? = null)
private data class ReceiveQrEntry(
    val id: String,
    val recipientName: String,
    val accountNumber: String,
    val bankName: String,
    val imagePath: String?,
    val note: String = DEFAULT_QR_NOTE
)
private data class PendingQrDelete(
    val entry: ReceiveQrEntry,
    val index: Int,
    val token: String = UUID.randomUUID().toString()
)

private const val DEFAULT_WAREHOUSE_ID = "default"
private const val DEFAULT_QR_NOTE = "Nhấn giữ để sao chép"
// Khoảng trống cuối danh sách để nội dung không nằm mãi dưới thanh tab nổi.
private val BOTTOM_BAR_CLEARANCE = 104.dp

// Ở màn hình ngang hai nhóm tab nằm ở hai ray dọc hai bên nên chỉ cần lề đáy nhỏ.
@Composable
private fun bottomClearance(): androidx.compose.ui.unit.Dp =
    if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        12.dp
    } else {
        BOTTOM_BAR_CLEARANCE
    }

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun KhoApp(
    userId: String,
    localOnly: Boolean = false,
    accountDisplayName: String? = null,
    accountEmail: String? = null,
    accountKey: String = "local-device",
    accountPhotoUrl: String? = null,
    onRequestSignIn: (() -> Unit)? = null,
    onEnableCodeSync: (() -> Unit)? = null,
    onSignOut: (() -> Unit)? = null,
    sharedImageUri: Uri? = null,
    onSharedImageHandled: () -> Unit = {},
    sharedFileUri: Uri? = null,
    onSharedFileHandled: () -> Unit = {},
    sharedText: String? = null,
    onSharedTextHandled: () -> Unit = {},
    shortcutAction: String? = null,
    onShortcutHandled: () -> Unit = {}
) {
    val context = LocalContext.current
    val application = context.applicationContext as Application
    val isLandscape =
        LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val landscapeCutout = WindowInsets.displayCutout.asPaddingValues()
    val layoutDirection = LocalLayoutDirection.current
    val landscapeSideStart = if (isLandscape) {
        landscapeCutout.calculateStartPadding(layoutDirection) + 74.dp
    } else {
        0.dp
    }
    val landscapeSideEnd = if (isLandscape) {
        landscapeCutout.calculateEndPadding(layoutDirection) + 74.dp
    } else {
        0.dp
    }
    val preferences = remember(context) {
        context.getSharedPreferences("kho-glass-preferences", Context.MODE_PRIVATE).also {
            if (!it.getBoolean("glass_effect_defaults_v2_migrated", false)) {
                it.edit()
                    .putBoolean("glass_effect_enabled", true)
                    .putFloat("glass_blur_dp", 10f)
                    .putFloat("glass_alpha", 0.80f)
                    .putBoolean("glass_effect_defaults_v2_migrated", true)
                    .apply()
            }
        }
    }
    val initialWarehouses = remember(preferences, userId) {
        loadWarehouses(preferences, userId)
    }
    var warehouses by remember(initialWarehouses) {
        mutableStateOf(initialWarehouses)
    }
    var selectedWarehouseId by remember(preferences, userId) {
        mutableStateOf(
            preferences.getString(warehouseSelectionKey(userId), DEFAULT_WAREHOUSE_ID)
                ?.takeIf { id -> initialWarehouses.any { it.id == id } }
                ?: initialWarehouses.first().id
        )
    }
    val selectedWarehouse = warehouses.firstOrNull { it.id == selectedWarehouseId }
        ?: warehouses.first()
    val appName = selectedWarehouse.name
    val remoteWarehouseId = selectedWarehouse.cloudId
        ?: UUID.nameUUIDFromBytes("$accountKey|$selectedWarehouseId".toByteArray()).toString()
    val syncErrorKey = com.kho.glass.data.PocketBaseWarehouseSync.syncErrorKey(remoteWarehouseId)
    var syncError by remember(preferences, syncErrorKey) {
        mutableStateOf(preferences.getString(syncErrorKey, null))
    }
    DisposableEffect(preferences, syncErrorKey) {
        val listener = android.content.SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if (key == syncErrorKey) syncError = preferences.getString(syncErrorKey, null)
        }
        preferences.registerOnSharedPreferenceChangeListener(listener)
        onDispose { preferences.unregisterOnSharedPreferenceChangeListener(listener) }
    }
    val warehousePreferencesPrefix = "warehouse_${selectedWarehouseId}_"
    var customAccountPhoto by remember(preferences, accountKey) {
        mutableStateOf(preferences.getString("account_photo_$accountKey", null))
    }
    val visibleAccountPhoto = customAccountPhoto ?: accountPhotoUrl
    val vm: KhoViewModel = viewModel(
        key = "${accountKey}_${userId}_$selectedWarehouseId",
        factory = KhoViewModelFactory(
            application,
            userId,
            selectedWarehouseId,
            accountUid = accountKey.takeUnless { localOnly || it == "local-device" },
            remoteWarehouseId = remoteWarehouseId
        )
    )
    val productSnapshot by vm.productSnapshot.collectAsState()
    val products = productSnapshot.products
    val archivedProducts by vm.archivedProducts.collectAsState()
    val orders by vm.orders.collectAsState()
    val orderLines by vm.orderLines.collectAsState()
    val stockMovements by vm.stockMovements.collectAsState()
    val productsLoaded = productSnapshot.loaded
    val lowStockCount = products.count { product -> product.branches.any(::isLowStock) }
    var appearance by remember(preferences) {
        mutableStateOf(
            AppAppearance(
                mode = ThemeMode.entries.firstOrNull {
                    it.name == preferences.getString("theme_mode", ThemeMode.SYSTEM.name)
                } ?: ThemeMode.SYSTEM,
                // The old light defaults are remapped to the sky-blue palette so
                // installs that already saved them pick up the new look.
                backgroundHex = (preferences.getString("background_hex", "#F7FBFF") ?: "#F7FBFF")
                    .let { if (it.equals("#F3F8FC", ignoreCase = true)) "#F7FBFF" else it },
                buttonHex = (preferences.getString("button_hex", "#0EA5E9") ?: "#0EA5E9")
                    .let { if (it.equals("#0284C7", ignoreCase = true)) "#0EA5E9" else it },
                secondaryHex = (preferences.getString("secondary_hex", "#E0F2FE") ?: "#E0F2FE")
                    .let {
                        when {
                            it.equals("#E8E1F2", ignoreCase = true) ||
                                it.equals("#E8F2FA", ignoreCase = true) -> "#E0F2FE"
                            else -> it
                        }
                    },
                textHex = preferences.getString("text_hex", "#0B0F14") ?: "#0B0F14",
                customTextEnabled = preferences.getBoolean("custom_text_enabled", false),
                bottomTabHeightDp = preferences.getFloat("bottom_tab_height_dp", 64f)
                    .coerceIn(48f, 72f),
                bottomTabSpacingDp = preferences.getFloat("bottom_tab_spacing_dp", 10f)
                    .coerceIn(0f, 24f),
                glassEffectEnabled = preferences.getBoolean("glass_effect_enabled", true),
                glassBlurDp = preferences.getFloat("glass_blur_dp", 10f).coerceIn(0f, 30f),
                glassBackgroundAlpha = preferences.getFloat("glass_alpha", 0.80f)
                    .coerceIn(0f, 1f)
            )
        )
    }
    val glassBackdropState = remember { BackdropGlassState() }
    val currentLowStockLevels = remember(products) {
        products.flatMap { product ->
            product.branches.filter(::isLowStock).map { it.id to it.stock }
        }.toMap()
    }
    var knownLowStockLevels by remember(preferences, selectedWarehouseId) {
        mutableStateOf(
            preferences.getStringSet("${warehousePreferencesPrefix}known_low_stock_levels", emptySet()).orEmpty()
                .mapNotNull { entry ->
                    val separator = entry.lastIndexOf('|')
                    if (separator <= 0) null else {
                        entry.substring(0, separator).let { id ->
                            id to entry.substring(separator + 1).toDoubleOrNull()
                        }
                    }
                }
                .mapNotNull { (id, stock) -> stock?.let { id to it } }
                .toMap()
        )
    }
    var unreadLowStockIds by remember(preferences, selectedWarehouseId) {
        mutableStateOf(
            preferences.getStringSet("${warehousePreferencesPrefix}unread_low_stock_ids", emptySet())
                .orEmpty().toSet()
        )
    }
    var lowStockNotificationsEnabled by remember(preferences) {
        mutableStateOf(preferences.getBoolean("low_stock_notifications_enabled", true))
    }
    LaunchedEffect(lowStockNotificationsEnabled) {
        preferences.edit()
            .putBoolean("low_stock_notifications_enabled", lowStockNotificationsEnabled)
            .apply()
    }
    var syncAutoCreateMissing by remember(preferences) {
        mutableStateOf(
            preferences.getBoolean(KhoViewModel.SYNC_AUTO_CREATE_KEY, false)
        )
    }
    LaunchedEffect(syncAutoCreateMissing) {
        preferences.edit()
            .putBoolean(KhoViewModel.SYNC_AUTO_CREATE_KEY, syncAutoCreateMissing)
            .apply()
    }
    var syncWindowDays by remember(preferences) {
        mutableIntStateOf(
            preferences.getInt("sync_window_days", MovementSync.DEFAULT_WINDOW_DAYS).coerceIn(1, 3650)
        )
    }
    LaunchedEffect(syncWindowDays) {
        preferences.edit().putInt("sync_window_days", syncWindowDays.coerceIn(1, 3650)).apply()
    }
    var archivedRetentionDays by remember(preferences) {
        mutableIntStateOf(
            preferences.getInt(
                LocalStore.ARCHIVED_RETENTION_DAYS_KEY,
                LocalStore.DEFAULT_ARCHIVED_RETENTION_DAYS
            ).coerceIn(1, 3650)
        )
    }
    LaunchedEffect(archivedRetentionDays) {
        preferences.edit().putInt(
            LocalStore.ARCHIVED_RETENTION_DAYS_KEY,
            archivedRetentionDays.coerceIn(1, 3650)
        ).apply()
    }
    var fabX by remember(preferences, selectedWarehouseId) {
        mutableFloatStateOf(
            preferences.getFloat("${warehousePreferencesPrefix}add_fab_x", 1f).coerceIn(0f, 1f)
        )
    }
    var fabY by remember(preferences, selectedWarehouseId) {
        mutableFloatStateOf(
            preferences.getFloat("${warehousePreferencesPrefix}add_fab_y", 1f).coerceIn(0f, 1f)
        )
    }
    var filterFabX by remember(preferences, selectedWarehouseId) {
        mutableFloatStateOf(
            preferences.getFloat("${warehousePreferencesPrefix}filter_fab_x", 1f).coerceIn(0f, 1f)
        )
    }
    var filterFabY by remember(preferences, selectedWarehouseId) {
        mutableFloatStateOf(
            preferences.getFloat("${warehousePreferencesPrefix}filter_fab_y", 1f).coerceIn(0f, 1f)
        )
    }
    val snackbarHostState = remember { SnackbarHostState() }
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val hostActivity = context as? Activity
    var lastBackPressAt by remember { mutableStateOf(0L) }
    val inventoryGridState = rememberLazyGridState()
    var inventoryRefreshing by remember { mutableStateOf(false) }
    var tab by remember { mutableIntStateOf(0) } // Kho, Lịch sử, Bán hàng, Tổng quan, Cài đặt, Báo cáo
    var productFilter by remember { mutableStateOf(ProductFilter.ALL) }
    var archivedSelectionMode by remember(selectedWarehouseId) { mutableStateOf(false) }
    var selectedArchivedProductIds by remember(selectedWarehouseId) {
        mutableStateOf<Set<String>>(emptySet())
    }
    var confirmBulkArchiveDelete by remember { mutableStateOf(false) }
    var pendingArchiveDeleteIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var showSyncChooser by remember { mutableStateOf(false) }
    var incomingInventoryImport by remember { mutableStateOf<List<InventoryBackupProduct>?>(null) }
    var sortField by remember(preferences, selectedWarehouseId) {
        mutableStateOf(
            SortField.entries.firstOrNull {
                it.name == preferences.getString("${warehousePreferencesPrefix}sort_field", "NAME")
            } ?: SortField.NAME
        )
    }
    var sortAscending by remember(preferences, selectedWarehouseId) {
        mutableStateOf(preferences.getBoolean("${warehousePreferencesPrefix}sort_ascending", true))
    }
    var unitFilter by remember(preferences, selectedWarehouseId) {
        mutableStateOf(
            StockUnitFilter.entries.firstOrNull {
                it.name == preferences.getString("${warehousePreferencesPrefix}unit_filter", "PIECE")
            } ?: StockUnitFilter.PIECE
        )
    }
    var recentOnly by remember { mutableStateOf(false) }
    LaunchedEffect(shortcutAction) {
        when (shortcutAction) {
            "add_product" -> vm.addDialog = true
            "search" -> {
                tab = 6
                productFilter = ProductFilter.ALL
                recentOnly = false
            }
            "qr" -> tab = 9
            else -> return@LaunchedEffect
        }
        onShortcutHandled()
    }
    var filterDialogVisible by remember { mutableStateOf(false) }
    var zoomedProduct by remember { mutableStateOf<Product?>(null) }
    var selectedSearchProduct by remember { mutableStateOf<Product?>(null) }
    var productEditTarget by remember { mutableStateOf<Product?>(null) }
    var scrollToInventoryProductId by remember { mutableStateOf<String?>(null) }
    var highlightedInventoryProductId by remember { mutableStateOf<String?>(null) }
    var reportsStartTab by remember { mutableIntStateOf(0) }
    var pendingProductImageUri by remember { mutableStateOf<Uri?>(null) }
    var showSharedImageDialog by remember { mutableStateOf(false) }
    var sharedProductQuery by remember { mutableStateOf("") }
    var handlingSharedImage by remember { mutableStateOf(false) }
    var sharedCropUri by remember { mutableStateOf<Uri?>(null) }
    var sharedCropProduct by remember { mutableStateOf<Product?>(null) }
    var productAddedMessage by remember { mutableStateOf<String?>(null) }
    var addWarehouseDialog by remember { mutableStateOf(false) }
    var joinWarehouseDialog by remember { mutableStateOf(false) }
    var pendingSharedWarehouseCode by remember { mutableStateOf<String?>(null) }
    var shareCodeDialog by remember { mutableStateOf<String?>(null) }
    var warehouseAction by remember { mutableStateOf<WarehouseInfo?>(null) }
    var renameWarehouseTarget by remember { mutableStateOf<WarehouseInfo?>(null) }
    var deleteWarehouseTarget by remember { mutableStateOf<WarehouseInfo?>(null) }
    var exportWarehouseTarget by remember { mutableStateOf<WarehouseInfo?>(null) }
    var incomingWarehouseShare by remember { mutableStateOf<SettingsBackupData?>(null) }
    var accountDialogVisible by remember { mutableStateOf(false) }
    val shareCodePreferenceKey = "warehouse_share_code_${userId}_$selectedWarehouseId"
    val savedShareCodePreferenceKey = "warehouse_saved_share_code_${userId}_$selectedWarehouseId"
    var shareCodeEnabled by remember(preferences, userId, selectedWarehouseId) {
        mutableStateOf(
            preferences.getBoolean("warehouse_share_enabled_${userId}_$selectedWarehouseId", false)
        )
    }
    var shareCodeInput by remember(preferences, shareCodePreferenceKey) {
        mutableStateOf(preferences.getString(shareCodePreferenceKey, "").orEmpty())
    }
    var savedShareCode by remember(preferences, savedShareCodePreferenceKey) {
        mutableStateOf(preferences.getString(savedShareCodePreferenceKey, null))
    }
    val receiveQrPreferenceKey = "receive_qr_entries_${userId}_$selectedWarehouseId"
    var receiveQrEntries by remember(preferences, receiveQrPreferenceKey) {
        mutableStateOf(
            decodeReceiveQrEntries(
                preferences.getString(receiveQrPreferenceKey, null)
            )
        )
    }
    var selectedQrIndex by remember(receiveQrPreferenceKey) { mutableIntStateOf(0) }
    var showQrEditor by remember { mutableStateOf(false) }
    var qrEditorTargetId by remember { mutableStateOf<String?>(null) }
    var qrEditorImagePath by remember { mutableStateOf<String?>(null) }
    var qrEditorOriginalImagePath by remember { mutableStateOf<String?>(null) }
    var qrEditorCreatedImages by remember { mutableStateOf<List<String>>(emptyList()) }
    var qrActionsVisible by remember { mutableStateOf(false) }
    var qrManagerVisible by remember { mutableStateOf(false) }
    var pendingQrDelete by remember { mutableStateOf<PendingQrDelete?>(null) }
    var qrUndoNotice by remember { mutableStateOf<PendingQrDelete?>(null) }
    var qrX by remember(preferences, selectedWarehouseId) {
        mutableFloatStateOf(
            preferences.getFloat("${warehousePreferencesPrefix}qr_fab_x", 0f).coerceIn(0f, 1f)
        )
    }
    var qrY by remember(preferences, selectedWarehouseId) {
        mutableFloatStateOf(
            preferences.getFloat("${warehousePreferencesPrefix}qr_fab_y", 1f).coerceIn(0f, 1f)
        )
    }
    var qrImagePickerMessage by remember { mutableStateOf<String?>(null) }
    var qrCameraFile by remember { mutableStateOf<File?>(null) }
    var qrCropFile by remember { mutableStateOf<File?>(null) }
    var qrCropUri by remember { mutableStateOf<Uri?>(null) }
    var qrCropSourceSize by remember { mutableStateOf<Long?>(null) }
    DisposableEffect(qrCropFile) {
        val cropFile = qrCropFile
        onDispose { cropFile?.delete() }
    }
    val qrImagePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.GetMultipleContents()
    ) { uris ->
        if (uris.size > 1) {
            qrImagePickerMessage = "Chỉ chọn một ảnh mã QR."
        } else {
            val uri = uris.firstOrNull() ?: return@rememberLauncherForActivityResult
            scope.launch {
                try {
                    val cropFile = withContext(Dispatchers.IO) {
                        copyQrImageToCropCache(context, uri)
                    }
                    qrCropFile?.delete()
                    qrCropFile = cropFile
                    qrCropSourceSize = cropFile.length()
                    qrCropUri = FileProvider.getUriForFile(
                        context,
                        "${context.packageName}.fileprovider",
                        cropFile
                    )
                } catch (failure: IOException) {
                    qrImagePickerMessage =
                        "Không mở được ảnh QR: ${failure.localizedMessage ?: "lỗi tệp"}"
                } catch (failure: SecurityException) {
                    qrImagePickerMessage = "Không có quyền đọc ảnh QR đã chọn."
                } catch (failure: IllegalArgumentException) {
                    qrCropFile?.delete()
                    qrCropFile = null
                    qrCropUri = null
                    qrImagePickerMessage = "Không thể mở ảnh QR đã chọn."
                }
            }
        }
    }

    val qrCameraPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { captured ->
        val file = qrCameraFile
        qrCameraFile = null
        if (captured && file?.isFile == true) {
            qrCropFile?.delete()
            qrCropFile = file
            qrCropSourceSize = file.length()
            try {
                qrCropUri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    file
                )
            } catch (failure: IllegalArgumentException) {
                file.delete()
                qrCropFile = null
                qrImagePickerMessage = "Không thể mở ảnh vừa chụp."
            }
        } else {
            file?.delete()
            if (!captured) qrImagePickerMessage = "Không chụp được ảnh mã QR."
        }
    }

    fun captureQrImage() {
        try {
            val directory = File(context.cacheDir, "product-captures")
            if (!directory.exists() && !directory.mkdirs()) {
                throw IOException("Không tạo được thư mục ảnh tạm.")
            }
            val file = File.createTempFile("qr_capture_", ".jpg", directory)
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
            qrCameraFile = file
            qrCameraPicker.launch(uri)
        } catch (failure: IOException) {
            qrImagePickerMessage =
                "Không thể mở máy ảnh: ${failure.localizedMessage ?: "lỗi tệp"}"
        } catch (failure: IllegalArgumentException) {
            qrImagePickerMessage = "Không thể tạo địa chỉ ảnh tạm."
        }
    }
    val currentLowStockLevelsUpdated by rememberUpdatedState(currentLowStockLevels)
    val updateFabPosition by rememberUpdatedState<(Offset, Float, Float) -> Unit> { delta, width, height ->
        if (width > 0f) fabX = (fabX + delta.x / width).coerceIn(0f, 1f)
        if (height > 0f) fabY = (fabY + delta.y / height).coerceIn(0f, 1f)
    }
    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }
    val menuSyncExportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument(MovementSync.MIME_TYPE)
    ) { uri ->
        if (uri != null) vm.exportSyncFile(uri, syncWindowDays)
    }
    val menuSyncImportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) vm.importSyncFile(uri, syncAutoCreateMissing)
    }

    fun shareSyncFile() {
        try {
            val uri = createShareDestination(context, FileExportNames.sync())
            vm.exportSyncFile(uri, syncWindowDays) {
                launchFileShare(context, uri, MovementSync.MIME_TYPE)
            }
        } catch (failure: Exception) {
            vm.message = "Không thể tạo tệp chia sẻ: ${failure.localizedMessage ?: "lỗi tệp"}"
        }
    }

    fun shareWarehouseFile(warehouse: WarehouseInfo) {
        scope.launch {
            try {
                val qrEntries = decodeReceiveQrEntries(
                    preferences.getString("receive_qr_entries_${userId}_${warehouse.id}", null)
                )
                val uri = withContext(Dispatchers.IO) {
                    val destination = createShareDestination(
                        context,
                        FileExportNames.warehouse(warehouse.name)
                    )
                    SettingsBackup.write(
                        context,
                        destination,
                        warehouse.name,
                        emptyMap(),
                        qrEntries.map { entry ->
                            SettingsQrAccount(
                                id = entry.id,
                                recipientName = entry.recipientName,
                                accountNumber = entry.accountNumber,
                                bankName = entry.bankName,
                                note = entry.note,
                                imagePath = entry.imagePath
                            )
                        },
                        SettingsBackup.FILE_TYPE_WAREHOUSE
                    )
                    destination
                }
                launchFileShare(context, uri, "application/json")
                vm.message = "Đã tạo tệp chia sẻ kho “${warehouse.name}” kèm ${qrEntries.size} mục QR."
            } catch (failure: kotlinx.coroutines.CancellationException) {
                throw failure
            } catch (failure: Exception) {
                vm.message = "Không chia sẻ được kho: ${failure.localizedMessage ?: "lỗi tệp"}"
            }
        }
    }

    fun openProductFilter(filter: ProductFilter) {
        productFilter = filter
        recentOnly = false
        tab = 0
        scope.launch { drawerState.close() }
    }

    fun refreshInventory() {
        if (inventoryRefreshing) return
        scope.launch {
            inventoryRefreshing = true
            try {
                delay(80)
                inventoryGridState.animateScrollToItem(0)
                delay(620)
            } finally {
                inventoryRefreshing = false
            }
        }
    }

    BackHandler(
        enabled = !drawerState.isOpen && (
            tab != 0 ||
                productFilter != ProductFilter.ALL ||
                recentOnly ||
                inventoryGridState.firstVisibleItemIndex > 0 ||
                inventoryGridState.firstVisibleItemScrollOffset > 0
            )
    ) {
        if (tab != 0) {
            tab = 0
        }
        productFilter = ProductFilter.ALL
        recentOnly = false
        refreshInventory()
    }

    BackHandler(
        enabled = !drawerState.isOpen &&
            tab == 0 &&
            productFilter == ProductFilter.ALL &&
            !recentOnly &&
            inventoryGridState.firstVisibleItemIndex == 0 &&
            inventoryGridState.firstVisibleItemScrollOffset == 0
    ) {
        val now = SystemClock.uptimeMillis()
        if (now - lastBackPressAt <= 2_000L) {
            hostActivity?.finish()
        } else {
            lastBackPressAt = now
            vm.message = "Nhấn lần nữa để thoát ứng dụng."
        }
    }

    LaunchedEffect(warehouses, userId) {
        preferences.edit().putString(warehouseRegistryKey(userId), encodeWarehouses(warehouses)).apply()
    }

    LaunchedEffect(selectedWarehouseId, userId) {
        preferences.edit().putString(warehouseSelectionKey(userId), selectedWarehouseId).apply()
    }

    LaunchedEffect(selectedWarehouseId, userId, accountKey, localOnly) {
        if (!localOnly && accountKey != "local-device") {
            if (selectedWarehouse.cloudId != remoteWarehouseId) {
                warehouses = warehouses.map { warehouse ->
                    if (warehouse.id == selectedWarehouseId) {
                        warehouse.copy(cloudId = remoteWarehouseId)
                    } else {
                        warehouse
                    }
                }
            }
        }
    }

    LaunchedEffect(appearance) {
        preferences.edit()
            .putString("theme_mode", appearance.mode.name)
            .putString("background_hex", appearance.backgroundHex)
            .putString("button_hex", appearance.buttonHex)
            .putString("secondary_hex", appearance.secondaryHex)
            .putString("text_hex", appearance.textHex)
            .putBoolean("custom_text_enabled", appearance.customTextEnabled)
            .putFloat("bottom_tab_height_dp", appearance.bottomTabHeightDp)
            .putFloat("bottom_tab_spacing_dp", appearance.bottomTabSpacingDp)
            .putBoolean("glass_effect_enabled", appearance.glassEffectEnabled)
            .putFloat("glass_blur_dp", appearance.glassBlurDp)
            .putFloat("glass_alpha", appearance.glassBackgroundAlpha)
            .apply()
    }

    LaunchedEffect(sortField, sortAscending, unitFilter, warehousePreferencesPrefix) {
        preferences.edit()
            .putString("${warehousePreferencesPrefix}sort_field", sortField.name)
            .putBoolean("${warehousePreferencesPrefix}sort_ascending", sortAscending)
            .putString("${warehousePreferencesPrefix}unit_filter", unitFilter.name)
            .apply()
    }

    LaunchedEffect(productsLoaded, currentLowStockLevels, lowStockNotificationsEnabled) {
        if (productsLoaded) {
            val active = currentLowStockLevels
            val changedSinceRead = if (lowStockNotificationsEnabled) {
                active.filter { (id, stock) ->
                    val previous = knownLowStockLevels[id]
                    previous == null || stock < previous
                }.keys
            } else {
                emptySet()
            }
            val unread = if (lowStockNotificationsEnabled) {
                (unreadLowStockIds + changedSinceRead) intersect active.keys
            } else {
                emptySet()
            }
            knownLowStockLevels = active
            unreadLowStockIds = unread
            preferences.edit()
                .putStringSet(
                    "${warehousePreferencesPrefix}known_low_stock_levels",
                    active.map { (id, stock) -> "$id|$stock" }.toSet()
                )
                .putStringSet("${warehousePreferencesPrefix}unread_low_stock_ids", unread)
                .apply()
        }
    }

    LaunchedEffect(fabX, fabY) {
        preferences.edit()
            .putFloat("${warehousePreferencesPrefix}add_fab_x", fabX)
            .putFloat("${warehousePreferencesPrefix}add_fab_y", fabY)
            .apply()
    }
    LaunchedEffect(filterFabX, filterFabY) {
        preferences.edit()
            .putFloat("${warehousePreferencesPrefix}filter_fab_x", filterFabX)
            .putFloat("${warehousePreferencesPrefix}filter_fab_y", filterFabY)
            .apply()
    }
    LaunchedEffect(receiveQrPreferenceKey, receiveQrEntries) {
        preferences.edit()
            .putString(receiveQrPreferenceKey, encodeReceiveQrEntries(receiveQrEntries))
            .apply()
        selectedQrIndex = selectedQrIndex.coerceIn(
            0,
            (receiveQrEntries.size - 1).coerceAtLeast(0)
        )
    }
    LaunchedEffect(qrX, qrY) {
        preferences.edit()
            .putFloat("${warehousePreferencesPrefix}qr_fab_x", qrX)
            .putFloat("${warehousePreferencesPrefix}qr_fab_y", qrY)
            .apply()
    }
    LaunchedEffect(tab, productFilter) {
        if (tab != 0 || productFilter != ProductFilter.ARCHIVED) {
            archivedSelectionMode = false
            selectedArchivedProductIds = emptySet()
        }
    }
    LaunchedEffect(pendingArchiveDeleteIds) {
        if (pendingArchiveDeleteIds.isEmpty()) return@LaunchedEffect
        delay(5_000L)
        pendingArchiveDeleteIds = emptyList()
    }
    LaunchedEffect(pendingQrDelete?.token) {
        val deletion = pendingQrDelete ?: return@LaunchedEffect
        delay(3_000L)
        if (pendingQrDelete?.token == deletion.token) {
            try {
                InventoryBackup.deleteImages(listOfNotNull(deletion.entry.imagePath))
            } catch (failure: IOException) {
                qrImagePickerMessage =
                    "Không dọn được ảnh QR đã xóa: ${failure.localizedMessage ?: "lỗi tệp"}"
            }
            pendingQrDelete = null
            qrUndoNotice = null
        }
    }

    LaunchedEffect(vm.message) {
        val message = vm.message
        if (message != null) {
            vm.dismissMessage()
            if (message == "Đã thêm sản phẩm.") {
                productAddedMessage = message
            } else {
                snackbarHostState.showSnackbar(
                    message = message,
                    actionLabel = "Đã biết",
                    withDismissAction = true,
                    duration = androidx.compose.material3.SnackbarDuration.Long
                )
            }
        }
    }

    LaunchedEffect(productAddedMessage) {
        if (productAddedMessage != null) {
            delay(2_000)
            productAddedMessage = null
        }
    }

    LaunchedEffect(sharedImageUri) {
        if (sharedImageUri != null) {
            showSharedImageDialog = true
            sharedProductQuery = ""
        }
    }
    LaunchedEffect(sharedText) {
        val text = sharedText ?: return@LaunchedEffect
        val code = Regex("(?i)(?<![0-9A-F])[0-9A-F]{32}(?![0-9A-F])")
            .find(text)
            ?.value
            ?.uppercase()
        if (code == null) {
            vm.message = "Nội dung nhận được không có mã kho hợp lệ."
        } else {
            pendingSharedWarehouseCode = code
            joinWarehouseDialog = true
        }
        onSharedTextHandled()
    }

    LaunchedEffect(sharedFileUri) {
        val uri = sharedFileUri ?: return@LaunchedEffect
        val fileName = contentDisplayName(context, uri).orEmpty().lowercase(Locale.ROOT)
        try {
            when {
                fileName.startsWith("ql_kho_") && fileName.endsWith(".json") -> {
                    val backup = withContext(Dispatchers.IO) {
                        SettingsBackup.read(context, uri)
                    }
                    if (backup.fileType != SettingsBackup.FILE_TYPE_WAREHOUSE) {
                        SettingsBackup.deleteImportedImages(backup)
                        vm.message = "Tệp kho không đúng định dạng ql_kho."
                    } else {
                        incomingWarehouseShare = backup
                    }
                }
                fileName.startsWith("qlkho_s.luu") && fileName.endsWith(".zip") -> {
                    incomingInventoryImport = withContext(Dispatchers.IO) {
                        InventoryBackup.read(context, uri)
                    }
                }
                fileName.startsWith("qlkho_d.bo") && fileName.endsWith(".json") ->
                    vm.importSyncFile(uri, syncAutoCreateMissing)
                else -> vm.message = "Tệp không đúng. Chỉ nhận ql_kho (kho), qlkho_s.luu (sao lưu) hoặc qlkho_d.bo (đồng bộ)."
            }
        } catch (failure: Exception) {
            vm.message = "Không nhận được tệp: ${failure.localizedMessage ?: "định dạng hoặc nội dung không hợp lệ"}"
        } finally {
            onSharedFileHandled()
        }
    }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            context.getSharedPreferences("kho-glass-permissions", Context.MODE_PRIVATE)
                .getBoolean("notification_requested", false).not()
        ) {
            context.getSharedPreferences("kho-glass-permissions", Context.MODE_PRIVATE)
                .edit().putBoolean("notification_requested", true).apply()
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    KhoTheme(appearance) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet(
                    drawerContainerColor = Color.Transparent,
                    drawerContentColor = MaterialTheme.colorScheme.onSurface,
                    drawerTonalElevation = 0.dp,
                    drawerShape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp),
                    windowInsets = WindowInsets(0, 0, 0, 0)
                ) {
                    FrostedBackdrop(
                        modifier = Modifier.fillMaxHeight(),
                        tint = MaterialTheme.colorScheme.background,
                        enabled = appearance.glassEffectEnabled,
                        shape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp),
                        backdrop = glassBackdropState,
                        blurRadius = appearance.glassBlurDp.dp,
                        tintAlpha = appearance.glassBackgroundAlpha
                    ) {
                    Column(
                        Modifier
                            .fillMaxHeight()
                            .statusBarsPadding()
                            .navigationBarsPadding()
                            .verticalScroll(rememberScrollState())
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth()
                                .clickable { accountDialogVisible = true }
                                .padding(horizontal = 16.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            UserAvatar(visibleAccountPhoto, Modifier.size(48.dp))
                            Column(Modifier.weight(1f)) {
                                Text(
                                    accountDisplayName ?: if (localOnly) {
                                        "Đăng nhập PocketBase"
                                    } else {
                                        "Tài khoản"
                                    },
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    accountEmail ?: if (localOnly) {
                                        "Nhấn để đăng nhập"
                                    } else {
                                        "Quản lý tài khoản"
                                    },
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            Icon(Icons.Default.AccountCircle, contentDescription = "Tài khoản")
                        }
                        HorizontalDivider()
                        Text(
                            appName,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp),
                            style = MaterialTheme.typography.headlineSmall
                        )
                        NavigationDrawerItem(
                            label = { Text("Thêm sản phẩm") },
                            selected = false,
                            icon = { Icon(Icons.Default.Add, null) },
                            onClick = {
                                vm.addDialog = true
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Tìm kiếm") },
                            selected = tab == 6,
                            icon = { Icon(Icons.Default.Search, null) },
                            onClick = {
                                tab = 6
                                productFilter = ProductFilter.ALL
                                recentOnly = false
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Mã QR nhận tiền") },
                            selected = tab == 9,
                            icon = { Icon(Icons.Default.QrCode2, null) },
                            onClick = {
                                tab = 9
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Đồng bộ qua tệp") },
                            selected = false,
                            icon = { Icon(Icons.Default.Sync, null) },
                            onClick = {
                                showSyncChooser = true
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Quản lý kho") },
                            selected = tab == 7,
                            icon = { Icon(Icons.Default.Warehouse, null) },
                            onClick = {
                                tab = 7
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Tổng quan") },
                            selected = tab == 3,
                            icon = { Icon(Icons.Default.Inventory2, null) },
                            onClick = {
                                tab = 3
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Sản phẩm gần đây") },
                            selected = tab == 8,
                            icon = { Icon(Icons.Default.History, null) },
                            onClick = {
                                productFilter = ProductFilter.ALL
                                recentOnly = true
                                tab = 8
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Tất cả sản phẩm: ${products.size}") },
                            selected = productFilter == ProductFilter.ALL && tab == 0,
                            icon = { Icon(Icons.Default.Inventory2, null) },
                            onClick = { openProductFilter(ProductFilter.ALL) }
                        )
                        NavigationDrawerItem(
                            label = { Text("Sắp hết: $lowStockCount") },
                            selected = productFilter == ProductFilter.LOW_STOCK && tab == 0,
                            icon = { Icon(Icons.Default.WarningAmber, null) },
                            onClick = { openProductFilter(ProductFilter.LOW_STOCK) }
                        )
                        NavigationDrawerItem(
                            label = { Text("Đã ẩn: ${archivedProducts.size}") },
                            selected = productFilter == ProductFilter.ARCHIVED && tab == 0,
                            icon = { Icon(Icons.Default.VisibilityOff, null) },
                            onClick = { openProductFilter(ProductFilter.ARCHIVED) }
                        )
                        NavigationDrawerItem(
                            label = { Text("Lịch sử xuất nhập") },
                            selected = tab == 1,
                            icon = { Icon(Icons.Default.ReceiptLong, null) },
                            onClick = {
                                tab = 1
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Bán hàng") },
                            selected = tab == 2,
                            icon = { Icon(Icons.Default.ShoppingCart, null) },
                            onClick = {
                                tab = 2
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Thông báo & báo cáo") },
                            selected = tab == 5,
                            icon = { Icon(Icons.Default.Notifications, null) },
                            onClick = {
                                reportsStartTab = 0
                                tab = 5
                                scope.launch { drawerState.close() }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Cài đặt ứng dụng") },
                            selected = tab == 4,
                            icon = { Icon(Icons.Default.Settings, null) },
                            onClick = {
                                tab = 4
                                scope.launch { drawerState.close() }
                            }
                        )
                    }
                    }
                }
            }
        ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                if (!isLandscape) {
                FrostedBackdrop(
                    modifier = Modifier.fillMaxWidth().height(84.dp),
                    tint = MaterialTheme.colorScheme.background,
                    enabled = appearance.glassEffectEnabled,
                    shape = androidx.compose.ui.graphics.RectangleShape
                ) {
                TopAppBar(
                    modifier = Modifier.fillMaxSize(),
                    navigationIcon = {
                        IconButton(
                            onClick = { scope.launch { drawerState.open() } },
                            modifier = Modifier.size(64.dp)
                        ) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Mở menu",
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    },
                    title = {
                        Text(
                            when (tab) {
                                6 -> "Tìm kiếm"
                                9 -> "Mã QR nhận tiền"
                                else -> appName
                            },
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                    },
                    actions = {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .pointerInput(tab) {
                                    detectTapGestures(
                                        onTap = {
                                            tab = 6
                                            productFilter = ProductFilter.ALL
                                            recentOnly = false
                                        },
                                        onLongPress = {
                                            if (tab == 0 || tab == 8) filterDialogVisible = true
                                            else {
                                                tab = 6
                                                productFilter = ProductFilter.ALL
                                                recentOnly = false
                                            }
                                        }
                                    )
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = "Tìm sản phẩm",
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        IconButton(
                            onClick = {
                                reportsStartTab = 1
                                tab = 5
                            },
                            modifier = Modifier.size(72.dp)
                        ) {
                            BadgedBox(
                                badge = {
                                    if (unreadLowStockIds.isNotEmpty()) {
                                        Badge { Text(unreadLowStockIds.size.toString()) }
                                    }
                                }
                            ) {
                                Icon(
                                    Icons.Default.Notifications,
                                    contentDescription = "Thông báo và báo cáo",
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        }
                    },
                    colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent
                    )
                )
                }
                }
            },
            snackbarHost = { SnackbarHost(snackbarHostState) },
            floatingActionButton = {}
        ) { padding ->
            BoxWithConstraints(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .pointerInput(highlightedInventoryProductId) {
                        if (highlightedInventoryProductId == null) return@pointerInput
                        awaitPointerEventScope {
                            while (true) {
                                val event = awaitPointerEvent(PointerEventPass.Initial)
                                if (event.changes.any { it.pressed && !it.previousPressed }) {
                                    highlightedInventoryProductId = null
                                    break
                                }
                            }
                        }
                    }
                    .pointerInput(tab) {
                        val edgeSize = 32.dp.toPx()
                        val touchSlop = viewConfiguration.touchSlop
                        awaitEachGesture {
                            val down = awaitFirstDown(requireUnconsumed = false)
                            if (down.position.x <= edgeSize) return@awaitEachGesture
                            var totalX = 0f
                            var totalY = 0f
                            var horizontalDrag = false
                            while (true) {
                                val event = awaitPointerEvent()
                                val change = event.changes.firstOrNull { it.id == down.id } ?: break
                                if (!change.pressed) break
                                val delta = change.positionChange()
                                totalX += delta.x
                                totalY += delta.y
                                if (!horizontalDrag) {
                                    if (kotlin.math.abs(totalY) > touchSlop) break
                                    horizontalDrag =
                                        kotlin.math.abs(totalX) > touchSlop &&
                                            kotlin.math.abs(totalX) > kotlin.math.abs(totalY)
                                }
                                if (horizontalDrag) change.consume()
                            }
                            if (horizontalDrag && kotlin.math.abs(totalX) > 80.dp.toPx()) {
                                tab = if (tab == 6) {
                                    if (totalX > 0) 0 else 1
                                } else if (tab in 0..2) {
                                    (tab + if (totalX < 0) 1 else -1).coerceIn(0, 2)
                                } else tab
                            }
                        }
                    }
            ) {
                val containerWidth = maxWidth
                val containerHeight = maxHeight
                AnimatedContent(
                    targetState = tab,
                    modifier = Modifier
                        .fillMaxSize()
                        .captureBackdrop(glassBackdropState, appearance.glassEffectEnabled)
                        .padding(start = landscapeSideStart, end = landscapeSideEnd),
                    transitionSpec = {
                        if (targetState >= initialState) {
                            (slideInHorizontally(tween(220)) { width -> width / 5 } + fadeIn(tween(180))) togetherWith
                                (slideOutHorizontally(tween(220)) { width -> -width / 6 } + fadeOut(tween(160)))
                        } else {
                            (slideInHorizontally(tween(220)) { width -> -width / 5 } + fadeIn(tween(180))) togetherWith
                                (slideOutHorizontally(tween(220)) { width -> width / 6 } + fadeOut(tween(160)))
                        }
                    },
                    label = "inventory-tab-transition"
                ) { screenTab ->
                when (screenTab) {
                    0 -> Inventory(
                        products,
                        archivedProducts,
                        vm,
                        archivedRetentionDays = archivedRetentionDays,
                        recentOnly = false,
                        productFilter = productFilter,
                        unitFilter = unitFilter,
                        sortField = sortField,
                        sortAscending = sortAscending,
                        gridState = inventoryGridState,
                        isRefreshing = inventoryRefreshing,
                        onRefresh = ::refreshInventory,
                        scrollToProductId = scrollToInventoryProductId,
                        onProductScrolled = { scrollToInventoryProductId = null },
                        highlightProductId = highlightedInventoryProductId,
                        archivedSelectionMode = archivedSelectionMode,
                        selectedArchivedProductIds = selectedArchivedProductIds,
                        onArchiveSelectionModeChange = { archivedSelectionMode = it },
                        onArchivedSelectionChange = { selectedArchivedProductIds = it },
                        onDeleteArchivedProduct = { id ->
                            vm.deleteArchivedProductsWithUndo(listOf(id)) {
                                pendingArchiveDeleteIds = it
                            }
                        }
                    )
                    1 -> StockHistoryScreen(stockMovements)
                    2 -> SalesScreen(products, orders, vm)
                    3 -> Dashboard(products, orders)
                    4 -> SettingsScreen(
                        appName = appName,
                        canCreateShareCode = !localOnly &&
                            accountKey != "local-device" &&
                            selectedWarehouse.cloudId == null,
                        shareCodeEnabled = shareCodeEnabled,
                        shareCode = shareCodeInput,
                        savedShareCode = savedShareCode,
                        onShareCodeInputChange = { code ->
                            shareCodeInput = code
                            preferences.edit().putString(shareCodePreferenceKey, code).apply()
                        },
                        onShareCodeEnabledChange = { enabled ->
                            if (enabled && localOnly && onEnableCodeSync == null) {
                                vm.message = "Hãy đăng nhập PocketBase để bật đồng bộ qua mã."
                            } else if (enabled) {
                                preferences.edit()
                                    .putBoolean(
                                        "warehouse_share_enabled_${userId}_$selectedWarehouseId",
                                        true
                                    )
                                    .apply()
                                shareCodeEnabled = true
                                if (localOnly) onEnableCodeSync?.invoke()
                            } else if (localOnly) {
                                preferences.edit()
                                    .putBoolean(
                                        "warehouse_share_enabled_${userId}_$selectedWarehouseId",
                                        false
                                    )
                                    .apply()
                                shareCodeEnabled = false
                            } else {
                                scope.launch {
                                    try {
                                        com.kho.glass.data.PocketBaseWarehouseSync.disableShareCode(
                                            remoteWarehouseId,
                                            accountKey
                                        )
                                        preferences.edit()
                                            .putBoolean(
                                                "warehouse_share_enabled_${userId}_$selectedWarehouseId",
                                                false
                                            )
                                            .apply()
                                        shareCodeEnabled = false
                                    } catch (error: kotlinx.coroutines.CancellationException) {
                                        throw error
                                    } catch (error: IOException) {
                                        vm.message = "Không tắt được mã chia sẻ: " +
                                            (error.localizedMessage ?: "lỗi PocketBase")
                                    } catch (error: IllegalStateException) {
                                        vm.message = error.message ?: "Không tắt được mã chia sẻ."
                                    }
                                }
                            }
                        },
                        onCreateShareCode = if (!localOnly && accountKey != "local-device") { code ->
                            com.kho.glass.data.PocketBaseWarehouseSync.createShareCode(
                                remoteWarehouseId,
                                accountKey,
                                code
                            )
                        } else null,
                        onShareCodeCreated = { code ->
                            shareCodeInput = code
                            savedShareCode = code
                            preferences.edit()
                                .putString(shareCodePreferenceKey, code)
                                .putString(savedShareCodePreferenceKey, code)
                                .apply()
                            shareCodeDialog = code
                        },
                        onLoadShareRequests = if (!localOnly && accountKey != "local-device") ({
                            com.kho.glass.data.PocketBaseWarehouseSync.pendingShareRequests(
                                remoteWarehouseId,
                                accountKey
                            )
                        }) else null,
                        onDecideShareRequest = if (!localOnly && accountKey != "local-device") { memberUid, approve ->
                            com.kho.glass.data.PocketBaseWarehouseSync.decideShareRequest(
                                remoteWarehouseId,
                                accountKey,
                                memberUid,
                                approve
                            )
                        } else null,
                        onReceiveNearbyShareCode = { joinWarehouseDialog = true },
                        accountDisplayName = accountDisplayName,
                        accountEmail = accountEmail,
                        accountPhoto = visibleAccountPhoto,
                        localOnly = localOnly,
                        syncError = syncError.takeUnless { localOnly },
                        onRetrySync = {
                            com.kho.glass.data.PocketBaseWarehouseSync.schedule(
                                context,
                                accountKey,
                                userId,
                                selectedWarehouseId,
                                remoteWarehouseId
                            )
                        },
                        canChangeAccount = onRequestSignIn != null,
                        onRequestSignIn = onRequestSignIn,
                        onEnableCodeSync = onEnableCodeSync,
                        onSignOut = onSignOut,
                        onPhotoChange = { photo ->
                            customAccountPhoto = photo
                            preferences.edit()
                                .putString("account_photo_$accountKey", photo)
                                .apply()
                        },
                        appearance = appearance,
                        products = products,
                        settingsBackupValues = collectSettingsBackupValues(preferences, warehousePreferencesPrefix),
                        qrBackupAccounts = receiveQrEntries.map { entry ->
                            SettingsQrAccount(
                                id = entry.id,
                                recipientName = entry.recipientName,
                                accountNumber = entry.accountNumber,
                                bankName = entry.bankName,
                                note = entry.note,
                                imagePath = entry.imagePath
                            )
                        },
                        onAppNameChange = { name ->
                            warehouses = warehouses.map { warehouse ->
                                if (warehouse.id == selectedWarehouseId) {
                                    warehouse.copy(name = name)
                                } else warehouse
                            }
                        },
                        onAppearanceChange = { appearance = it },
                        onBackupMessage = { vm.message = it },
                        onImport = vm::importInventory,
                        onExportSyncFile = { uri -> vm.exportSyncFile(uri, syncWindowDays) },
                        onImportSyncFile = { uri -> vm.importSyncFile(uri, syncAutoCreateMissing) },
                        onShareSyncFile = ::shareSyncFile,
                        onDeleteAllProducts = vm::permanentlyDeleteAllProducts,
                        onClearAllHistory = vm::clearAllHistory,
                        onClearAllWarehouseData = vm::clearAllWarehouseData,
                        lowStockNotificationsEnabled = lowStockNotificationsEnabled,
                        onLowStockNotificationsChange = { lowStockNotificationsEnabled = it },
                        syncAutoCreateMissing = syncAutoCreateMissing,
                        onSyncAutoCreateMissingChange = { syncAutoCreateMissing = it },
                        syncWindowDays = syncWindowDays,
                        onSyncWindowDaysChange = { syncWindowDays = it.coerceIn(1, 3650) },
                        archivedRetentionDays = archivedRetentionDays,
                        onArchivedRetentionDaysChange = { archivedRetentionDays = it.coerceIn(1, 3650) },
                        onApplySettingsBackup = { backup ->
                            val editor = preferences.edit()
                            backup.settings.forEach { (key, value) ->
                                val preferenceKey = if (key.startsWith("ui.")) {
                                    "${warehousePreferencesPrefix}${key.removePrefix("ui.")}"
                                } else key
                                when (key) {
                                    "theme_mode", "background_hex", "button_hex", "secondary_hex", "text_hex" -> editor.putString(key, value)
                                    "custom_text_enabled", "glass_effect_enabled", "low_stock_notifications_enabled",
                                    KhoViewModel.SYNC_AUTO_CREATE_KEY -> editor.putBoolean(key, value.toBoolean())
                                    "sync_window_days" -> value.toIntOrNull()?.let {
                                        editor.putInt(key, it.coerceIn(1, 3650))
                                    }
                                    LocalStore.ARCHIVED_RETENTION_DAYS_KEY -> value.toIntOrNull()?.let {
                                        editor.putInt(key, it.coerceIn(1, 3650))
                                    }
                                    "bottom_tab_height_dp", "bottom_tab_spacing_dp", "glass_blur_dp", "glass_alpha" ->
                                        value.toFloatOrNull()?.let { editor.putFloat(key, it) }
                                    "ui.sort_field", "ui.unit_filter" -> editor.putString(preferenceKey, value)
                                    "ui.sort_ascending" -> editor.putBoolean(preferenceKey, value.toBoolean())
                                    "ui.add_fab_x", "ui.add_fab_y", "ui.filter_fab_x", "ui.filter_fab_y",
                                    "ui.qr_fab_x", "ui.qr_fab_y" ->
                                        value.toFloatOrNull()?.let { editor.putFloat(preferenceKey, it) }
                                }
                            }
                            editor.apply()
                            appearance = appearance.copy(
                                mode = ThemeMode.entries.firstOrNull { it.name == backup.settings["theme_mode"] } ?: appearance.mode,
                                backgroundHex = backup.settings["background_hex"] ?: appearance.backgroundHex,
                                buttonHex = backup.settings["button_hex"] ?: appearance.buttonHex,
                                secondaryHex = backup.settings["secondary_hex"] ?: appearance.secondaryHex,
                                textHex = backup.settings["text_hex"] ?: appearance.textHex,
                                customTextEnabled = backup.settings["custom_text_enabled"]?.toBoolean() ?: appearance.customTextEnabled,
                                bottomTabHeightDp = backup.settings["bottom_tab_height_dp"]?.toFloatOrNull()?.coerceIn(48f, 72f) ?: appearance.bottomTabHeightDp,
                                bottomTabSpacingDp = backup.settings["bottom_tab_spacing_dp"]?.toFloatOrNull()?.coerceIn(0f, 24f) ?: appearance.bottomTabSpacingDp,
                                glassEffectEnabled = backup.settings["glass_effect_enabled"]?.toBoolean() ?: appearance.glassEffectEnabled,
                                glassBlurDp = backup.settings["glass_blur_dp"]?.toFloatOrNull()?.coerceIn(0f, 30f) ?: appearance.glassBlurDp,
                                glassBackgroundAlpha = backup.settings["glass_alpha"]?.toFloatOrNull()?.coerceIn(0f, 1f) ?: appearance.glassBackgroundAlpha
                            )
                            lowStockNotificationsEnabled = backup.settings["low_stock_notifications_enabled"]?.toBoolean() ?: lowStockNotificationsEnabled
                            syncAutoCreateMissing = backup.settings[KhoViewModel.SYNC_AUTO_CREATE_KEY]?.toBoolean() ?: syncAutoCreateMissing
                            syncWindowDays = backup.settings["sync_window_days"]?.toIntOrNull()?.coerceIn(1, 3650) ?: syncWindowDays
                            archivedRetentionDays = backup.settings[
                                LocalStore.ARCHIVED_RETENTION_DAYS_KEY
                            ]?.toIntOrNull()?.coerceIn(1, 3650) ?: archivedRetentionDays
                            sortField = backup.settings["ui.sort_field"]?.let { saved ->
                                SortField.entries.firstOrNull { it.name == saved }
                            } ?: sortField
                            unitFilter = backup.settings["ui.unit_filter"]?.let { saved ->
                                StockUnitFilter.entries.firstOrNull { it.name == saved }
                            } ?: unitFilter
                            sortAscending = backup.settings["ui.sort_ascending"]?.toBoolean() ?: sortAscending
                            fabX = backup.settings["ui.add_fab_x"]?.toFloatOrNull()?.coerceIn(0f, 1f) ?: fabX
                            fabY = backup.settings["ui.add_fab_y"]?.toFloatOrNull()?.coerceIn(0f, 1f) ?: fabY
                            filterFabX = backup.settings["ui.filter_fab_x"]?.toFloatOrNull()?.coerceIn(0f, 1f) ?: filterFabX
                            filterFabY = backup.settings["ui.filter_fab_y"]?.toFloatOrNull()?.coerceIn(0f, 1f) ?: filterFabY
                            qrX = backup.settings["ui.qr_fab_x"]?.toFloatOrNull()?.coerceIn(0f, 1f) ?: qrX
                            qrY = backup.settings["ui.qr_fab_y"]?.toFloatOrNull()?.coerceIn(0f, 1f) ?: qrY
                            warehouses = warehouses.map { if (it.id == selectedWarehouseId) it.copy(name = backup.warehouseName) else it }
                            receiveQrEntries = backup.qrAccounts.map { account ->
                                ReceiveQrEntry(account.id, account.recipientName, account.accountNumber, account.bankName, account.imagePath, account.note)
                            }
                            vm.message = "Đã phục hồi cài đặt, tên kho và thông tin mã QR."
                        }
                    )
                    6 -> SearchScreen(
                        products = products,
                        vm = vm,
                        unitFilter = unitFilter,
                        sortField = sortField,
                        sortAscending = sortAscending,
                        onImageClick = { zoomedProduct = it },
                        onProductDetails = { selectedSearchProduct = it },
                        onProductEdit = {
                            selectedSearchProduct = null
                            productEditTarget = it
                            tab = 0
                        }
                    )
                    8 -> Inventory(
                        products,
                        archivedProducts,
                        vm,
                        archivedRetentionDays = archivedRetentionDays,
                        recentOnly = true,
                        productFilter = ProductFilter.ALL,
                        unitFilter = StockUnitFilter.ALL,
                        sortField = SortField.STOCK,
                        sortAscending = false,
                        gridState = inventoryGridState,
                        isRefreshing = inventoryRefreshing,
                        onRefresh = ::refreshInventory
                    )
                    7 -> WarehouseManagerScreen(
                        warehouses = warehouses,
                        activeWarehouseId = selectedWarehouseId,
                        onSelect = { warehouse ->
                            selectedWarehouseId = warehouse.id
                            productFilter = ProductFilter.ALL
                            recentOnly = false
                            vm.query = ""
                            tab = 0
                        },
                        onAdd = { addWarehouseDialog = true },
                        onJoin = { joinWarehouseDialog = true },
                        onManage = { warehouseAction = it }
                    )
                    9 -> ReceiveQrScreen(
                        entries = receiveQrEntries,
                        selectedIndex = selectedQrIndex,
                        onSelectIndex = { selectedQrIndex = it },
                        onAdd = {
                            qrEditorTargetId = null
                            qrEditorImagePath = null
                            qrEditorOriginalImagePath = null
                            showQrEditor = true
                        },
                        onManage = { qrActionsVisible = true }
                    )
                    else -> Reports(
                        products = products,
                        archivedProducts = archivedProducts,
                        orders = orders,
                        orderLines = orderLines,
                        unreadLowStockCount = unreadLowStockIds.size,
                        initialTab = reportsStartTab,
                        onMarkLowStockRead = {
                            val current = currentLowStockLevelsUpdated
                            knownLowStockLevels = current
                            unreadLowStockIds = emptySet()
                            preferences.edit()
                                .putStringSet(
                                    "${warehousePreferencesPrefix}known_low_stock_levels",
                                    current.map { (id, stock) -> "$id|$stock" }.toSet()
                                )
                                .putStringSet(
                                    "${warehousePreferencesPrefix}unread_low_stock_ids",
                                    emptySet()
                                )
                                .apply()
                        }
                    )
                }
                }
                productAddedMessage?.let { message ->
                    ProductAddedBanner(
                        message = message,
                        onDismiss = { productAddedMessage = null },
                        modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp)
                    )
                }
                qrUndoNotice?.let { deletion ->
                    QrUndoBanner(
                        message = "Đã xóa tab “${deletion.entry.recipientName}”",
                        onUndo = {
                            receiveQrEntries = receiveQrEntries.toMutableList().apply {
                                add(deletion.index.coerceIn(0, size), deletion.entry)
                            }
                            pendingQrDelete = null
                            qrUndoNotice = null
                        },
                        onDismiss = {
                            qrUndoNotice = null
                        },
                        modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp)
                    )
                }
                pendingArchiveDeleteIds.takeIf { it.isNotEmpty() }?.let { deletedIds ->
                    QrUndoBanner(
                        message = "Đã xóa ${deletedIds.size} sản phẩm khỏi kho",
                        durationMillis = 5_000,
                        onUndo = {
                            vm.undoPermanentlyDeletedProducts(deletedIds)
                            pendingArchiveDeleteIds = emptyList()
                        },
                        onDismiss = { pendingArchiveDeleteIds = emptyList() },
                        modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp)
                    )
                }
                qrImagePickerMessage?.let { message ->
                    ProductAddedBanner(
                        message = message,
                        onDismiss = { qrImagePickerMessage = null },
                        modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp)
                    )
                }
                if ((tab == 0 || tab == 8) && !isLandscape) {
                    val fabSize = 56.dp
                    val fabMargin = 16.dp
                    val bottomReserve = BOTTOM_BAR_CLEARANCE
                    val density = LocalDensity.current
                    val archiveActions = tab == 0 &&
                        productFilter == ProductFilter.ARCHIVED &&
                        archivedSelectionMode
                    val selectedIds = selectedArchivedProductIds.toList()
                    FloatingActionButton(
                        onClick = {
                            if (archiveActions) {
                                if (selectedIds.isNotEmpty()) confirmBulkArchiveDelete = true
                            } else vm.addDialog = true
                        },
                        modifier = Modifier
                            .offset(
                                x = fabMargin +
                                    (maxWidth - fabSize - fabMargin * 2).coerceAtLeast(0.dp) * fabX,
                                y = fabMargin +
                                    (maxHeight - fabSize - fabMargin * 2 - bottomReserve).coerceAtLeast(0.dp) * fabY
                            )
                            .size(fabSize)
                            .pointerInput(
                                containerWidth,
                                containerHeight,
                                archivedSelectionMode,
                                selectedArchivedProductIds
                            ) {
                                awaitEachGesture {
                                    val down = awaitFirstDown(requireUnconsumed = false)
                                    val downAt = SystemClock.uptimeMillis()
                                    var dragging = false
                                    var finished = false
                                    while (!finished) {
                                        val event = awaitPointerEvent()
                                        val change = event.changes.firstOrNull {
                                            it.id == down.id
                                        }
                                        if (change == null) {
                                            finished = true
                                        } else if (!change.pressed) {
                                            if (!dragging &&
                                                SystemClock.uptimeMillis() - downAt < 1_000L
                                            ) {
                                                if (archiveActions) {
                                                    if (selectedIds.isNotEmpty()) {
                                                        confirmBulkArchiveDelete = true
                                                    }
                                                } else vm.addDialog = true
                                            }
                                            finished = true
                                        } else if (
                                            SystemClock.uptimeMillis() - downAt >= 1_000L
                                        ) {
                                            dragging = true
                                            val availableWidth =
                                                with(density) {
                                                    (containerWidth - fabSize - fabMargin * 2)
                                                        .coerceAtLeast(0.dp).toPx()
                                                }
                                            val availableHeight =
                                                with(density) {
                                                    (containerHeight - fabSize - fabMargin * 2 - bottomReserve)
                                                        .coerceAtLeast(0.dp).toPx()
                                                }
                                            updateFabPosition(
                                                change.positionChange(),
                                                availableWidth,
                                                availableHeight
                                            )
                                            change.consume()
                                        }
                                    }
                                }
                            },
                        containerColor = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.onBackground,
                        shape = CircleShape,
                        elevation = androidx.compose.material3.FloatingActionButtonDefaults.elevation(
                            0.dp, 0.dp, 0.dp, 0.dp
                        )
                    ) {
                        FrostedBackdrop(
                            modifier = Modifier.fillMaxSize(),
                            tint = MaterialTheme.colorScheme.background,
                            enabled = appearance.glassEffectEnabled,
                            shape = CircleShape,
                            backdrop = glassBackdropState,
                            blurRadius = appearance.glassBlurDp.dp,
                            tintAlpha = appearance.glassBackgroundAlpha
                        ) {
                            Icon(
                                if (archiveActions) Icons.Default.Edit else Icons.Default.Add,
                                contentDescription = if (archiveActions) {
                                    "Xóa các sản phẩm đã chọn"
                                } else {
                                    "Nhấn giữ 1 giây để di chuyển; chạm để thêm sản phẩm"
                                },
                                tint = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.align(Alignment.Center).size(24.dp)
                            )
                        }
                    }
                    FloatingActionButton(
                        onClick = {
                            if (archiveActions) {
                                if (selectedIds.isNotEmpty()) {
                                    vm.reactivateProducts(selectedIds)
                                    selectedArchivedProductIds = emptySet()
                                    archivedSelectionMode = false
                                }
                            } else tab = 9
                        },
                        modifier = Modifier
                            .offset(
                                x = fabMargin +
                                    (containerWidth - fabSize - fabMargin * 2)
                                        .coerceAtLeast(0.dp) * qrX,
                                y = fabMargin +
                                    (containerHeight - fabSize - fabMargin * 2 - bottomReserve)
                                        .coerceAtLeast(0.dp) * qrY
                            )
                            .size(fabSize)
                            .pointerInput(
                                containerWidth,
                                containerHeight,
                                archivedSelectionMode,
                                selectedArchivedProductIds
                            ) {
                                awaitEachGesture {
                                    val down = awaitFirstDown(requireUnconsumed = false)
                                    val downAt = SystemClock.uptimeMillis()
                                    var dragging = false
                                    var finished = false
                                    while (!finished) {
                                        val event = awaitPointerEvent()
                                        val change = event.changes.firstOrNull {
                                            it.id == down.id
                                        }
                                        if (change == null) {
                                            finished = true
                                        } else if (!change.pressed) {
                                            if (!dragging &&
                                                SystemClock.uptimeMillis() - downAt < 1_000L
                                            ) {
                                                if (archiveActions) {
                                                    if (selectedIds.isNotEmpty()) {
                                                        vm.reactivateProducts(selectedIds)
                                                        selectedArchivedProductIds = emptySet()
                                                        archivedSelectionMode = false
                                                    }
                                                } else tab = 9
                                            }
                                            finished = true
                                        } else if (
                                            SystemClock.uptimeMillis() - downAt >= 1_000L
                                        ) {
                                            dragging = true
                                            val availableWidth = with(density) {
                                                (containerWidth - fabSize - fabMargin * 2)
                                                    .coerceAtLeast(0.dp).toPx()
                                            }
                                            val availableHeight = with(density) {
                                                (containerHeight - fabSize - fabMargin * 2 - bottomReserve)
                                                    .coerceAtLeast(0.dp).toPx()
                                            }
                                            if (availableWidth > 0f) {
                                                qrX = (
                                                    qrX + change.positionChange().x / availableWidth
                                                    ).coerceIn(0f, 1f)
                                            }
                                            if (availableHeight > 0f) {
                                                qrY = (
                                                    qrY + change.positionChange().y / availableHeight
                                                    ).coerceIn(0f, 1f)
                                            }
                                            change.consume()
                                        }
                                    }
                                }
                            },
                        containerColor = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.onBackground,
                        shape = CircleShape,
                        elevation = androidx.compose.material3.FloatingActionButtonDefaults.elevation(
                            0.dp, 0.dp, 0.dp, 0.dp
                        )
                    ) {
                        FrostedBackdrop(
                            modifier = Modifier.fillMaxSize(),
                            tint = MaterialTheme.colorScheme.background,
                            enabled = appearance.glassEffectEnabled,
                            shape = CircleShape,
                            backdrop = glassBackdropState,
                            blurRadius = appearance.glassBlurDp.dp,
                            tintAlpha = appearance.glassBackgroundAlpha
                        ) {
                            Icon(
                                if (archiveActions) Icons.Default.Restore else Icons.Default.QrCode2,
                                contentDescription = if (archiveActions) {
                                    "Khôi phục các sản phẩm đã chọn"
                                } else {
                                    "Nhấn giữ 1 giây để di chuyển; chạm để mở mã QR"
                                },
                                tint = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.align(Alignment.Center).size(24.dp)
                            )
                        }
                    }
                } else if (tab == 6) {
                    val fabSize = 56.dp
                    val fabMargin = 16.dp
                    val bottomReserve = if (isLandscape) 12.dp else BOTTOM_BAR_CLEARANCE
                    val density = LocalDensity.current
                    Box(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        FloatingActionButton(
                            onClick = { filterDialogVisible = true },
                            containerColor = Color.Transparent,
                            contentColor = MaterialTheme.colorScheme.onBackground,
                            shape = CircleShape,
                            elevation = androidx.compose.material3.FloatingActionButtonDefaults.elevation(
                                0.dp, 0.dp, 0.dp, 0.dp
                            ),
                            modifier = Modifier
                                .offset(
                                    x = fabMargin +
                                        (containerWidth - fabSize - fabMargin * 2)
                                            .coerceAtLeast(0.dp) *
                                        filterFabX,
                                    y = fabMargin +
                                        (containerHeight - fabSize - fabMargin * 2 - bottomReserve)
                                            .coerceAtLeast(0.dp) * filterFabY
                                )
                                .size(fabSize)
                                .pointerInput(containerWidth, containerHeight) {
                                    awaitEachGesture {
                                        val down = awaitFirstDown(requireUnconsumed = false)
                                        val downAt = SystemClock.uptimeMillis()
                                        var dragging = false
                                        var finished = false
                                        while (!finished) {
                                            val event = awaitPointerEvent()
                                            val change = event.changes.firstOrNull {
                                                it.id == down.id
                                            }
                                            if (change == null) {
                                                finished = true
                                            } else if (!change.pressed) {
                                                if (!dragging &&
                                                    SystemClock.uptimeMillis() - downAt < 1_000L
                                                ) {
                                                    filterDialogVisible = true
                                                }
                                                finished = true
                                            } else if (
                                                SystemClock.uptimeMillis() - downAt >= 1_000L
                                            ) {
                                                dragging = true
                                                val availableWidth = with(density) {
                                                    (containerWidth - fabSize - fabMargin * 2)
                                                        .coerceAtLeast(0.dp).toPx()
                                                }
                                                val availableHeight = with(density) {
                                                    (containerHeight - fabSize - fabMargin * 2 - bottomReserve)
                                                        .coerceAtLeast(0.dp).toPx()
                                                }
                                                if (availableWidth > 0f) {
                                                    filterFabX = (
                                                        filterFabX +
                                                            change.positionChange().x / availableWidth
                                                        ).coerceIn(0f, 1f)
                                                }
                                                if (availableHeight > 0f) {
                                                    filterFabY = (
                                                        filterFabY +
                                                            change.positionChange().y / availableHeight
                                                        ).coerceIn(0f, 1f)
                                                }
                                                change.consume()
                                            }
                                        }
                                    }
                                }
                        ) {
                            FrostedBackdrop(
                                modifier = Modifier.fillMaxSize(),
                                tint = MaterialTheme.colorScheme.background,
                                enabled = appearance.glassEffectEnabled,
                                shape = CircleShape,
                                backdrop = glassBackdropState,
                                blurRadius = appearance.glassBlurDp.dp,
                                tintAlpha = appearance.glassBackgroundAlpha
                            ) {
                                Icon(
                                    Icons.Default.FilterList,
                                    contentDescription = "Nhấn giữ 1 giây để di chuyển; chạm để lọc",
                                    modifier = Modifier.align(Alignment.Center).size(24.dp),
                                    tint = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }
                // Thanh tab nổi dùng cùng nền kính với menu ngăn kéo và các nút
                // nổi; nội dung phía sau vẫn thấy mờ và vẫn tương tác được.
                val tabItems = listOf(
                    "Kho" to Icons.Default.Inventory2,
                    "Lịch sử" to Icons.Default.ReceiptLong,
                    "Bán hàng" to Icons.Default.ShoppingCart
                )
                val selectTab: (Int) -> Unit = { index ->
                    tab = index
                    if (index == 0) {
                        productFilter = ProductFilter.ALL
                        recentOnly = false
                        scope.launch { inventoryGridState.animateScrollToItem(0) }
                    }
                }
                if (!isLandscape) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .padding(bottom = 6.dp)
                    ) {
                        FrostedBackdrop(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 8.dp)
                                .height(appearance.bottomTabHeightDp.dp)
                                .pointerInput(Unit) {
                                    var dragged = 0f
                                    detectHorizontalDragGestures(
                                        onDragStart = { dragged = 0f },
                                        onDragEnd = {
                                            if (dragged > 56.dp.toPx()) {
                                                scope.launch { drawerState.open() }
                                            }
                                            dragged = 0f
                                        },
                                        onDragCancel = { dragged = 0f }
                                    ) { _, dragAmount ->
                                        dragged += dragAmount
                                    }
                                },
                            tint = MaterialTheme.colorScheme.background,
                            enabled = appearance.glassEffectEnabled,
                            shape = RoundedCornerShape(percent = 50),
                            backdrop = glassBackdropState,
                            blurRadius = appearance.glassBlurDp.dp,
                            tintAlpha = appearance.glassBackgroundAlpha
                        ) {
                            val selectedIndex = if (tab == 8) 0 else tab.coerceIn(0, tabItems.lastIndex)
                            val indicatorColor = MaterialTheme.colorScheme.secondaryContainer
                            Canvas(Modifier.matchParentSize().padding(horizontal = 10.dp)) {
                                val gap = appearance.bottomTabSpacingDp.dp.toPx()
                                val slotWidth = (size.width - gap * (tabItems.size - 1)) / tabItems.size
                                val inset = 4.dp.toPx()
                                val heightInset = 7.dp.toPx()
                                drawRoundRect(
                                    color = indicatorColor,
                                    topLeft = Offset(
                                        x = selectedIndex * (slotWidth + gap) + inset,
                                        y = heightInset
                                    ),
                                    size = androidx.compose.ui.geometry.Size(
                                        width = (slotWidth - inset * 2).coerceAtLeast(0f),
                                        height = (size.height - heightInset * 2).coerceAtLeast(0f)
                                    ),
                                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(
                                        x = size.height / 2,
                                        y = size.height / 2
                                    )
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp),
                                horizontalArrangement = Arrangement.spacedBy(
                                    appearance.bottomTabSpacingDp.dp
                                ),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                tabItems.forEachIndexed { index, (title, icon) ->
                                    val selected = tab == index || (index == 0 && tab == 8)
                                    Box(
                                        modifier = Modifier.weight(1f).fillMaxHeight()
                                            .clickable { selectTab(index) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            icon,
                                            contentDescription = title,
                                            tint = if (selected) {
                                                MaterialTheme.colorScheme.onSecondaryContainer
                                            } else {
                                                MaterialTheme.colorScheme.onBackground
                                            },
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val archiveActions = tab == 0 &&
                        productFilter == ProductFilter.ARCHIVED &&
                        archivedSelectionMode
                    val quickActions = tab == 0 || tab == 8
                    val selectedIds = selectedArchivedProductIds.toList()
                    val railGap = appearance.bottomTabSpacingDp.dp
                    val actionRailCount = 3 + if (quickActions) 1 else 0
                    val tabRailCount = tabItems.size + when {
                        !quickActions -> 0
                        archiveActions -> 2
                        else -> 1
                    }
                    val slotShape = RoundedCornerShape(percent = 50)
                    // The two groups split to the two screen edges instead of one
                    // shared bar, so each side keeps a symmetric, thumb-sized rail.
                    @Composable
                    fun RailSlot(
                        icon: androidx.compose.ui.graphics.vector.ImageVector,
                        description: String,
                        modifier: Modifier = Modifier,
                        selected: Boolean = false,
                        onClick: () -> Unit
                    ) {
                        Box(
                            modifier = modifier
                                .fillMaxWidth()
                                .clip(slotShape)
                                .background(
                                    if (selected) {
                                        MaterialTheme.colorScheme.secondaryContainer
                                    } else {
                                        Color.Transparent
                                    }
                                )
                                .clickable { onClick() },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                icon,
                                contentDescription = description,
                                tint = if (selected) {
                                    MaterialTheme.colorScheme.onSecondaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onBackground
                                },
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .windowInsetsPadding(WindowInsets.displayCutout)
                            .padding(start = 10.dp)
                    ) {
                        FrostedBackdrop(
                            modifier = Modifier
                                .width(56.dp)
                                .height(56.dp * actionRailCount + railGap * (actionRailCount - 1) + 14.dp)
                                .pointerInput(Unit) {
                                    var dragged = 0f
                                    detectHorizontalDragGestures(
                                        onDragStart = { dragged = 0f },
                                        onDragEnd = {
                                            if (dragged > 56.dp.toPx()) {
                                                scope.launch { drawerState.open() }
                                            }
                                            dragged = 0f
                                        },
                                        onDragCancel = { dragged = 0f }
                                    ) { _, dragAmount ->
                                        dragged += dragAmount
                                    }
                                },
                            tint = MaterialTheme.colorScheme.background,
                            enabled = appearance.glassEffectEnabled,
                            shape = RoundedCornerShape(percent = 50),
                            backdrop = glassBackdropState,
                            blurRadius = appearance.glassBlurDp.dp,
                            tintAlpha = appearance.glassBackgroundAlpha
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize().padding(vertical = 7.dp),
                                verticalArrangement = Arrangement.spacedBy(railGap),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                RailSlot(
                                    Icons.Default.Menu,
                                    "Mở menu",
                                    Modifier.weight(1f)
                                ) { scope.launch { drawerState.open() } }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                        .clip(slotShape)
                                        .pointerInput(tab) {
                                            detectTapGestures(
                                                onTap = {
                                                    tab = 6
                                                    productFilter = ProductFilter.ALL
                                                    recentOnly = false
                                                },
                                                onLongPress = {
                                                    if (tab == 0 || tab == 8) {
                                                        filterDialogVisible = true
                                                    } else {
                                                        tab = 6
                                                        productFilter = ProductFilter.ALL
                                                        recentOnly = false
                                                    }
                                                }
                                            )
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.Search,
                                        contentDescription = "Tìm sản phẩm",
                                        tint = MaterialTheme.colorScheme.onBackground,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                        .clip(slotShape)
                                        .clickable {
                                            reportsStartTab = 1
                                            tab = 5
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    BadgedBox(
                                        badge = {
                                            if (unreadLowStockIds.isNotEmpty()) {
                                                Badge { Text(unreadLowStockIds.size.toString()) }
                                            }
                                        }
                                    ) {
                                        Icon(
                                            Icons.Default.Notifications,
                                            contentDescription = "Thông báo và báo cáo",
                                            tint = MaterialTheme.colorScheme.onBackground,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                }
                                if (quickActions) {
                                    RailSlot(
                                        Icons.Default.QrCode2,
                                        "Mã QR",
                                        Modifier.weight(1f)
                                    ) { tab = 9 }
                                }
                            }
                        }
                    }
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .windowInsetsPadding(WindowInsets.displayCutout)
                            .padding(end = 10.dp)
                    ) {
                        FrostedBackdrop(
                            modifier = Modifier
                                .width(56.dp)
                                .height(56.dp * tabRailCount + railGap * (tabRailCount - 1) + 14.dp)
                                .pointerInput(Unit) {
                                    var dragged = 0f
                                    detectHorizontalDragGestures(
                                        onDragStart = { dragged = 0f },
                                        onDragEnd = {
                                            if (dragged < -56.dp.toPx()) {
                                                scope.launch { drawerState.open() }
                                            }
                                            dragged = 0f
                                        },
                                        onDragCancel = { dragged = 0f }
                                    ) { _, dragAmount ->
                                        dragged += dragAmount
                                    }
                                },
                            tint = MaterialTheme.colorScheme.background,
                            enabled = appearance.glassEffectEnabled,
                            shape = RoundedCornerShape(percent = 50),
                            backdrop = glassBackdropState,
                            blurRadius = appearance.glassBlurDp.dp,
                            tintAlpha = appearance.glassBackgroundAlpha
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize().padding(vertical = 7.dp),
                                verticalArrangement = Arrangement.spacedBy(railGap),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                tabItems.forEachIndexed { index, (title, icon) ->
                                    RailSlot(
                                        icon,
                                        title,
                                        Modifier.weight(1f),
                                        selected = tab == index || (index == 0 && tab == 8)
                                    ) { selectTab(index) }
                                }
                                if (quickActions) {
                                    if (archiveActions) {
                                        RailSlot(
                                            Icons.Default.Edit,
                                            "Xóa sản phẩm đã chọn",
                                            Modifier.weight(1f)
                                        ) {
                                            if (selectedIds.isNotEmpty()) {
                                                confirmBulkArchiveDelete = true
                                            }
                                        }
                                        RailSlot(
                                            Icons.Default.Restore,
                                            "Khôi phục sản phẩm đã chọn",
                                            Modifier.weight(1f)
                                        ) {
                                            if (selectedIds.isNotEmpty()) {
                                                vm.reactivateProducts(selectedIds)
                                                selectedArchivedProductIds = emptySet()
                                                archivedSelectionMode = false
                                            }
                                        }
                                    } else {
                                        RailSlot(
                                            Icons.Default.Add,
                                            "Thêm sản phẩm",
                                            Modifier.weight(1f)
                                        ) {
                                            vm.addDialog = true
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (confirmBulkArchiveDelete) {
            val selectedCount = selectedArchivedProductIds.size
            GlassAlertDialog(
                onDismissRequest = { confirmBulkArchiveDelete = false },
                title = { DialogTitleWithClose("Xóa sản phẩm đã chọn?") { confirmBulkArchiveDelete = false } },
                text = {
                    Text(
                        "Xóa phần tồn đang ẩn của $selectedCount sản phẩm? " +
                            "Nếu sản phẩm đã ẩn toàn bộ, có thể hoàn tác trong 5 giây."
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        val ids = selectedArchivedProductIds.toList()
                        vm.deleteArchivedProductsWithUndo(ids) {
                            pendingArchiveDeleteIds = it
                        }
                        selectedArchivedProductIds = emptySet()
                        archivedSelectionMode = false
                        confirmBulkArchiveDelete = false
                    }) { Text("Xóa") }
                },
                dismissButton = {
                    TextButton(onClick = { confirmBulkArchiveDelete = false }) {
                        Text("Hủy")
                    }
                }
            )
        }

        if (showSyncChooser) {
            GlassAlertDialog(
                onDismissRequest = { showSyncChooser = false },
                title = { DialogTitleWithClose("Đồng bộ qua tệp") { showSyncChooser = false } },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            "Tệp đồng bộ gồm thay đổi kho trong $syncWindowDays ngày gần nhất, giá bán và đơn bán. " +
                                "Chia sẻ sang máy kia rồi nhận tệp để cập nhật."
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    showSyncChooser = false
                                    menuSyncExportLauncher.launch(FileExportNames.sync())
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Download, contentDescription = null)
                                Text(" Xuất file")
                            }
                            OutlinedButton(
                                onClick = {
                                    showSyncChooser = false
                                    shareSyncFile()
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Share, contentDescription = null)
                                Text(" Chia sẻ")
                            }
                        }
                        OutlinedButton(
                            onClick = {
                                showSyncChooser = false
                                menuSyncImportLauncher.launch(
                                    arrayOf(MovementSync.MIME_TYPE, "application/octet-stream", "*/*")
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.UploadFile, contentDescription = null)
                            Text(" Nhập file")
                        }
                    }
                },
                confirmButton = {},
                dismissButton = {}
            )
        }

        val syncRequest = vm.syncImportRequest
        incomingInventoryImport?.let { imported ->
            InventoryImportDialog(
                imported = imported,
                existingProducts = products,
                onDismiss = {
                    try { InventoryBackup.deleteImportedImages(imported) } catch (_: IOException) { }
                    incomingInventoryImport = null
                },
                onConfirm = { decisions ->
                    vm.importInventory(decisions)
                    incomingInventoryImport = null
                }
            )
        }
        if (syncRequest != null) {
            val missing = syncRequest.missingUnits
            var syncDontAskAgain by remember(syncRequest) { mutableStateOf(false) }
            GlassAlertDialog(
                onDismissRequest = { vm.dismissSyncImport() },
                title = {
                    DialogTitleWithClose("Có sản phẩm/đơn vị chưa có?") {
                        vm.dismissSyncImport()
                    }
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            "Tệp đồng bộ có ${missing.size} sản phẩm/đơn vị chưa có trong danh sách. " +
                                "Tạo mới rồi áp dụng số lượng tương ứng?"
                        )
                        missing.take(8).forEach { unit ->
                            Text(
                                "• ${unit.productName} · ${unit.unitName}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        if (missing.size > 8) {
                            Text(
                                "… và ${missing.size - 8} mục khác",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { syncDontAskAgain = !syncDontAskAgain },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = syncDontAskAgain,
                                onCheckedChange = { syncDontAskAgain = it }
                            )
                            Text(
                                "Không nhắc lại (có thể bật lại trong Cài đặt nâng cao)",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (syncDontAskAgain) syncAutoCreateMissing = true
                            vm.confirmSyncImport(dontAskAgain = syncDontAskAgain)
                        }
                    ) {
                        Text("Tạo & áp dụng")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { vm.dismissSyncImport() }) {
                        Text("Không nhập")
                    }
                }
            )
        }

        if (vm.addDialog) {
            ProductDialog(
                vm = vm,
                product = null,
                initialImageUri = pendingProductImageUri,
                onDismiss = {
                    vm.addDialog = false
                    pendingProductImageUri = null
                }
            )
        }
        if (accountDialogVisible) {
            AccountChooserDialog(
                displayName = accountDisplayName,
                email = accountEmail,
                photo = visibleAccountPhoto,
                localOnly = localOnly,
                canSignIn = onRequestSignIn != null,
                onDismiss = { accountDialogVisible = false },
                onAddAccount = {
                    accountDialogVisible = false
                    onRequestSignIn?.invoke()
                },
                onEnableCodeSync = onEnableCodeSync?.let { enableSync ->
                    {
                        accountDialogVisible = false
                        enableSync()
                    }
                },
                onSignOut = onSignOut?.let { signOut ->
                    {
                        accountDialogVisible = false
                        signOut()
                    }
                }
            )
        }
        zoomedProduct?.let { product ->
            ProductImageViewer(product = product, onDismiss = { zoomedProduct = null })
        }
        selectedSearchProduct?.let { product ->
            ProductQuickDetailsDialog(
                product = product,
                onDismiss = { selectedSearchProduct = null },
                onEdit = {
                    selectedSearchProduct = null
                    productEditTarget = product
                    tab = 0
                },
                onViewInInventory = {
                    selectedSearchProduct = null
                    productFilter = ProductFilter.ALL
                    recentOnly = false
                    unitFilter = StockUnitFilter.ALL
                    scrollToInventoryProductId = product.id
                    highlightedInventoryProductId = product.id
                    tab = 0
                },
                onHide = {
                    vm.deactivateProduct(product.id)
                    selectedSearchProduct = null
                }
            )
        }
        productEditTarget?.let { product ->
            ProductDialog(
                vm = vm,
                product = product,
                onDismiss = { productEditTarget = null }
            )
        }
        if (filterDialogVisible) {
            ProductFilterDialog(
                unitFilter = unitFilter,
                sortField = sortField,
                sortAscending = sortAscending,
                onUnitFilterChange = { unitFilter = it },
                onSortFieldChange = { sortField = it },
                onSortAscendingChange = { sortAscending = it },
                onDismiss = { filterDialogVisible = false }
            )
        }
        if (qrActionsVisible) {
            QrActionsDialog(
                hasEntries = receiveQrEntries.isNotEmpty(),
                onAdd = {
                    qrActionsVisible = false
                    qrEditorTargetId = null
                    qrEditorImagePath = null
                    qrEditorOriginalImagePath = null
                    qrEditorCreatedImages = emptyList()
                    showQrEditor = true
                },
                onEdit = {
                    qrActionsVisible = false
                    qrManagerVisible = true
                },
                onDismiss = { qrActionsVisible = false }
            )
        }
        if (qrManagerVisible) {
            QrManagerDialog(
                entries = receiveQrEntries,
                onEdit = { entry ->
                    qrManagerVisible = false
                    qrEditorTargetId = entry.id
                    qrEditorImagePath = entry.imagePath
                    qrEditorOriginalImagePath = entry.imagePath
                    qrEditorCreatedImages = emptyList()
                    showQrEditor = true
                },
                onDelete = { entry, index ->
                    val selectedEntryId = receiveQrEntries.getOrNull(selectedQrIndex)?.id
                    pendingQrDelete?.let { previous ->
                        try {
                            InventoryBackup.deleteImages(
                                listOfNotNull(previous.entry.imagePath)
                            )
                        } catch (failure: IOException) {
                            qrImagePickerMessage =
                                "Không dọn được ảnh QR: ${failure.localizedMessage ?: "lỗi tệp"}"
                        }
                    }
                    val deletion = PendingQrDelete(entry, index)
                    pendingQrDelete = deletion
                    qrUndoNotice = deletion
                    receiveQrEntries = receiveQrEntries.filterNot { it.id == entry.id }
                    selectedQrIndex = if (selectedEntryId == entry.id) {
                        (index - 1).coerceAtLeast(0)
                    } else {
                        receiveQrEntries.indexOfFirst { it.id == selectedEntryId }.coerceAtLeast(0)
                    }
                    qrManagerVisible = false
                },
                onDismiss = { qrManagerVisible = false }
            )
        }
        if (showQrEditor) {
            val existingQr = receiveQrEntries.firstOrNull { it.id == qrEditorTargetId }
            QrEntryDialog(
                initialEntry = existingQr,
                imagePath = qrEditorImagePath,
                onPickImage = { qrImagePicker.launch("image/*") },
                onCaptureImage = ::captureQrImage,
                onDismiss = {
                    try {
                        InventoryBackup.deleteImages(
                            qrEditorCreatedImages.filter { it != qrEditorOriginalImagePath }
                        )
                    } catch (failure: IOException) {
                        qrImagePickerMessage =
                            "Không dọn được ảnh QR tạm: ${failure.localizedMessage ?: "lỗi tệp"}"
                    }
                    qrEditorCreatedImages = emptyList()
                    showQrEditor = false
                },
                onSave = { recipient, account, bank, imagePath, note ->
                    val savedEntry = if (existingQr == null) {
                        ReceiveQrEntry(
                            id = UUID.randomUUID().toString(),
                            recipientName = recipient,
                            accountNumber = account,
                            bankName = bank,
                            imagePath = imagePath,
                            note = note
                        )
                    } else {
                        existingQr.copy(
                            recipientName = recipient,
                            accountNumber = account,
                            bankName = bank,
                            imagePath = imagePath,
                            note = note
                        )
                    }
                    receiveQrEntries = if (existingQr == null) {
                        receiveQrEntries + savedEntry
                    } else {
                        receiveQrEntries.map {
                            if (it.id == savedEntry.id) savedEntry else it
                        }
                    }
                    selectedQrIndex = receiveQrEntries.indexOfFirst { it.id == savedEntry.id }
                        .coerceAtLeast(0)
                    try {
                        InventoryBackup.deleteImages(
                            qrEditorCreatedImages.filter { it != imagePath }
                        )
                        if (
                            existingQr?.imagePath != null &&
                            existingQr.imagePath != imagePath
                        ) {
                            InventoryBackup.deleteImages(listOf(existingQr.imagePath))
                        }
                    } catch (failure: IOException) {
                        qrImagePickerMessage =
                            "Không dọn được ảnh QR cũ: ${failure.localizedMessage ?: "lỗi tệp"}"
                    }
                    qrEditorCreatedImages = emptyList()
                    showQrEditor = false
                }
            )
        }
        qrCropUri?.let { sourceUri ->
            PhotoCropDialog(
                sourceUri = sourceUri,
                sourceBitmap = null,
                onDismiss = {
                    qrCropUri = null
                    qrCropSourceSize = null
                    qrCropFile = null
                },
                onCropComplete = { bitmap ->
                    val sourceSize = qrCropSourceSize
                    qrCropUri = null
                    qrCropSourceSize = null
                    scope.launch {
                        try {
                            val savedPath = withContext(Dispatchers.IO) {
                                persistProductImage(context, null, bitmap, sourceSize)
                            }
                            qrEditorImagePath = savedPath
                            qrEditorCreatedImages = qrEditorCreatedImages + savedPath
                        } catch (failure: IOException) {
                            if (!bitmap.isRecycled) bitmap.recycle()
                            qrImagePickerMessage =
                                "Không lưu được ảnh QR đã chỉnh: ${failure.localizedMessage ?: "lỗi tệp"}"
                        } finally {
                            qrCropFile?.delete()
                            qrCropFile = null
                        }
                    }
                },
                onCropError = {}
            )
        }
        if (showSharedImageDialog && sharedImageUri != null) {
            SharedImageDialog(
                products = products,
                query = sharedProductQuery,
                working = handlingSharedImage,
                onQueryChange = { sharedProductQuery = it },
                onCreateNew = {
                    pendingProductImageUri = sharedImageUri
                    vm.addDialog = true
                    showSharedImageDialog = false
                    onSharedImageHandled()
                },
                onSelectProduct = { product ->
                    sharedCropUri = sharedImageUri
                    sharedCropProduct = product
                    showSharedImageDialog = false
                    onSharedImageHandled()
                },
                onDismiss = {
                    showSharedImageDialog = false
                    onSharedImageHandled()
                }
            )
        }
        sharedCropUri?.let { uri ->
            PhotoCropDialog(
                sourceUri = uri,
                sourceBitmap = null,
                onDismiss = {
                    sharedCropUri = null
                    sharedCropProduct = null
                },
                onCropComplete = { bitmap ->
                    val target = sharedCropProduct
                    sharedCropUri = null
                    sharedCropProduct = null
                    if (target != null) {
                        scope.launch {
                            handlingSharedImage = true
                            try {
                                val imagePath = withContext(Dispatchers.IO) {
                                    persistProductImage(
                                        context,
                                        null,
                                        bitmap,
                                        queryImageSize(context, uri)
                                    )
                                }
                                vm.updateProduct(target.id, target.name, imagePath)
                            } catch (failure: IOException) {
                                vm.message =
                                    "Không lưu được ảnh chia sẻ: ${failure.localizedMessage ?: "lỗi tệp"}"
                            } finally {
                                handlingSharedImage = false
                            }
                        }
                    }
                },
                onCropError = { message ->
                    vm.message = "Không cắt được ảnh chia sẻ: $message"
                }
            )
        }
        if (addWarehouseDialog) {
            WarehouseNameDialog(
                title = "Thêm kho",
                initialName = "",
                confirmText = "Tạo kho",
                onDismiss = { addWarehouseDialog = false },
                onSave = { name ->
                    val warehouse = WarehouseInfo(UUID.randomUUID().toString(), name)
                    warehouses = warehouses + warehouse
                    selectedWarehouseId = warehouse.id
                    productFilter = ProductFilter.ALL
                    recentOnly = false
                    vm.query = ""
                    tab = 0
                    addWarehouseDialog = false
                    vm.message = "Đã tạo kho mới."
                }
            )
        }
        if (joinWarehouseDialog) {
            WarehouseCodeDialog(
                initialCode = pendingSharedWarehouseCode.orEmpty(),
                onDismiss = {
                    joinWarehouseDialog = false
                    pendingSharedWarehouseCode = null
                },
                onJoin = { code ->
                    joinWarehouseDialog = false
                    pendingSharedWarehouseCode = null
                    if (localOnly || accountKey == "local-device") {
                        vm.message = "Hãy đăng nhập PocketBase trước khi nhập mã kho."
                    } else {
                        scope.launch {
                            try {
                                val cloudId =
                                com.kho.glass.data.PocketBaseWarehouseSync.joinWithShareCode(
                                        code,
                                        accountKey
                                    )
                                val warehouse = WarehouseInfo(
                                    id = UUID.randomUUID().toString(),
                                    name = "Kho được chia sẻ",
                                    cloudId = cloudId
                                )
                                warehouses = warehouses + warehouse
                                selectedWarehouseId = warehouse.id
                                productFilter = ProductFilter.ALL
                                recentOnly = false
                                vm.query = ""
                                tab = 0
                                vm.message =
                                    "Đã gửi yêu cầu tham gia. Chờ chủ kho duyệt trước khi đồng bộ dữ liệu."
                            } catch (error: kotlinx.coroutines.CancellationException) {
                                throw error
                            } catch (error: IOException) {
                                vm.message = "Không kết nối được kho: " +
                                    (error.localizedMessage ?: "lỗi PocketBase")
                            } catch (error: IllegalArgumentException) {
                                vm.message = error.message ?: "Mã kho không hợp lệ."
                            } catch (error: IllegalStateException) {
                                vm.message = error.message ?: "Không thể kết nối kho."
                            }
                        }
                    }
                }
            )
        }
        incomingWarehouseShare?.let { sharedWarehouse ->
            GlassAlertDialog(
                onDismissRequest = {
                    SettingsBackup.deleteImportedImages(sharedWarehouse)
                    incomingWarehouseShare = null
                },
                title = {
                    DialogTitleWithClose("Nhận kho “${sharedWarehouse.warehouseName}”") {
                        SettingsBackup.deleteImportedImages(sharedWarehouse)
                        incomingWarehouseShare = null
                    }
                },
                text = {
                    Text(
                        "Tệp hợp lệ ql_kho. Thêm kho mới cùng tên và " +
                            "${sharedWarehouse.qrAccounts.size} mục QR/thông tin nhận tiền. " +
                            "Sản phẩm và tồn kho không nằm trong tệp này."
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        val name = sharedWarehouse.warehouseName.trim()
                        if (name.isBlank()) {
                            SettingsBackup.deleteImportedImages(sharedWarehouse)
                            incomingWarehouseShare = null
                            vm.message = "Tên kho trong tệp không hợp lệ."
                        } else {
                            val newId = UUID.randomUUID().toString()
                            val qrEntries = sharedWarehouse.qrAccounts.map { account ->
                                ReceiveQrEntry(
                                    account.id,
                                    account.recipientName,
                                    account.accountNumber,
                                    account.bankName,
                                    account.imagePath,
                                    account.note
                                )
                            }
                            preferences.edit().putString(
                                "receive_qr_entries_${userId}_$newId",
                                encodeReceiveQrEntries(qrEntries)
                            ).apply()
                            warehouses = warehouses + WarehouseInfo(newId, name)
                            selectedWarehouseId = newId
                            productFilter = ProductFilter.ALL
                            recentOnly = false
                            tab = 0
                            vm.query = ""
                            incomingWarehouseShare = null
                            vm.message = "Đã nhận kho “$name” và ${qrEntries.size} mục QR."
                        }
                    }) { Text("Thêm kho") }
                },
                dismissButton = {
                    TextButton(onClick = {
                        SettingsBackup.deleteImportedImages(sharedWarehouse)
                        incomingWarehouseShare = null
                    }) { Text("Hủy") }
                }
            )
        }
        shareCodeDialog?.let { code ->
            GlassAlertDialog(
                onDismissRequest = { shareCodeDialog = null },
                title = { DialogTitleWithClose("Mã chia sẻ kho") { shareCodeDialog = null } },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Chia sẻ mã này với người cần truy cập. Mỗi mã mới sẽ thay mã cũ.")
                        Text(code, style = MaterialTheme.typography.titleMedium)
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE)
                            as android.content.ClipboardManager
                        clipboard.setPrimaryClip(
                            android.content.ClipData.newPlainText("Mã kho", code)
                        )
                        shareCodeDialog = null
                        vm.message = "Đã sao chép mã kho."
                    }) { Text("Sao chép") }
                },
                dismissButton = {
                    TextButton(onClick = { shareCodeDialog = null }) { Text("Đóng") }
                }
            )
        }
        renameWarehouseTarget?.let { warehouse ->
            WarehouseNameDialog(
                title = "Đổi tên kho",
                initialName = warehouse.name,
                confirmText = "Lưu",
                onDismiss = { renameWarehouseTarget = null },
                onSave = { name ->
                    warehouses = warehouses.map {
                        if (it.id == warehouse.id) it.copy(name = name) else it
                    }
                    renameWarehouseTarget = null
                }
            )
        }
        warehouseAction?.let { warehouse ->
            GlassAlertDialog(
                onDismissRequest = { warehouseAction = null },
                title = { DialogTitleWithClose(warehouse.name) { warehouseAction = null } },
                text = {
                    Column {
                        Text("Chọn thao tác cho kho này.")
                        TextButton(onClick = {
                            warehouseAction = null
                            shareWarehouseFile(warehouse)
                        }) { Text("Chia sẻ kho") }
                        TextButton(onClick = {
                            warehouseAction = null
                            renameWarehouseTarget = warehouse
                        }) { Text("Đổi tên") }
                        TextButton(onClick = {
                            warehouseAction = null
                            exportWarehouseTarget = warehouse
                        }) { Text("Xuất ZIP sản phẩm") }
                        TextButton(
                            enabled = warehouses.size > 1,
                            onClick = {
                                warehouseAction = null
                                deleteWarehouseTarget = warehouse
                            }
                        ) { Text("Xóa kho") }
                        if (warehouses.size == 1) {
                            Text(
                                "Cần giữ lại ít nhất một kho.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { warehouseAction = null }) { Text("Đóng") }
                }
            )
        }
        deleteWarehouseTarget?.let { warehouse ->
            GlassAlertDialog(
                onDismissRequest = { deleteWarehouseTarget = null },
                title = { DialogTitleWithClose("Xóa kho “${warehouse.name}”?") { deleteWarehouseTarget = null } },
                text = {
                    Text("Sản phẩm, đơn hàng, lịch sử và dữ liệu trong kho này sẽ bị xóa khỏi thiết bị. Không thể hoàn tác.")
                },
                confirmButton = {
                    TextButton(onClick = {
                        val remaining = warehouses.filterNot { it.id == warehouse.id }
                        scope.launch {
                            try {
                                val undeletedImages = withContext(Dispatchers.IO) {
                                    LocalStore.deleteWarehouseDatabase(context, userId, warehouse.id)
                                }
                                warehouses = remaining
                                if (selectedWarehouseId == warehouse.id) {
                                    selectedWarehouseId = remaining.first().id
                                    tab = 0
                                    productFilter = ProductFilter.ALL
                                    recentOnly = false
                                    vm.query = ""
                                }
                                deleteWarehouseTarget = null
                                vm.message = if (undeletedImages.isEmpty()) {
                                    "Đã xóa kho “${warehouse.name}”."
                                } else {
                                    "Đã xóa kho; không xóa được ${undeletedImages.size} ảnh."
                                }
                            } catch (failure: IllegalStateException) {
                                vm.message = failure.localizedMessage ?: "Không xóa được dữ liệu kho."
                            } catch (failure: IOException) {
                                vm.message = failure.localizedMessage ?: "Không xóa được ảnh trong kho."
                            } catch (failure: SQLiteException) {
                                vm.message = failure.localizedMessage ?: "Không đọc được dữ liệu kho."
                            } catch (failure: SecurityException) {
                                vm.message = failure.localizedMessage ?: "Ứng dụng không được phép xóa dữ liệu kho."
                            }
                        }
                    }) { Text("Xóa kho") }
                },
                dismissButton = {
                    TextButton(onClick = { deleteWarehouseTarget = null }) { Text("Hủy") }
                }
            )
        }
        val warehouseExportLauncher = rememberLauncherForActivityResult(
            ActivityResultContracts.CreateDocument("application/zip")
        ) { uri ->
            val warehouse = exportWarehouseTarget
            exportWarehouseTarget = null
            if (uri != null && warehouse != null) {
                scope.launch {
                    try {
                        withContext(Dispatchers.IO) {
                            val warehouseStore = LocalStore(context, userId, warehouse.id)
                            try {
                                InventoryBackup.write(
                                    context,
                                    uri,
                                    warehouseStore.exportProducts()
                                )
                            } finally {
                                warehouseStore.close()
                            }
                        }
                        vm.message = "Đã xuất sản phẩm từ kho “${warehouse.name}”."
                    } catch (failure: IOException) {
                        vm.message = "Không xuất được ZIP: ${failure.localizedMessage ?: "lỗi tệp"}"
                    } catch (failure: IllegalStateException) {
                        vm.message = failure.localizedMessage ?: "Không thể đọc dữ liệu kho."
                    }
                }
            }
        }
        LaunchedEffect(exportWarehouseTarget) {
            exportWarehouseTarget?.let { warehouse ->
                val safeName = warehouse.name.replace(Regex("[\\\\/:*?\"<>|]"), "_")
                warehouseExportLauncher.launch("QL-kho-$safeName.zip")
            }
        }
        }
    }
}

@Composable
private fun Dashboard(products: List<Product>, orders: List<SalesOrder>) {
    val stockValue = products.sumOf { product ->
        product.branches.sumOf { calculateAmount(it.stock, it.buyPrice) }
    }
    val activeOrders = orders.filter { it.status != "CANCELLED" }
    val exported = activeOrders.sumOf { it.totalAmount }
    val receivable = activeOrders.sumOf { (it.totalAmount - it.paidAmount).coerceAtLeast(0L) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        contentPadding = PaddingValues(bottom = bottomClearance()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Tổng quan", style = MaterialTheme.typography.headlineMedium) }
        item { Metric("Giá trị tồn kho", money(stockValue)) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Metric("Giá trị đã xuất", money(exported), Modifier.weight(1f))
                Metric("Còn phải thu", money(receivable), Modifier.weight(1f))
            }
        }
        item {
            GlassCard {
                Text("Dữ liệu kho")
                Text("Đang lưu trên thiết bị để dùng offline.", color = MaterialTheme.colorScheme.primary)
            }
        }
        item { Text("Sản phẩm gần đây", style = MaterialTheme.typography.titleLarge) }
        if (products.isEmpty()) {
            item { EmptyState("Chưa có sản phẩm. Mở Kho và nhấn + để thêm.") }
        } else {
            items(products.take(5), key = { it.id }) { product ->
                GlassCard(Modifier.fillMaxWidth()) {
                    Text(product.name, style = MaterialTheme.typography.titleMedium)
                    product.branches.forEach { branch ->
                        Text(
                            "${branch.name}: ${quantity(branch.stock, branch.unitType)}",
                            color = if (isLowStock(branch)) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun WarehouseManagerScreen(
    warehouses: List<WarehouseInfo>,
    activeWarehouseId: String,
    onSelect: (WarehouseInfo) -> Unit,
    onAdd: () -> Unit,
    onJoin: () -> Unit,
    onManage: (WarehouseInfo) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        contentPadding = PaddingValues(bottom = bottomClearance()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Quản lý kho", style = MaterialTheme.typography.headlineSmall)
                TextButton(onClick = onJoin) { Text("Nhập mã") }
                IconButton(onClick = onAdd) {
                    Icon(Icons.Default.Add, contentDescription = "Thêm kho")
                }
            }
        }
        items(warehouses, key = { it.id }) { warehouse ->
            val isCurrent = warehouse.id == activeWarehouseId
            GlassCard(
                Modifier
                    .fillMaxWidth()
                    .combinedClickable(
                        onClick = { if (!isCurrent) onSelect(warehouse) },
                        onLongClick = { onManage(warehouse) }
                    )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Warehouse,
                        contentDescription = null,
                        tint = if (isCurrent) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                        Text(warehouse.name, style = MaterialTheme.typography.titleMedium)
                        Text(
                            if (isCurrent) "Kho hiện tại" else "Nhấn để chuyển · giữ để quản lý",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    if (isCurrent) {
                        Icon(Icons.Default.Check, contentDescription = "Đang chọn")
                    } else {
                        IconButton(onClick = { onManage(warehouse) }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "Tùy chọn kho")
                        }
                    }
                }
            }
        }
        item {
            Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.Add, contentDescription = null)
                Text("  Thêm kho")
            }
        }
    }
}

@Composable
private fun WarehouseCodeDialog(
    initialCode: String = "",
    onDismiss: () -> Unit,
    onJoin: (String) -> Unit
) {
    var code by remember(initialCode) { mutableStateOf(initialCode) }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Nhập mã kho", onDismiss) },
        text = {
            OutlinedTextField(
                value = code,
                onValueChange = { code = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Mã chia sẻ") },
                singleLine = true
            )
        },
        confirmButton = {
            TextButton(
                enabled = code.isNotBlank(),
                onClick = { onJoin(code.trim()) }
            ) { Text("Kết nối") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}

@Composable
private fun WarehouseNameDialog(
    title: String,
    initialName: String,
    confirmText: String,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var name by remember(initialName, title) { mutableStateOf(initialName) }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose(title, onDismiss) },
        text = {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Tên kho") },
                singleLine = true
            )
        },
        confirmButton = {
            TextButton(
                enabled = name.isNotBlank(),
                onClick = { onSave(name.trim()) }
            ) { Text(confirmText) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}

private fun warehouseRegistryKey(userId: String): String =
    "warehouse_registry_${UUID.nameUUIDFromBytes(userId.toByteArray())}"

private fun warehouseSelectionKey(userId: String): String =
    "warehouse_selected_${UUID.nameUUIDFromBytes(userId.toByteArray())}"

private fun loadWarehouses(
    preferences: android.content.SharedPreferences,
    userId: String
): List<WarehouseInfo> {
    val saved = preferences.getString(warehouseRegistryKey(userId), null)
    val warehouses = if (saved.isNullOrBlank()) {
        emptyList()
    } else {
        try {
            val array = JSONArray(saved)
            (0 until array.length()).mapNotNull { index ->
                val item = array.optJSONObject(index) ?: return@mapNotNull null
                val id = item.optString("id").takeIf { it.isNotBlank() }
                    ?: return@mapNotNull null
                val name = item.optString("name").trim().takeIf { it.isNotBlank() }
                    ?: return@mapNotNull null
                WarehouseInfo(
                    id = id,
                    name = name,
                    cloudId = (item.opt("cloudId") as? String)?.takeIf { it.isNotBlank() }
                )
            }
        } catch (_: JSONException) {
            emptyList()
        }
    }
    if (!saved.isNullOrBlank() && warehouses.isNotEmpty()) return warehouses.distinctBy { it.id }
    val defaultName = preferences.getString("app_name", "Quản lý kho") ?: "Quản lý kho"
    return (listOf(WarehouseInfo(DEFAULT_WAREHOUSE_ID, defaultName)) + warehouses)
        .distinctBy { it.id }
}

private fun encodeWarehouses(warehouses: List<WarehouseInfo>): String =
    JSONArray().apply {
        warehouses.forEach { warehouse ->
            put(
                JSONObject()
                    .put("id", warehouse.id)
                    .put("name", warehouse.name)
                    .put("cloudId", warehouse.cloudId ?: JSONObject.NULL)
            )
        }
    }.toString()

private fun decodeReceiveQrEntries(serialized: String?): List<ReceiveQrEntry> {
    if (serialized.isNullOrBlank()) return emptyList()
    return try {
        val rows = JSONArray(serialized)
        List(rows.length()) { index ->
            val row = rows.getJSONObject(index)
            ReceiveQrEntry(
                id = row.getString("id"),
                recipientName = row.getString("recipientName"),
                accountNumber = row.getString("accountNumber"),
                bankName = row.getString("bankName"),
                imagePath = if (row.isNull("imagePath")) null else {
                    row.getString("imagePath").takeIf { it.isNotBlank() }
                },
                note = row.optString("note", DEFAULT_QR_NOTE)
            )
        }
    } catch (failure: JSONException) {
        emptyList()
    }
}

private fun encodeReceiveQrEntries(entries: List<ReceiveQrEntry>): String =
    JSONArray().apply {
        entries.forEach { entry ->
            put(
                JSONObject()
                    .put("id", entry.id)
                    .put("recipientName", entry.recipientName)
                    .put("accountNumber", entry.accountNumber)
                    .put("bankName", entry.bankName)
                    .put("imagePath", entry.imagePath ?: JSONObject.NULL)
                    .put("note", entry.note)
            )
        }
    }.toString()

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ReceiveQrScreen(
    entries: List<ReceiveQrEntry>,
    selectedIndex: Int,
    onSelectIndex: (Int) -> Unit,
    onAdd: () -> Unit,
    onManage: () -> Unit
) {
    val context = LocalContext.current
    var fullscreenImagePath by remember { mutableStateOf<String?>(null) }
    val selectedEntry = entries.getOrNull(selectedIndex)
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (selectedEntry == null) {
            EmptyState("Chưa có mã QR nhận tiền.")
            Button(onClick = onAdd) {
                Icon(Icons.Default.Add, contentDescription = null)
                Text("  Thêm mã QR")
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = {
                        onSelectIndex((selectedIndex - 1 + entries.size) % entries.size)
                    },
                    enabled = entries.size > 1
                ) {
                    Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Mã QR trước")
                }
                Text(
                    "${selectedIndex + 1} / ${entries.size}",
                    style = MaterialTheme.typography.titleMedium
                )
                IconButton(
                    onClick = { onSelectIndex((selectedIndex + 1) % entries.size) },
                    enabled = entries.size > 1
                ) {
                    Icon(Icons.Default.KeyboardArrowRight, contentDescription = "Mã QR tiếp theo")
                }
            }
            Box(
                modifier = Modifier.size(260.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (selectedEntry.imagePath != null) {
                    AsyncImage(
                        model = File(selectedEntry.imagePath),
                        contentDescription = "Mã QR của ${selectedEntry.recipientName}",
                        modifier = Modifier.fillMaxSize().padding(12.dp).combinedClickable(
                            onClick = { fullscreenImagePath = selectedEntry.imagePath },
                            onLongClick = { shareQrImage(context, selectedEntry.imagePath) }
                        ),
                        contentScale = ContentScale.Fit
                    )
                } else {
                    Icon(
                        Icons.Default.QrCode2,
                        contentDescription = "Chưa thêm ảnh mã QR",
                        modifier = Modifier.size(112.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            OutlinedButton(
                onClick = {
                    copyQrText(
                        context,
                        "${selectedEntry.accountNumber} - ${selectedEntry.bankName} - " +
                            selectedEntry.recipientName,
                        "Đã sao chép thông tin chuyển khoản"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Share, contentDescription = null)
                Text("  Sao chép thông tin chuyển khoản")
            }
            QrInformationCard(
                "Người nhận",
                selectedEntry.recipientName,
                onCopy = {
                    copyQrText(context, selectedEntry.recipientName, "Đã sao chép tên người nhận")
                }
            )
            QrInformationCard(
                "Số tài khoản",
                selectedEntry.accountNumber,
                onCopy = {
                    copyQrText(context, selectedEntry.accountNumber, "Đã sao chép số tài khoản")
                }
            )
            QrInformationCard(
                "Ngân hàng",
                selectedEntry.bankName,
                onCopy = {
                    copyQrText(context, selectedEntry.bankName, "Đã sao chép tên ngân hàng")
                }
            )
            if (selectedEntry.note.isNotBlank()) {
                Text(
                    selectedEntry.note,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
            OutlinedButton(onClick = onManage) {
                Icon(Icons.Default.Edit, contentDescription = null)
                Text("  Quản lý mã QR")
            }
        }
        Spacer(Modifier.height(bottomClearance()))
    }
    fullscreenImagePath?.let { imagePath ->
        Dialog(
            onDismissRequest = { fullscreenImagePath = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Box(
                modifier = Modifier.fillMaxSize().background(Color.Black).combinedClickable(
                    onClick = { fullscreenImagePath = null },
                    onLongClick = { shareQrImage(context, imagePath) }
                ),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = File(imagePath),
                    contentDescription = "Mã QR toàn màn hình",
                    modifier = Modifier.fillMaxSize().padding(12.dp),
                    contentScale = ContentScale.Fit
                )
                Text(
                    "Nhấn để đóng · Nhấn giữ để chia sẻ",
                    modifier = Modifier.align(Alignment.BottomCenter).padding(24.dp),
                    color = Color.White,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun QrInformationCard(label: String, value: String, onCopy: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().combinedClickable(
            onClick = {},
            onLongClick = onCopy
        ),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
        )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            Text(value, style = MaterialTheme.typography.titleMedium, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        }
    }
}

private fun copyQrText(context: Context, value: String, message: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE)
        as android.content.ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText("Thông tin chuyển khoản", value))
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}

private fun shareQrImage(context: Context, imagePath: String) {
    try {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            File(imagePath)
        )
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "image/*"
            putExtra(Intent.EXTRA_STREAM, uri)
            clipData = ClipData.newUri(context.contentResolver, "Mã QR", uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(shareIntent, "Chia sẻ ảnh mã QR"))
    } catch (failure: IllegalArgumentException) {
        Toast.makeText(context, "Không tìm thấy ảnh mã QR để chia sẻ.", Toast.LENGTH_SHORT).show()
    } catch (failure: android.content.ActivityNotFoundException) {
        Toast.makeText(context, "Không có ứng dụng phù hợp để chia sẻ ảnh.", Toast.LENGTH_SHORT).show()
    }
}

@Composable
private fun QrActionsDialog(
    hasEntries: Boolean,
    onAdd: () -> Unit,
    onEdit: () -> Unit,
    onDismiss: () -> Unit
) {
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Quản lý mã QR", onDismiss) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onAdd, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Text("  Thêm QR")
                }
                OutlinedButton(
                    onClick = onEdit,
                    enabled = hasEntries,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Edit, contentDescription = null)
                    Text("  Sửa QR")
                }
            }
        },
        confirmButton = {}
    )
}

@Composable
private fun QrManagerDialog(
    entries: List<ReceiveQrEntry>,
    onEdit: (ReceiveQrEntry) -> Unit,
    onDelete: (ReceiveQrEntry, Int) -> Unit,
    onDismiss: () -> Unit
) {
    var menuEntryId by remember { mutableStateOf<String?>(null) }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Các tab mã QR", onDismiss) },
        text = {
            if (entries.isEmpty()) {
                EmptyState("Chưa có mã QR để sửa.")
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().heightIn(max = 360.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(entries, key = { it.id }) { entry ->
                        Card {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(start = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.QrCode2, contentDescription = null)
                                Column(Modifier.weight(1f).padding(10.dp)) {
                                    Text(entry.recipientName, style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        "${entry.bankName} · ${entry.accountNumber}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Box {
                                    IconButton(onClick = { menuEntryId = entry.id }) {
                                        Icon(Icons.Default.MoreVert, contentDescription = "Tùy chọn QR")
                                    }
                                    DropdownMenu(
                                        expanded = menuEntryId == entry.id,
                                        onDismissRequest = { menuEntryId = null }
                                    ) {
                                        DropdownMenuItem(
                                            text = { Text("Sửa") },
                                            onClick = {
                                                menuEntryId = null
                                                onEdit(entry)
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Xóa") },
                                            onClick = {
                                                menuEntryId = null
                                                onDelete(entry, entries.indexOf(entry))
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Đóng") }
        }
    )
}

@Composable
private fun QrEntryDialog(
    initialEntry: ReceiveQrEntry?,
    imagePath: String?,
    onPickImage: () -> Unit,
    onCaptureImage: () -> Unit,
    onSave: (
        recipient: String,
        account: String,
        bank: String,
        imagePath: String?,
        note: String
    ) -> Unit,
    onDismiss: () -> Unit
) {
    var recipient by remember(initialEntry?.id) {
        mutableStateOf(initialEntry?.recipientName.orEmpty())
    }
    var account by remember(initialEntry?.id) {
        mutableStateOf(initialEntry?.accountNumber.orEmpty())
    }
    var bank by remember(initialEntry?.id) {
        mutableStateOf(initialEntry?.bankName.orEmpty())
    }
    var note by remember(initialEntry?.id) {
        mutableStateOf(initialEntry?.note ?: DEFAULT_QR_NOTE)
    }
    var error by remember(initialEntry?.id) { mutableStateOf<String?>(null) }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogTitleWithClose(
                if (initialEntry == null) "Thêm mã QR" else "Sửa mã QR",
                onDismiss
            )
        },
        text = {
            Column(
                modifier = Modifier.heightIn(max = 500.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth().height(180.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    if (imagePath != null) {
                        AsyncImage(
                            model = File(imagePath),
                            contentDescription = "Ảnh mã QR",
                            modifier = Modifier.fillMaxSize().padding(8.dp),
                            contentScale = ContentScale.Fit
                        )
                    } else {
                        Icon(
                            Icons.Default.QrCode2,
                            contentDescription = "Chọn ảnh mã QR",
                            modifier = Modifier.size(80.dp)
                        )
                    }
                }
                OutlinedButton(onClick = onPickImage, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.PhotoLibrary, contentDescription = null)
                    Text(if (imagePath == null) "  Chọn ảnh mã QR" else "  Thay ảnh mã QR")
                }
                OutlinedButton(onClick = onCaptureImage, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null)
                    Text("  Chụp ảnh mã QR")
                }
                OutlinedTextField(
                    value = recipient,
                    onValueChange = { recipient = it },
                    label = { Text("Tên người nhận") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = account,
                    onValueChange = { account = it },
                    label = { Text("Số tài khoản") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = bank,
                    onValueChange = { bank = it },
                    label = { Text("Ngân hàng") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Ghi chú hiển thị dưới thông tin QR") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 3
                )
                error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (recipient.isBlank() || account.isBlank() || bank.isBlank()) {
                    error = "Nhập đầy đủ tên người nhận, số tài khoản và ngân hàng."
                } else {
                    onSave(recipient.trim(), account.trim(), bank.trim(), imagePath, note.trim())
                }
            }) { Text("Lưu") }
        }
    )
}

@Composable
private fun StockHistoryScreen(movements: List<StockMovementView>) {
    if (movements.isEmpty()) {
        Box(Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
            EmptyState("Chưa có lịch sử xuất nhập kho.")
        }
        return
    }
    LazyColumn(
        Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp),
        contentPadding = PaddingValues(bottom = bottomClearance()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("Lịch sử xuất nhập kho", style = MaterialTheme.typography.titleLarge)
        }
        items(movements, key = { it.id }) { movement ->
            val isIncoming = movement.quantityDelta >= 0.0
            val lifecycleType = movement.type.removePrefix(MovementSync.MOVEMENT_PREFIX)
            val isFileAction = lifecycleType in MovementSync.PRODUCT_ACTION_TYPES
            val isLifecycle = lifecycleType in setOf(
                "HIDE_PRODUCT",
                "PARTIAL_HIDE",
                "PARTIAL_RESTORE",
                "PARTIAL_DELETE",
                "RESTORE_PRODUCT",
                "ARCHIVE_STOCK",
                "RESTORE_ARCHIVE",
                "UNHIDE_STOCK",
                "DELETE_PRODUCT",
                "DELETE_STOCK",
                "FILE_HIDE_PRODUCT",
                "FILE_RESTORE_PRODUCT",
                "FILE_DELETE_PRODUCT"
            )
            val movementIcon = when {
                movement.productDeleted && lifecycleType in setOf(
                    "HIDE_PRODUCT",
                    "PARTIAL_HIDE",
                    "PARTIAL_DELETE",
                    "ARCHIVE_STOCK",
                    "RESTORE_ARCHIVE",
                    "DELETE_PRODUCT",
                    "DELETE_STOCK",
                    "FILE_DELETE_PRODUCT"
                ) -> Icons.Default.Close
                lifecycleType == "HIDE_PRODUCT" ||
                    lifecycleType == "PARTIAL_HIDE" ||
                    lifecycleType == "ARCHIVE_STOCK" ||
                    lifecycleType == "FILE_HIDE_PRODUCT" ->
                    Icons.Default.VisibilityOff
                lifecycleType == "RESTORE_PRODUCT" ||
                    lifecycleType == "RESTORE_ARCHIVE" ||
                    lifecycleType == "UNHIDE_STOCK" ||
                    lifecycleType == "PARTIAL_RESTORE" ||
                    lifecycleType == "FILE_RESTORE_PRODUCT" -> Icons.Default.Restore
                lifecycleType == "DELETE_PRODUCT" || lifecycleType == "DELETE_STOCK" ||
                    lifecycleType == "PARTIAL_DELETE" ||
                    lifecycleType == "FILE_DELETE_PRODUCT" ->
                    Icons.Default.Close
                isIncoming -> Icons.Default.ArrowDownward
                else -> Icons.Default.ArrowUpward
            }
            GlassCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        movementIcon,
                        contentDescription = null,
                        tint = when {
                            lifecycleType == "DELETE_PRODUCT" ||
                                lifecycleType == "DELETE_STOCK" ||
                                lifecycleType == "PARTIAL_DELETE" ||
                                movement.productDeleted && lifecycleType in setOf(
                                    "HIDE_PRODUCT",
                                    "PARTIAL_HIDE",
                                    "ARCHIVE_STOCK",
                                    "RESTORE_ARCHIVE",
                                    "FILE_DELETE_PRODUCT"
                                ) ->
                                MaterialTheme.colorScheme.error
                            lifecycleType == "HIDE_PRODUCT" ||
                                lifecycleType == "PARTIAL_HIDE" ||
                                lifecycleType == "ARCHIVE_STOCK" ||
                                lifecycleType == "FILE_HIDE_PRODUCT" ->
                                MaterialTheme.colorScheme.tertiary
                            lifecycleType == "RESTORE_PRODUCT" ||
                                lifecycleType == "RESTORE_ARCHIVE" ||
                                lifecycleType == "UNHIDE_STOCK" ||
                                lifecycleType == "PARTIAL_RESTORE" ||
                                lifecycleType == "FILE_RESTORE_PRODUCT" ->
                                MaterialTheme.colorScheme.primary
                            isIncoming -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.error
                        }
                    )
                    Column(Modifier.weight(1f).padding(start = 10.dp)) {
                        Text(
                            movement.productName +
                                if (movement.productDeleted && !isLifecycle) " · đã xóa" else "",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            dateTime(movement.happenedAt),
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            stockMovementTitle(movement.type),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    if (
                        !isFileAction && (lifecycleType in setOf(
                                "DELETE_PRODUCT", "DELETE_STOCK", "PARTIAL_HIDE", "PARTIAL_RESTORE",
                                "PARTIAL_DELETE"
                        ) ||
                        (movement.productDeleted && lifecycleType in setOf(
                            "HIDE_PRODUCT",
                            "PARTIAL_HIDE",
                            "ARCHIVE_STOCK",
                            "RESTORE_ARCHIVE"
                        )) ||
                        !isLifecycle)
                    ) {
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                "${if (isIncoming) "+" else ""}${quantity(movement.quantityDelta)}",
                                color = if (isIncoming) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                when (movement.unitType) {
                                    UnitType.WEIGHT.name -> "kg"
                                    UnitType.PIECE.name -> "cái"
                                    else -> movement.branchName
                                },
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun stockMovementTitle(type: String): String =
    if (type.startsWith(MovementSync.MOVEMENT_PREFIX)) {
        stockMovementTitle(type.removePrefix(MovementSync.MOVEMENT_PREFIX)) + " (đồng bộ)"
    } else when (type) {
        "OPENING" -> "Tồn đầu kỳ"
        "RECEIVE" -> "Nhập hàng"
        "RESTORE" -> "Khôi phục tồn"
        "SALE" -> "Bán hàng"
        "CANCEL_SALE" -> "Hủy đơn, hoàn kho"
        "HIDE_PRODUCT" -> "Ẩn toàn bộ tồn kho"
        "PARTIAL_HIDE" -> "Ẩn một phần tồn kho"
        "PARTIAL_RESTORE" -> "Khôi phục tồn kho đã ẩn"
        "PARTIAL_DELETE" -> "Xóa tồn kho đã ẩn"
        "ARCHIVE_STOCK" -> "Ẩn tồn kho"
        "RESTORE_PRODUCT" -> "Khôi phục sản phẩm"
        "RESTORE_ARCHIVE" -> "Khôi phục tồn kho đã ẩn"
        "UNHIDE_STOCK" -> "Khôi phục tồn kho đã ẩn"
        "DELETE_PRODUCT" -> "Đã xóa sản phẩm"
        "DELETE_STOCK" -> "Xóa tồn kho"
        else -> type
    }

@Composable
private fun Metric(title: String, value: String, modifier: Modifier = Modifier) {
    GlassCard(modifier) {
        Text(title)
        Text(value, style = MaterialTheme.typography.titleLarge)
    }
}

@Composable
private fun SearchScreen(
    products: List<Product>,
    vm: KhoViewModel,
    unitFilter: StockUnitFilter,
    sortField: SortField,
    sortAscending: Boolean,
    onImageClick: (Product) -> Unit,
    onProductDetails: (Product) -> Unit,
    onProductEdit: (Product) -> Unit
) {
    val filtered = products
        .filter { vm.query.isBlank() || it.name.contains(vm.query.trim(), ignoreCase = true) }
        .filter { it.matchesUnitFilter(unitFilter) }
    val sorted = filtered.sortedWith(productComparator(sortField, sortAscending, unitFilter))
    Column(Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp)) {
        OutlinedTextField(
            value = vm.query,
            onValueChange = { vm.query = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text("Tìm tên sản phẩm") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (vm.query.isNotEmpty()) {
                    IconButton(onClick = { vm.query = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Xóa tìm kiếm")
                    }
                }
            }
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("${sorted.size} kết quả")
            Text(
                "${unitFilter.title} · ${sortField.title} ${if (sortAscending) "↑" else "↓"}",
                color = MaterialTheme.colorScheme.primary
            )
        }
        if (sorted.isEmpty()) {
            Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                EmptyState(if (vm.query.isBlank()) "Kho chưa có sản phẩm." else "Không tìm thấy sản phẩm.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = bottomClearance()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(sorted, key = { it.id }) { product ->
                    val stockText = product.branches
                        .filterFor(unitFilter)
                        .joinToString(" · ") { branch ->
                            quantity(branch.stock, branch.unitType)
                        }
                    val sellPriceText = product.branches
                        .filterFor(unitFilter)
                        .joinToString(" · ") { branch ->
                            "Bán ${money(branch.sellPrice)} / ${branch.name}"
                        }
                    val stockColor = productStockColor(product, unitFilter)
                        .takeUnless { it == Color.Unspecified }
                        ?: MaterialTheme.colorScheme.onSurfaceVariant
                    val priceColor = MaterialTheme.colorScheme.primary
                    GlassCard(Modifier.fillMaxWidth()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable(enabled = product.imagePath != null) {
                                        onImageClick(product)
                                    }
                            ) {
                                ProductImage(product.imagePath, Modifier.fillMaxSize())
                            }
                            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                Text(
                                    product.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    maxLines = 1
                                )
                                Text(
                                    buildAnnotatedString {
                                        withStyle(SpanStyle(color = stockColor)) {
                                            append(stockText)
                                        }
                                        append(" · ")
                                        withStyle(SpanStyle(color = priceColor)) {
                                            append(sellPriceText)
                                        }
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 1,
                                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                                )
                            }
                            IconButton(onClick = { onProductEdit(product) }) {
                                Icon(Icons.Default.Edit, contentDescription = "Sửa sản phẩm")
                            }
                            IconButton(onClick = { onProductDetails(product) }) {
                                Icon(Icons.Default.MoreVert, contentDescription = "Chi tiết sản phẩm")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProductFilterDialog(
    unitFilter: StockUnitFilter,
    sortField: SortField,
    sortAscending: Boolean,
    onUnitFilterChange: (StockUnitFilter) -> Unit,
    onSortFieldChange: (SortField) -> Unit,
    onSortAscendingChange: (Boolean) -> Unit,
    onDismiss: () -> Unit
) {
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Lọc và sắp xếp sản phẩm", onDismiss) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Loại hàng")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(StockUnitFilter.PIECE, StockUnitFilter.WEIGHT, StockUnitFilter.ALL)
                        .forEach { unit ->
                            FilterChip(
                                selected = unitFilter == unit,
                                onClick = { onUnitFilterChange(unit) },
                                label = { Text(unit.title) }
                            )
                        }
                }
                Text("Sắp xếp theo")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SortField.entries.forEach { field ->
                        FilterChip(
                            selected = sortField == field,
                            onClick = { onSortFieldChange(field) },
                            label = { Text(field.title) }
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = sortAscending,
                        onClick = { onSortAscendingChange(true) },
                        label = { Text("Tăng dần ↑") }
                    )
                    FilterChip(
                        selected = !sortAscending,
                        onClick = { onSortAscendingChange(false) },
                        label = { Text("Giảm dần ↓") }
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Xong") }
        }
    )
}

@Composable
private fun ProductQuickDetailsDialog(
    product: Product,
    onDismiss: () -> Unit,
    onEdit: () -> Unit,
    onViewInInventory: () -> Unit,
    onHide: () -> Unit
) {
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose(product.name, onDismiss) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                product.branches.forEach { branch ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(branch.name, style = MaterialTheme.typography.titleSmall)
                            Text(
                                "Tồn ${quantity(branch.stock, branch.unitType)} ${branch.name}",
                                color = stockStatusColor(branch)
                                    .takeUnless { it == Color.Unspecified }
                                    ?: MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                "Giá bán ${money(branch.sellPrice)} / ${branch.name}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                TextButton(onClick = onViewInInventory) {
                    Icon(Icons.Default.Visibility, contentDescription = null)
                    Text(" Kho")
                }
                TextButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = null)
                    Text(" Sửa")
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onHide) {
                    Icon(Icons.Default.VisibilityOff, contentDescription = "Ẩn sản phẩm")
                }
            }
        },
        dismissButton = null
    )
}

@Composable
private fun SharedImageDialog(
    products: List<Product>,
    query: String,
    working: Boolean,
    onQueryChange: (String) -> Unit,
    onCreateNew: () -> Unit,
    onSelectProduct: (Product) -> Unit,
    onDismiss: () -> Unit
) {
    val matches = products.filter {
        it.name.contains(query.trim(), ignoreCase = true)
    }
    GlassAlertDialog(
        onDismissRequest = { if (!working) onDismiss() },
        title = { DialogTitleWithClose("Sử dụng ảnh được chia sẻ") { if (!working) onDismiss() } },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Chọn tạo sản phẩm mới hoặc cập nhật ảnh cho sản phẩm có sẵn.")
                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = { Text("Tìm sản phẩm") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
                )
                if (working) {
                    CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
                } else if (matches.isEmpty()) {
                    Text(if (products.isEmpty()) "Kho chưa có sản phẩm." else "Không tìm thấy sản phẩm.")
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().heightIn(max = 220.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(matches, key = { it.id }) { product ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { onSelectProduct(product) }
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                ProductImage(
                                    product.imagePath,
                                    Modifier.size(44.dp).clip(RoundedCornerShape(8.dp))
                                )
                                Text(
                                    product.name,
                                    modifier = Modifier.weight(1f).padding(start = 10.dp)
                                )
                                Icon(Icons.Default.Add, contentDescription = "Dùng ảnh cho sản phẩm này")
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onCreateNew, enabled = !working) {
                Text("Tạo sản phẩm mới")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss, enabled = !working) { Text("Hủy") }
        }
    )
}

private fun Product.matchesUnitFilter(filter: StockUnitFilter): Boolean =
    filter == StockUnitFilter.ALL || branches.any {
        when (filter) {
            StockUnitFilter.PIECE -> it.unitType == UnitType.PIECE
            StockUnitFilter.WEIGHT -> it.unitType == UnitType.WEIGHT
            StockUnitFilter.ALL -> true
        }
    }

private fun List<UnitBranch>.filterFor(filter: StockUnitFilter): List<UnitBranch> =
    when (filter) {
        StockUnitFilter.PIECE -> this.filter { it.unitType == UnitType.PIECE }
        StockUnitFilter.WEIGHT -> this.filter { it.unitType == UnitType.WEIGHT }
        StockUnitFilter.ALL -> this
    }

private fun productComparator(
    field: SortField,
    ascending: Boolean,
    unitFilter: StockUnitFilter
): Comparator<Product> {
    val comparator = when (field) {
        SortField.NAME -> compareBy<Product> { it.name.lowercase(Locale.ROOT) }
        SortField.STOCK -> compareBy<Product> {
            it.branches.filterFor(unitFilter).sumOf { branch -> branch.stock }
        }
        SortField.PRICE -> compareBy<Product> {
            it.branches.filterFor(unitFilter).minOfOrNull { branch -> branch.sellPrice }
                ?: Long.MAX_VALUE
        }
    }
    return if (ascending) comparator else comparator.reversed()
}

private fun stockStatusColor(branch: UnitBranch): Color = when {
    branch.stock <= 0.0 -> Color(0xFFE53935)
    branch.unitType == UnitType.PIECE && branch.stock <= 2.0 -> Color(0xFFFFB300)
    branch.unitType == UnitType.WEIGHT && branch.stock < 20.0 && branch.stock >= 0.1 ->
        Color(0xFFFFB300)
    else -> Color.Unspecified
}

private fun productStockColor(product: Product, filter: StockUnitFilter): Color {
    val branches = product.branches.filterFor(filter)
    return when {
        branches.any { it.stock <= 0.0 } -> Color(0xFFE53935)
        branches.any { stockStatusColor(it) == Color(0xFFFFB300) } -> Color(0xFFFFB300)
        else -> Color.Unspecified
    }
}

private fun archiveDaysRemaining(archivedAt: Long, retentionDays: Int): Int {
    val retention = retentionDays.coerceIn(1, 3650)
    val today = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    val archiveDate = Calendar.getInstance().apply {
        timeInMillis = archivedAt
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    var days = 0
    while (archiveDate.before(today) && days < retention) {
        archiveDate.add(Calendar.DAY_OF_YEAR, 1)
        days++
    }
    return (retention - days).coerceAtLeast(0)
}

@Composable
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
private fun Inventory(
    products: List<Product>,
    archivedProducts: List<Product>,
    vm: KhoViewModel,
    archivedRetentionDays: Int,
    recentOnly: Boolean,
    productFilter: ProductFilter,
    unitFilter: StockUnitFilter,
    sortField: SortField,
    sortAscending: Boolean,
    gridState: LazyGridState,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    scrollToProductId: String? = null,
    onProductScrolled: () -> Unit = {},
    highlightProductId: String? = null,
    archivedSelectionMode: Boolean = false,
    selectedArchivedProductIds: Set<String> = emptySet(),
    onArchiveSelectionModeChange: (Boolean) -> Unit = {},
    onArchivedSelectionChange: (Set<String>) -> Unit = {},
    onDeleteArchivedProduct: (String) -> Unit = {}
) {
    val isLandscape =
        LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    var receivingBranch by remember { mutableStateOf<UnitBranch?>(null) }
    var editingPriceBranch by remember { mutableStateOf<UnitBranch?>(null) }
    var addingUnitProduct by remember { mutableStateOf<Product?>(null) }
    var editingProduct by remember { mutableStateOf<Product?>(null) }
    var hidingProduct by remember { mutableStateOf<Product?>(null) }
    var deletingProduct by remember { mutableStateOf<Product?>(null) }
    var zoomProduct by remember { mutableStateOf<Product?>(null) }
    var editingUnitLabel by remember { mutableStateOf<Product?>(null) }
    var partiallyHidingProduct by remember { mutableStateOf<Product?>(null) }
    var expandedProductIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    val lowStockCount = products.sumOf { product -> product.branches.count(::isLowStock) }
    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        modifier = Modifier.fillMaxSize()
    ) {
    Column(
        Modifier.fillMaxSize().padding(
            start = 12.dp,
            end = 12.dp,
            top = if (isLandscape) 4.dp else 6.dp,
            bottom = 6.dp
        )
    ) {
        val source = when (productFilter) {
            ProductFilter.ARCHIVED -> archivedProducts
            ProductFilter.LOW_STOCK -> products
            ProductFilter.ALL -> when {
                recentOnly -> products.sortedByDescending { it.createdAt }.take(20)
                else -> products
            }
        }
        val filtered = source
            .filter { it.matchesUnitFilter(if (recentOnly) StockUnitFilter.ALL else unitFilter) }
            .filter {
                productFilter != ProductFilter.LOW_STOCK ||
                    it.branches.filterFor(unitFilter).any(::isLowStock)
            }
            .let { values ->
                if (recentOnly) values.sortedByDescending { it.createdAt }
                else values.sortedWith(productComparator(sortField, sortAscending, unitFilter))
            }
        LaunchedEffect(scrollToProductId, filtered) {
            val targetId = scrollToProductId ?: return@LaunchedEffect
            val targetIndex = filtered.indexOfFirst { it.id == targetId }
            if (targetIndex >= 0) {
                expandedProductIds = expandedProductIds + targetId
                gridState.animateScrollToItem(targetIndex)
                onProductScrolled()
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                when {
                    recentOnly -> "Sản phẩm gần đây"
                    productFilter == ProductFilter.ARCHIVED -> "Tồn kho đã ẩn"
                    else -> "Sản phẩm"
                },
                style = MaterialTheme.typography.titleLarge
            )
            Text("${filtered.size} mặt hàng")
        }
        if (productFilter == ProductFilter.ARCHIVED && filtered.isNotEmpty()) {
            TextButton(
                onClick = {
                    onArchiveSelectionModeChange(true)
                    onArchivedSelectionChange(
                        if (filtered.all { it.id in selectedArchivedProductIds }) {
                            emptySet()
                        } else {
                            selectedArchivedProductIds + filtered.map { it.id }
                        }
                    )
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(
                    if (filtered.all { it.id in selectedArchivedProductIds }) {
                        "Bỏ chọn tất cả"
                    } else {
                        "Chọn tất cả"
                    }
                )
            }
        }
        if (filtered.isEmpty()) {
            Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                EmptyState(
                    when {
                        source.isEmpty() && productFilter == ProductFilter.ARCHIVED ->
                            "Chưa có sản phẩm nào được ẩn."
                        products.isEmpty() -> "Chưa có sản phẩm. Nhấn + để thêm."
                        productFilter == ProductFilter.LOW_STOCK && lowStockCount == 0 ->
                            "Không có sản phẩm sắp hết."
                        else -> "Không tìm thấy sản phẩm."
                    }
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(if (isLandscape) 3 else 2),
                state = gridState,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    bottom = if (isLandscape) 16.dp else 10.dp + BOTTOM_BAR_CLEARANCE
                ),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filtered, key = { it.id }) { product ->
                    ProductGridCard(
                        product = product,
                        expanded = product.id in expandedProductIds,
                        archived = productFilter == ProductFilter.ARCHIVED,
                        archivedRetentionDays = archivedRetentionDays,
                        selectionMode = archivedSelectionMode,
                        selected = product.id in selectedArchivedProductIds,
                        highlighted = product.id == highlightProductId,
                        onToggleSelection = {
                            onArchiveSelectionModeChange(true)
                            onArchivedSelectionChange(
                                if (product.id in selectedArchivedProductIds) {
                                    selectedArchivedProductIds - product.id
                                } else {
                                    selectedArchivedProductIds + product.id
                                }
                            )
                        },
                        onLongPress = {
                            if (productFilter == ProductFilter.ARCHIVED) {
                                onArchiveSelectionModeChange(true)
                                onArchivedSelectionChange(selectedArchivedProductIds + product.id)
                            }
                        },
                        onExpand = {
                            expandedProductIds = if (product.id in expandedProductIds) {
                                expandedProductIds - product.id
                            } else {
                                expandedProductIds + product.id
                            }
                        },
                        onImageClick = { zoomProduct = product },
                        onEdit = { editingProduct = product },
                        onHide = { hidingProduct = product },
                        onRestore = { vm.reactivateProduct(product.id) },
                        onDelete = {
                            if (productFilter == ProductFilter.ARCHIVED) {
                                onDeleteArchivedProduct(product.id)
                            } else {
                                deletingProduct = product
                            }
                        },
                        onReceive = { receivingBranch = it },
                        onEditPrice = { editingPriceBranch = it },
                        onAddUnit = { addingUnitProduct = product },
                        onEditUnitLabel = { editingUnitLabel = product }
                    )
                }
            }
        }
    }
    }

    receivingBranch?.let { branch ->
        StockInDialog(
            branch = branch,
            onDismiss = { receivingBranch = null },
            onSave = { count, cost ->
                vm.receiveStock(branch.id, count, cost)
                receivingBranch = null
            }
        )
    }
    editingPriceBranch?.let { branch ->
        PriceDialog(
            branch = branch,
            onDismiss = { editingPriceBranch = null },
            onSave = { price ->
                vm.updateSellPrice(branch.id, price)
                editingPriceBranch = null
            }
        )
    }
    addingUnitProduct?.let { product ->
        AddUnitDialog(
            product = product,
            onDismiss = { addingUnitProduct = null },
            onSave = { unitType, customName ->
                vm.addUnitBranch(product.id, unitType, customName)
                addingUnitProduct = null
            }
        )
    }
    editingProduct?.let { product ->
        ProductDialog(
            vm = vm,
            product = product,
            onDismiss = { editingProduct = null }
        )
    }
    hidingProduct?.let { product ->
        GlassAlertDialog(
            onDismissRequest = { hidingProduct = null },
            title = { DialogTitleWithClose("Ẩn tồn kho?") { hidingProduct = null } },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        "“${product.name}” sẽ không còn trong danh sách bán hàng. " +
                            "Lịch sử đơn hàng và tồn kho được giữ lại."
                    )
                    OutlinedButton(
                        onClick = {
                            hidingProduct = null
                            partiallyHidingProduct = product
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Ẩn một phần tồn kho")
                    }
                    Button(
                        onClick = {
                            vm.deactivateProduct(product.id)
                            hidingProduct = null
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Ẩn toàn bộ tồn kho")
                    }
                }
            },
            confirmButton = {}
        )
    }
    partiallyHidingProduct?.let { product ->
        PartialHideDialog(
            product = product,
            onDismiss = { partiallyHidingProduct = null },
            onSave = { branchId, quantity ->
                vm.hidePartialStock(product.id, branchId, quantity)
                partiallyHidingProduct = null
            }
        )
    }
    deletingProduct?.let { product ->
        GlassAlertDialog(
            onDismissRequest = { deletingProduct = null },
            title = { DialogTitleWithClose("Xóa hẳn sản phẩm?") { deletingProduct = null } },
            text = {
                Text(
                    "Ảnh và sản phẩm “${product.name}” sẽ bị gỡ khỏi danh sách khôi phục. " +
                        "Đơn hàng cũ vẫn còn dòng chữ tên sản phẩm; các bản ghi kho cần thiết để giữ lịch sử sẽ được lưu."
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    vm.permanentlyDeleteProduct(product.id)
                    deletingProduct = null
                }) { Text("Xóa hẳn") }
            },
            dismissButton = {
                TextButton(onClick = { deletingProduct = null }) { Text("Hủy") }
            }
        )
    }
    zoomProduct?.let { product ->
        ProductImageViewer(
            product = product,
            onDismiss = { zoomProduct = null }
        )
    }
    editingUnitLabel?.let { product ->
        UnitSummaryLabelDialog(
            product = product,
            onDismiss = { editingUnitLabel = null },
            onSave = {
                vm.updateUnitSummaryLabel(product.id, it)
                editingUnitLabel = null
            }
        )
    }
}

@Composable
private fun UnitSummaryLabelDialog(
    product: Product,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var label by remember(product.id) { mutableStateOf(product.unitSummaryLabel) }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Đổi nhãn loại", onDismiss) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Xóa hết nội dung để ẩn cả nhãn và số loại; dữ liệu các loại vẫn được giữ.")
                OutlinedTextField(
                    value = label,
                    onValueChange = { label = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Nhãn hiển thị") }
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onSave(label.trim()) }) { Text("Lưu") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}

@Composable
private fun PartialHideDialog(
    product: Product,
    onDismiss: () -> Unit,
    onSave: (branchId: String, quantity: String) -> Unit
) {
    var selectedBranchId by remember(product.id) {
        mutableStateOf(product.branches.firstOrNull()?.id.orEmpty())
    }
    var quantityValue by remember(product.id) { mutableStateOf("") }
    val selectedBranch = product.branches.firstOrNull { it.id == selectedBranchId }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Ẩn một phần tồn kho") { onDismiss() } },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    "Số lượng sẽ giảm khỏi tồn kho sẵn có; sản phẩm vẫn hiển thị trong danh sách."
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    product.branches.forEach { branch ->
                        FilterChip(
                            selected = branch.id == selectedBranchId,
                            onClick = {
                                selectedBranchId = branch.id
                                quantityValue = ""
                            },
                            label = { Text(branch.name) }
                        )
                    }
                }
                selectedBranch?.let { branch ->
                    Text("Tồn hiện có: ${quantity(branch.stock, branch.unitType)}")
                    OutlinedTextField(
                        value = quantityValue,
                        onValueChange = { quantityValue = it },
                        label = { Text("Số lượng cần ẩn (${branch.name})") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = if (branch.unitType == UnitType.PIECE) {
                                KeyboardType.Number
                            } else KeyboardType.Decimal
                        ),
                        singleLine = true
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = selectedBranch != null && quantityValue.isNotBlank(),
                onClick = {
                    selectedBranch?.let { onSave(it.id, quantityValue) }
                }
            ) { Text("Ẩn số lượng") }
        }
    )
}

@Composable
private fun highlightCardBorderColor(light: Boolean): Color {
    // Pulses between alternating tones until the user taps anywhere. In light
    // mode the white phase is replaced by a soft dark tone so it stays visible
    // on the near-white card.
    val transition = rememberInfiniteTransition(label = "product-highlight")
    val color by transition.animateColor(
        initialValue = if (light) {
            Color(0xFF101820).copy(alpha = 0.16f)
        } else {
            Color.White
        },
        targetValue = if (light) {
            Color(0xFF101820).copy(alpha = 0.6f)
        } else {
            Color.Black
        },
        animationSpec = infiniteRepeatable(tween(420), RepeatMode.Reverse),
        label = "product-highlight-color"
    )
    return color
}

@Composable
private fun ProductGridCard(
    product: Product,
    expanded: Boolean,
    archived: Boolean,
    archivedRetentionDays: Int,
    selectionMode: Boolean,
    selected: Boolean,
    highlighted: Boolean = false,
    onToggleSelection: () -> Unit,
    onLongPress: () -> Unit,
    onExpand: () -> Unit,
    onImageClick: () -> Unit,
    onEdit: () -> Unit,
    onHide: () -> Unit,
    onRestore: () -> Unit,
    onDelete: () -> Unit,
    onReceive: (UnitBranch) -> Unit,
    onEditPrice: (UnitBranch) -> Unit,
    onAddUnit: () -> Unit,
    onEditUnitLabel: () -> Unit
) {
    val primaryBranch = product.branches.firstOrNull()
    val surface = MaterialTheme.colorScheme.surface
    // A hairline translucent border keeps the cards separated from the page
    // gradient without looking outlined in either theme. Light cards use a soft
    // dark rim because a white line disappears on the near-white surface.
    val lightCards = surface.luminance() > 0.5f
    val cardBorder = if (lightCards) {
        Color(0xFF101820).copy(alpha = 0.16f)
    } else {
        Color.White.copy(alpha = 0.26f)
    }
    val cardBorderColor = if (highlighted) highlightCardBorderColor(lightCards) else cardBorder
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                if (highlighted) 3.dp else 1.dp,
                cardBorderColor,
                RoundedCornerShape(18.dp)
            ),
        shape = RoundedCornerShape(18.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = surface.copy(alpha = 0.72f)
        )
    ) {
        Column(Modifier.padding(8.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .pointerInput(product.id, archived, selectionMode) {
                    // A tap must not fire after the list has been scrolled, so
                    // cancel as soon as the finger travels past touch slop.
                    val touchSlop = viewConfiguration.touchSlop
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        val downAt = SystemClock.uptimeMillis()
                        var longPressed = false
                        var dragged = false
                        var finished = false
                        while (!finished) {
                            val event = awaitPointerEvent()
                            val change = event.changes.firstOrNull { it.id == down.id }
                            if (change == null) {
                                finished = true
                            } else if (!change.pressed) {
                                if (!longPressed && !dragged) {
                                    if (selectionMode) onToggleSelection()
                                    else if (product.imagePath != null) onImageClick()
                                }
                                finished = true
                            } else {
                                if (!dragged &&
                                    (change.position - down.position).getDistance() > touchSlop
                                ) {
                                    dragged = true
                                }
                                if (
                                    archived &&
                                    !longPressed &&
                                    !dragged &&
                                    SystemClock.uptimeMillis() - downAt >= 2_000L
                                ) {
                                    longPressed = true
                                    onLongPress()
                                    change.consume()
                                } else if (longPressed) {
                                    change.consume()
                                }
                            }
                        }
                    }
                }
        ) {
            ProductImage(product.imagePath, Modifier.fillMaxSize())
            primaryBranch?.let { branch ->
                Text(
                    quantity(
                        if (archived) branch.archivedStock else branch.stock,
                        branch.unitType
                    ),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            stockStatusColor(branch).takeUnless { it == Color.Unspecified }
                                ?: MaterialTheme.colorScheme.primary
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.labelLarge
                )
            }
            if (archived && selectionMode) {
                Surface(
                    modifier = Modifier.align(Alignment.TopStart).padding(6.dp),
                    shape = CircleShape,
                    color = if (selected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
                ) {
                    Icon(
                        if (selected) Icons.Default.Check else Icons.Default.CheckBoxOutlineBlank,
                        contentDescription = if (selected) "Đã chọn" else "Chưa chọn",
                        modifier = Modifier.padding(4.dp).size(20.dp),
                        tint = if (selected) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            product.name,
            style = MaterialTheme.typography.titleSmall,
            maxLines = 1,
            modifier = Modifier.clickable(enabled = archived && selectionMode) {
                onToggleSelection()
            }
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 34.dp)
                    .pointerInput(product.id) {
                        awaitEachGesture {
                            val down = awaitFirstDown(requireUnconsumed = false)
                            val held = withTimeoutOrNull(2_000L) {
                                while (true) {
                                    val event = awaitPointerEvent()
                                    if (
                                        event.changes.firstOrNull { it.id == down.id }?.pressed != true
                                    ) {
                                        return@withTimeoutOrNull
                                    }
                                }
                            }
                            if (held == null) onEditUnitLabel()
                        }
                    },
                contentAlignment = Alignment.CenterStart
            ) {
                if (product.unitSummaryLabel.isNotBlank()) {
                    Text(
                        "${product.branches.size} ${product.unitSummaryLabel}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            IconButton(onClick = onExpand, modifier = Modifier.size(34.dp)) {
                Icon(
                    if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Thu gọn chi tiết" else "Xem chi tiết"
                )
            }
            if (archived) {
                if (selectionMode) {
                    IconButton(onClick = onToggleSelection, modifier = Modifier.size(34.dp)) {
                        Icon(
                            Icons.Default.Check,
                            contentDescription = if (selected) "Bỏ chọn" else "Chọn"
                        )
                    }
                } else {
                    IconButton(onClick = onRestore, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Default.Restore, contentDescription = "Khôi phục")
                    }
                    IconButton(onClick = onDelete, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Default.DeleteForever, contentDescription = "Xóa hẳn")
                    }
                }
            } else {
                IconButton(onClick = onEdit, modifier = Modifier.size(34.dp)) {
                    Icon(Icons.Default.Edit, contentDescription = "Sửa sản phẩm")
                }
                IconButton(onClick = onHide, modifier = Modifier.size(34.dp)) {
                    Icon(Icons.Default.DeleteOutline, contentDescription = "Ẩn sản phẩm")
                }
            }
        }
            if (expanded) {
                if (archived) {
                    val daysRemaining = product.archivedAt?.let {
                        archiveDaysRemaining(it, archivedRetentionDays)
                    } ?: archivedRetentionDays
                    Text(
                        if (daysRemaining == 0) {
                            if (product.active) {
                                "Phần tồn đang ẩn sẽ tự xóa hôm nay; số lượng còn trong kho vẫn giữ nguyên."
                            } else {
                                "Sản phẩm sẽ được tự động xóa trong hôm nay."
                            }
                        } else {
                            if (product.active) {
                                "Còn $daysRemaining ngày sẽ tự xóa phần tồn đang ẩn; hàng trong kho được giữ."
                            } else {
                                "Còn $daysRemaining ngày sẽ tự xóa sản phẩm và ảnh."
                            }
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                    product.branches.forEach { branch ->
                        if (branch.archivedStock > 0.0) {
                            Text(
                                "${branch.name} đã ẩn: ${quantity(branch.archivedStock, branch.unitType)}" +
                                    if (branch.stock > 0.0) {
                                        " · còn trong kho: ${quantity(branch.stock, branch.unitType)}"
                                    } else "",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                } else {
                    product.branches.forEach { branch ->
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(branch.name, style = MaterialTheme.typography.labelLarge)
                                Text(
                                    quantity(branch.stock, branch.unitType),
                                    color = if (isLowStock(branch)) MaterialTheme.colorScheme.error
                                    else MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                "Nhập ${money(branch.buyPrice)} · Bán ${money(branch.sellPrice)}",
                                style = MaterialTheme.typography.labelSmall
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                TextButton(onClick = { onReceive(branch) }) {
                                    Text("Nhập")
                                }
                                TextButton(onClick = { onEditPrice(branch) }) {
                                    Text("Sửa giá")
                                }
                            }
                        }
                    }
                    TextButton(onClick = onAddUnit, modifier = Modifier.align(Alignment.End)) {
                        Text("Thêm đơn vị")
                    }
                }
            }
        }
    }
}

@Composable
private fun ProductImageItem(
    path: String,
    index: Int,
    count: Int,
    isMain: Boolean,
    onMove: (targetIndex: Int) -> Unit,
    onDelete: () -> Unit
) {
    val latestIndex by rememberUpdatedState(index)
    val latestCount by rememberUpdatedState(count)
    val latestOnMove by rememberUpdatedState(onMove)
    val density = LocalDensity.current
    val dragModifier = Modifier.pointerInput(path) {
        awaitEachGesture {
            val down = awaitFirstDown(requireUnconsumed = false)
            val downAt = SystemClock.uptimeMillis()
            var totalDragX = 0f
            var finished = false
            while (!finished) {
                val event = awaitPointerEvent()
                val change = event.changes.firstOrNull { it.id == down.id }
                if (change == null || !change.pressed) {
                    finished = true
                } else {
                    val elapsed = SystemClock.uptimeMillis() - downAt
                    if (elapsed >= 1_000L) {
                        totalDragX += change.positionChange().x
                        val slotWidth = with(density) { 84.dp.toPx() }
                        if (totalDragX >= slotWidth && latestIndex < latestCount - 1) {
                            latestOnMove(latestIndex + 1)
                            totalDragX = 0f
                        } else if (totalDragX <= -slotWidth && latestIndex > 0) {
                            latestOnMove(latestIndex - 1)
                            totalDragX = 0f
                        }
                        change.consume()
                    }
                }
            }
        }
    }
    Box(Modifier.size(76.dp)) {
        ProductImage(path, Modifier.fillMaxSize().then(dragModifier))
        if (isMain) {
            Text(
                "Ảnh chính",
                modifier = Modifier.align(Alignment.BottomStart)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.88f))
                    .padding(horizontal = 4.dp, vertical = 2.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.labelSmall
            )
        }
        IconButton(
            onClick = onDelete,
            modifier = Modifier.align(Alignment.TopEnd)
                .size(28.dp)
                .background(Color.Black.copy(alpha = 0.6f), CircleShape)
        ) {
            Icon(
                Icons.Default.Close,
                contentDescription = "Xóa ảnh",
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun ProductImageViewer(product: Product, onDismiss: () -> Unit) {
    val imagePaths = remember(product.id, product.imagePath, product.additionalImagePaths) {
        listOfNotNull(product.imagePath) + product.additionalImagePaths
    }
    var imageIndex by remember(product.id) { mutableIntStateOf(0) }
    val currentImagePath = imagePaths.getOrNull(imageIndex)
    val bitmap = remember(currentImagePath) {
        currentImagePath?.let { BitmapFactory.decodeFile(it) }
    }
    var scale by remember(product.id, imageIndex) { mutableFloatStateOf(1f) }
    var pan by remember(product.id, imageIndex) { mutableStateOf(Offset.Zero) }
    var showDetails by remember(product.id) { mutableStateOf(false) }
    LaunchedEffect(imageIndex) {
        scale = 1f
        pan = Offset.Zero
    }
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            Modifier.fillMaxSize().background(Color.Black)
        ) {
            if (bitmap != null) {
                Image(
                    bitmap = bitmap.asImageBitmap(),
                    contentDescription = product.name,
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(product.id, imageIndex) {
                            detectTransformGestures { _, panChange, zoomChange, _ ->
                                scale = (scale * zoomChange).coerceIn(1f, 5f)
                                pan = if (scale == 1f) Offset.Zero else pan + panChange
                            }
                        }
                        .graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                            translationX = pan.x
                            translationY = pan.y
                        },
                    contentScale = ContentScale.Fit
                )
            }
            if (imagePaths.size > 1) {
                IconButton(
                    onClick = {
                        imageIndex = (imageIndex - 1 + imagePaths.size) % imagePaths.size
                    },
                    modifier = Modifier.align(Alignment.CenterStart)
                        .padding(12.dp)
                        .background(Color.Black.copy(alpha = 0.55f), CircleShape)
                ) {
                    Icon(
                        Icons.Default.KeyboardArrowLeft,
                        contentDescription = "Ảnh trước",
                        tint = Color.White
                    )
                }
                IconButton(
                    onClick = { imageIndex = (imageIndex + 1) % imagePaths.size },
                    modifier = Modifier.align(Alignment.CenterEnd)
                        .padding(12.dp)
                        .background(Color.Black.copy(alpha = 0.55f), CircleShape)
                ) {
                    Icon(
                        Icons.Default.KeyboardArrowRight,
                        contentDescription = "Ảnh tiếp theo",
                        tint = Color.White
                    )
                }
                Text(
                    "${imageIndex + 1} / ${imagePaths.size}",
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 72.dp)
                        .background(Color.Black.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth().align(Alignment.TopCenter)
                    .background(Color.Black.copy(alpha = 0.48f))
                    .padding(start = 16.dp, end = 8.dp, top = 14.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    product.name,
                    modifier = Modifier.weight(1f),
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge
                )
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Đóng ảnh", tint = Color.White)
                }
            }
            product.branches.firstOrNull()?.let { branch ->
                Text(
                    quantity(branch.stock, branch.unitType),
                    modifier = Modifier.align(Alignment.TopEnd).padding(top = 76.dp, end = 16.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(MaterialTheme.colorScheme.primary)
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Column(
                modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.55f))
            ) {
                TextButton(
                    onClick = { showDetails = !showDetails },
                    modifier = Modifier.align(Alignment.Start)
                ) {
                    Icon(
                        if (showDetails) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = Color.White
                    )
                    Text(if (showDetails) "Ẩn chi tiết" else "Chi tiết", color = Color.White)
                }
                if (showDetails) {
                    product.branches.forEach { branch ->
                        Text(
                            "${branch.name} · Tồn ${quantity(branch.stock, branch.unitType)} · " +
                                "Nhập ${money(branch.buyPrice)} · Bán ${money(branch.sellPrice)}",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StockInDialog(
    branch: UnitBranch,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var count by remember(branch.id) { mutableStateOf("") }
    var cost by remember(branch.id) { mutableStateOf(if (branch.buyPrice > 0) branch.buyPrice.toString() else "") }
    var quantityUnit by remember(branch.id) { mutableStateOf("kg") }
    var error by remember(branch.id) { mutableStateOf<String?>(null) }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Nhập ${branch.name}", onDismiss) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    count,
                    { count = it },
                    label = {
                        Text(if (branch.unitType == UnitType.WEIGHT) "Số lượng (${quantityUnit})" else "Số lượng")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = if (branch.unitType == UnitType.WEIGHT) {
                            KeyboardType.Decimal
                        } else {
                            KeyboardType.Number
                        }
                    )
                )
                if (branch.unitType == UnitType.WEIGHT) {
                    TextButton(onClick = { quantityUnit = if (quantityUnit == "kg") "g" else "kg" }) {
                        Text("Đổi đơn vị nhập: $quantityUnit")
                    }
                }
                CurrencyTextField(
                    value = cost,
                    onValueChange = { cost = it },
                    label = if (branch.unitType == UnitType.WEIGHT) "Giá nhập / kg" else "Giá nhập mỗi đơn vị"
                )
                error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val parsedCount = count.toDoubleOrNull()
                val parsedCost = parseCurrencyInput(cost)
                when {
                    parsedCount == null || !parsedCount.isFinite() || parsedCount <= 0.0 -> {
                        error = "Số lượng phải lớn hơn 0."
                    }
                    parsedCost == null || parsedCost < 0L -> {
                        error = "Giá nhập không hợp lệ."
                    }
                    else -> {
                        error = null
                        val normalizedCount = if (branch.unitType == UnitType.WEIGHT && quantityUnit == "g") {
                            (parsedCount / 1000.0).toString()
                        } else {
                            count
                        }
                        onSave(normalizedCount, cost)
                    }
                }
            }) { Text("Lưu nhập") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Hủy") } }
    )
}

@Composable
private fun PriceDialog(
    branch: UnitBranch,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var price by remember(branch.id) { mutableStateOf(branch.sellPrice.toString()) }
    var error by remember(branch.id) { mutableStateOf<String?>(null) }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Giá bán · ${branch.name}", onDismiss) },
        text = {
            CurrencyTextField(
                value = price,
                onValueChange = { price = it },
                label = "Giá bán mỗi đơn vị"
            )
            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        },
        confirmButton = {
            TextButton(onClick = {
                val parsedPrice = parseCurrencyInput(price)
                error = if (parsedPrice == null || parsedPrice < 0L) {
                    "Giá bán không hợp lệ."
                } else {
                    null
                }
                if (error == null) onSave(price)
            }) { Text("Lưu giá") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Hủy") } }
    )
}

@Composable
private fun AddUnitDialog(
    product: Product,
    onDismiss: () -> Unit,
    onSave: (UnitType, String) -> Unit
) {
    var unitType by remember(product.id) { mutableStateOf(UnitType.WEIGHT) }
    var customName by remember(product.id) { mutableStateOf("") }
    var error by remember(product.id) { mutableStateOf<String?>(null) }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Thêm đơn vị · ${product.name}", onDismiss) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row {
                    RadioButton(unitType == UnitType.PIECE, { unitType = UnitType.PIECE })
                    Text("Cái", Modifier.padding(top = 12.dp))
                }
                Row {
                    RadioButton(unitType == UnitType.WEIGHT, { unitType = UnitType.WEIGHT })
                    Text("Kg/gam", Modifier.padding(top = 12.dp))
                }
                Row {
                    RadioButton(unitType == UnitType.OTHER, { unitType = UnitType.OTHER })
                    Text("Đơn vị khác", Modifier.padding(top = 12.dp))
                }
                if (unitType == UnitType.OTHER) {
                    OutlinedTextField(
                        value = customName,
                        onValueChange = { customName = it },
                        label = { Text("Tên đơn vị") },
                        singleLine = true
                    )
                }
                error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                error = if (unitType == UnitType.OTHER && customName.isBlank()) {
                    "Nhập tên đơn vị."
                } else {
                    null
                }
                if (error == null) onSave(unitType, customName)
            }) { Text("Thêm đơn vị") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Hủy") } }
    )
}

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun SalesScreen(products: List<Product>, orders: List<SalesOrder>, vm: KhoViewModel) {
    var menuExpanded by remember { mutableStateOf(false) }
    var showOrders by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                if (showOrders) "Đơn hàng" else "Tạo đơn bán",
                style = MaterialTheme.typography.headlineSmall
            )
            Box {
                TextButton(onClick = { menuExpanded = true }) {
                    Text(if (showOrders) "Đơn hàng" else "Tạo đơn")
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "Chuyển màn hình")
                }
                DropdownMenu(menuExpanded, { menuExpanded = false }) {
                    DropdownMenuItem(
                        text = { Text("Tạo đơn bán") },
                        leadingIcon = { Icon(Icons.Default.Add, null) },
                        onClick = {
                            showOrders = false
                            menuExpanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Lịch sử đơn hàng") },
                        leadingIcon = { Icon(Icons.Default.ReceiptLong, null) },
                        onClick = {
                            showOrders = true
                            menuExpanded = false
                        }
                    )
                }
            }
        }
        if (showOrders) {
            OrdersScreen(orders, vm)
        } else {
            SaleForm(products, vm, Modifier.weight(1f))
        }
    }
}

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun SaleForm(products: List<Product>, vm: KhoViewModel, modifier: Modifier = Modifier) {
    val branches = products.flatMap { product ->
        product.branches.map { branch -> product to branch }
    }
    var productSearch by remember { mutableStateOf("") }
    var searchFocused by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val selected = branches.firstOrNull { it.second.id == vm.selectedBranchId }

    LaunchedEffect(branches) {
        if (vm.selectedBranchId.isBlank() || branches.none { it.second.id == vm.selectedBranchId }) {
            vm.selectedBranchId = branches.firstOrNull()?.second?.id.orEmpty()
        }
    }

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(bottom = bottomClearance()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (branches.isEmpty()) {
            item { EmptyState("Hãy thêm sản phẩm trước khi tạo đơn.") }
        } else {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedTextField(
                        value = productSearch,
                        onValueChange = {
                            productSearch = it
                        },
                        modifier = Modifier.fillMaxWidth().onFocusChanged {
                            searchFocused = it.isFocused
                        },
                        label = { Text("Tìm sản phẩm") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        trailingIcon = {
                            if (productSearch.isNotEmpty()) {
                                IconButton(onClick = { productSearch = "" }) {
                                    Icon(Icons.Default.Close, contentDescription = "Xóa tìm kiếm")
                                }
                            } else {
                                Icon(Icons.Default.Warehouse, contentDescription = null)
                            }
                        },
                        singleLine = true
                    )
                    selected?.let { (product, branch) ->
                        Text(
                            "Đang chọn: ${product.name} · ${branch.name} · " +
                                "Tồn ${quantity(branch.stock, branch.unitType)}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    val suggestions = branches
                        .filter { (product, branch) ->
                            productSearch.isBlank() ||
                                product.name.contains(productSearch, ignoreCase = true) ||
                                branch.name.contains(productSearch, ignoreCase = true)
                        }
                        .sortedWith(
                            compareBy<Pair<Product, UnitBranch>>(
                                { it.first.name.lowercase() },
                                { it.first.createdAt },
                                { it.second.sellPrice }
                            )
                        )
                    if (searchFocused || productSearch.isNotBlank()) {
                        if (suggestions.isEmpty()) {
                            Text("Không tìm thấy sản phẩm.")
                        } else {
                            Column(
                                modifier = Modifier.heightIn(max = 220.dp)
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                suggestions.forEach { (product, branch) ->
                                    Card(
                                        modifier = Modifier.fillMaxWidth(),
                                        onClick = {
                                            vm.selectedBranchId = branch.id
                                            vm.saleQuantityUnit = "kg"
                                            vm.saleUnitPrice = formatCurrencyInput(branch.sellPrice.toString())
                                            productSearch = ""
                                            focusManager.clearFocus()
                                        }
                                    ) {
                                        Row(
                                            Modifier.fillMaxWidth().padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            ProductImage(product.imagePath, Modifier.size(44.dp))
                                            Column(Modifier.weight(1f).padding(start = 10.dp)) {
                                                Text("${product.name} · ${branch.name}")
                                                Text(
                                                    "Tồn ${quantity(branch.stock, branch.unitType)} · ${money(branch.sellPrice)}",
                                                    style = MaterialTheme.typography.bodySmall
                                                )
                                            }
                                            Icon(Icons.Default.Add, contentDescription = "Chọn sản phẩm")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = vm.saleQuantity,
                            onValueChange = { vm.saleQuantity = it },
                            modifier = Modifier.weight(1f),
                            label = {
                                Text(
                                    if (selected?.second?.unitType == UnitType.WEIGHT) {
                                        "Số lượng (${vm.saleQuantityUnit})"
                                    } else {
                                        "Số lượng"
                                    }
                                )
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = if (selected?.second?.unitType == UnitType.WEIGHT) {
                                    KeyboardType.Decimal
                                } else {
                                    KeyboardType.Number
                                }
                            )
                        )
                        if (selected?.second?.unitType == UnitType.WEIGHT) {
                            TextButton(
                                onClick = {
                                    vm.saleQuantityUnit = if (vm.saleQuantityUnit == "kg") "g" else "kg"
                                }
                            ) {
                                Text(vm.saleQuantityUnit)
                            }
                        }
                    }
                    CurrencyTextField(
                        value = vm.saleUnitPrice.ifBlank {
                            selected?.second?.sellPrice?.let { formatCurrencyInput(it.toString()) }.orEmpty()
                        },
                        onValueChange = { vm.saleUnitPrice = it },
                        label = if (selected?.second?.unitType == UnitType.WEIGHT) "Giá / kg" else "Giá bán"
                    )
                }
            }
            item {
                Button(
                    onClick = {
                        if (vm.saleUnitPrice.isBlank()) {
                            vm.saleUnitPrice = selected?.second?.sellPrice?.toString().orEmpty()
                        }
                        vm.addSaleLine()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Text("Thêm dòng hàng")
                }
            }
            if (vm.saleLines.isNotEmpty()) {
                item { Text("Sản phẩm trong đơn", style = MaterialTheme.typography.titleMedium) }
                items(vm.saleLines.size) { index ->
                    val line = vm.saleLines[index]
                    Card(Modifier.fillMaxWidth()) {
                        Row(
                            Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text("${line.productName} · ${line.branchName}")
                                Text(
                                    "${quantity(line.quantity, line.unitType)} × ${money(line.unitPrice)} = ${money(line.total)}"
                                )
                            }
                            TextButton(onClick = { vm.removeSaleLine(index) }) { Text("Bỏ") }
                        }
                    }
                }
                item {
                    val total = vm.saleLines.sumOf { it.total }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Tổng đơn: ${money(total)}", style = MaterialTheme.typography.titleLarge)
                        OutlinedTextField(
                            value = vm.saleCustomer,
                            onValueChange = { vm.saleCustomer = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Khách hàng (để trống = Khách lẻ)") },
                            singleLine = true
                        )
                        CurrencyTextField(
                            value = vm.salePayment,
                            onValueChange = { vm.salePayment = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = "Đã thu (để trống = chưa thu)"
                        )
                        Button(onClick = vm::createSale, modifier = Modifier.fillMaxWidth()) {
                            Text("Lưu đơn và xuất kho")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OrdersScreen(orders: List<SalesOrder>, vm: KhoViewModel) {
    var paymentOrder by remember { mutableStateOf<SalesOrder?>(null) }
    var cancelOrder by remember { mutableStateOf<SalesOrder?>(null) }
    var paymentAmount by remember { mutableStateOf("") }
    var paymentError by remember { mutableStateOf<String?>(null) }
    if (orders.isEmpty()) {
        Box(Modifier.fillMaxSize().padding(16.dp)) {
            EmptyState("Chưa có đơn hàng.")
        }
    } else {
        LazyColumn(
            Modifier.fillMaxSize().padding(16.dp),
            contentPadding = PaddingValues(bottom = bottomClearance()),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(orders, key = { it.id }) { order ->
                OrderCard(
                    order = order,
                    vm = vm,
                    onPayment = {
                        paymentOrder = order
                        paymentAmount = formatCurrencyInput(
                            (order.totalAmount - order.paidAmount).coerceAtLeast(0L).toString()
                        )
                        paymentError = null
                    },
                    onCancel = { cancelOrder = order },
                    onRefund = { vm.confirmRefund(order.id) }
                )
            }
        }
    }
    paymentOrder?.let { order ->
        GlassAlertDialog(
            onDismissRequest = { paymentOrder = null },
            title = { DialogTitleWithClose("Ghi nhận thanh toán") { paymentOrder = null } },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Còn nợ ${money((order.totalAmount - order.paidAmount).coerceAtLeast(0L))}")
                    CurrencyTextField(
                        value = paymentAmount,
                        onValueChange = { paymentAmount = it },
                        label = "Số tiền nhận"
                    )
                    paymentError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val amount = parseCurrencyInput(paymentAmount)
                    val remaining = order.totalAmount - order.paidAmount
                    paymentError = if (amount == null || amount <= 0L || amount > remaining) {
                        "Nhập số tiền lớn hơn 0 và không vượt số còn nợ."
                    } else {
                        null
                    }
                    if (paymentError == null) {
                        vm.receivePayment(order.id, paymentAmount)
                        paymentOrder = null
                    }
                }) { Text("Lưu thanh toán") }
            },
            dismissButton = { TextButton(onClick = { paymentOrder = null }) { Text("Hủy") } }
        )
    }
    cancelOrder?.let { order ->
        GlassAlertDialog(
            onDismissRequest = { cancelOrder = null },
            title = { DialogTitleWithClose("Hủy đơn hàng?") { cancelOrder = null } },
            text = {
                Text(
                    "Tồn kho sẽ được hoàn lại ngay. Khoản đã thu ${money(order.paidAmount)} " +
                        "sẽ chờ xác nhận hoàn tiền riêng."
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    vm.cancelOrder(order.id)
                    cancelOrder = null
                }) { Text("Hủy đơn") }
            },
            dismissButton = { TextButton(onClick = { cancelOrder = null }) { Text("Quay lại") } }
        )
    }
}

@Composable
private fun OrderCard(
    order: SalesOrder,
    vm: KhoViewModel,
    onPayment: () -> Unit,
    onCancel: () -> Unit,
    onRefund: () -> Unit
) {
    val lines by remember(order.id) {
        vm.observeOrderLines(order.id)
    }.collectAsState(initial = emptyList())
    GlassCard(Modifier.fillMaxWidth()) {
        Text(order.customerName, style = MaterialTheme.typography.titleMedium)
        Text("${dateTime(order.createdAt)} · ${orderStatus(order.status)}")
        lines.forEach { line ->
            Text(
                "${line.productName} (${line.branchName}) × ${quantity(line.quantity)}" +
                    if (line.productDeleted) " · đã xóa" else ""
            )
        }
        Text("Tổng: ${money(order.totalAmount)}")
        if (order.status != "CANCELLED") {
            Text("Đã thu: ${money(order.paidAmount)} · Còn nợ: ${money((order.totalAmount - order.paidAmount).coerceAtLeast(0L))}")
        }
        if (order.status == "CANCELLED" && order.refundPending > 0L) {
            Text("Chờ xác nhận hoàn ${money(order.refundPending)}")
            TextButton(onClick = onRefund) { Text("Xác nhận đã hoàn tiền") }
        } else if (order.status != "CANCELLED") {
            if (order.paidAmount < order.totalAmount) {
                TextButton(onClick = onPayment) { Text("Thu tiền") }
            }
            TextButton(onClick = onCancel) { Text("Hủy đơn") }
        }
    }
}

private enum class ReportsSection(val title: String) {
    CHART("Biểu đồ"),
    NOTIFICATIONS("Thông báo")
}

@Composable
private fun Reports(
    products: List<Product>,
    archivedProducts: List<Product>,
    orders: List<SalesOrder>,
    orderLines: List<SalesOrderLine>,
    unreadLowStockCount: Int,
    initialTab: Int = 0,
    onMarkLowStockRead: () -> Unit
) {
    var section by remember(initialTab) {
        mutableStateOf(
            if (initialTab == 1) ReportsSection.NOTIFICATIONS else ReportsSection.CHART
        )
    }
    var detailsExpanded by remember { mutableStateOf(false) }
    val activeOrders = orders.filter { it.status != "CANCELLED" }
    val totalReceived = activeOrders.sumOf { it.paidAmount }
    val receivable = activeOrders.sumOf { (it.totalAmount - it.paidAmount).coerceAtLeast(0L) }
    val stockValue = products.sumOf { product ->
        product.branches.sumOf { calculateAmount(it.stock, it.buyPrice) }
    }
    val now = System.currentTimeMillis()
    val monthStart = Calendar.getInstance().apply {
        set(Calendar.DAY_OF_MONTH, 1)
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
    val dayStarts = mutableListOf<Long>()
    val dailyRevenue = mutableListOf<Long>()
    val dailyOrderCounts = mutableListOf<Int>()
    run {
        val cursor = Calendar.getInstance().apply { timeInMillis = monthStart }
        while (cursor.timeInMillis <= now) {
            val start = cursor.timeInMillis
            cursor.add(Calendar.DAY_OF_MONTH, 1)
            val end = cursor.timeInMillis
            val dayOrders = activeOrders.filter { it.createdAt >= start && it.createdAt < end }
            dayStarts += start
            dailyRevenue += dayOrders.sumOf { it.totalAmount }
            dailyOrderCounts += dayOrders.size
        }
    }
    val rangeRevenue = dailyRevenue.sum()
    val previousStart = Calendar.getInstance().apply {
        timeInMillis = monthStart
        add(Calendar.DAY_OF_MONTH, -dayStarts.size.coerceAtLeast(1))
    }.timeInMillis
    val previousRevenue = activeOrders
        .filter { it.createdAt >= previousStart && it.createdAt < monthStart }
        .sumOf { it.totalAmount }
    val revenueChangePercent = if (previousRevenue > 0L) {
        (rangeRevenue - previousRevenue).toFloat() * 100f / previousRevenue
    } else {
        0f
    }
    val todayStart = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
    val todayOrders = activeOrders.filter { it.createdAt >= todayStart }
    val todayOrderIds = todayOrders.map { it.id }.toSet()
    val branchBuyPrices = (products + archivedProducts)
        .flatMap { it.branches }
        .associate { it.id to it.buyPrice }
    val todayCost = orderLines
        .filter { it.orderId in todayOrderIds }
        .sumOf { calculateAmount(it.quantity, branchBuyPrices[it.branchId] ?: 0L) }
    val todayProfit = todayOrders.sumOf { it.totalAmount } - todayCost

    LazyColumn(
        Modifier.fillMaxSize().padding(16.dp),
        contentPadding = PaddingValues(bottom = bottomClearance()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item { Text("Thông báo & báo cáo", style = MaterialTheme.typography.headlineMedium) }
        item {
            ReportsSectionRow(
                selected = section,
                unreadCount = unreadLowStockCount,
                onSelect = { section = it }
            )
        }
        if (section == ReportsSection.CHART) {
            item {
                RevenueOverviewCard(
                    rangeStart = monthStart,
                    rangeEnd = now,
                    revenue = rangeRevenue,
                    changePercent = revenueChangePercent,
                    values = dailyRevenue,
                    dayStarts = dayStarts,
                    orderCounts = dailyOrderCounts,
                    expanded = detailsExpanded,
                    onToggleDetails = { detailsExpanded = !detailsExpanded }
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OverviewStatCard(
                        "Lợi nhuận",
                        "Hôm nay",
                        money(todayProfit),
                        Modifier.weight(1f)
                    )
                    OverviewStatCard(
                        "Đơn hàng",
                        "Hôm nay",
                        todayOrders.size.toString(),
                        Modifier.weight(1f)
                    )
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OverviewStatCard(
                        "Đã thu",
                        "Tổng",
                        money(totalReceived),
                        Modifier.weight(1f)
                    )
                    OverviewStatCard(
                        "Công nợ",
                        "Tổng",
                        money(receivable),
                        Modifier.weight(1f)
                    )
                }
            }
            item {
                OverviewStatCard(
                    "Tồn kho",
                    "Chi phí",
                    money(stockValue),
                    Modifier.fillMaxWidth()
                )
            }
        } else {
            item {
                val lowStock = products.flatMap { product ->
                    product.branches.filter(::isLowStock).map { branch -> product.name to branch }
                }
                GlassCard(Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Cần chú ý",
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.titleMedium
                        )
                        if (unreadLowStockCount > 0) {
                            IconButton(
                                onClick = onMarkLowStockRead,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(
                                    Icons.Default.Close,
                                    contentDescription = "Đánh dấu cảnh báo đã đọc"
                                )
                            }
                        }
                    }
                    if (lowStock.isEmpty()) {
                        Text("Không có mặt hàng nào sắp hết.")
                    } else {
                        lowStock.forEach { (name, branch) ->
                            Text(
                                "$name · ${branch.name}: ${quantity(branch.stock, branch.unitType)}",
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ReportsSectionRow(
    selected: ReportsSection,
    unreadCount: Int,
    onSelect: (ReportsSection) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        listOf(ReportsSection.CHART, ReportsSection.NOTIFICATIONS).forEach { item ->
            val isSelected = item == selected
            val shape = RoundedCornerShape(percent = 50)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(shape)
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                        else Color.Transparent
                    )
                    .border(
                        1.dp,
                        if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outlineVariant,
                        shape
                    )
                    .clickable { onSelect(item) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    if (item == ReportsSection.NOTIFICATIONS && unreadCount > 0) {
                        "${item.title} · $unreadCount"
                    } else {
                        item.title
                    },
                    style = MaterialTheme.typography.titleSmall,
                    color = if (isSelected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun RevenueOverviewCard(
    rangeStart: Long,
    rangeEnd: Long,
    revenue: Long,
    changePercent: Float,
    values: List<Long>,
    dayStarts: List<Long>,
    orderCounts: List<Int>,
    expanded: Boolean,
    onToggleDetails: () -> Unit
) {
    val rangeFormat = remember { SimpleDateFormat("d/M/yyyy", Locale("vi", "VN")) }
    val detailFormat = remember { SimpleDateFormat("dd/MM", Locale("vi", "VN")) }
    val accent = MaterialTheme.colorScheme.primary
    GlassCard(Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(8.dp))
                .padding(vertical = 9.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.CalendarMonth,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                "${rangeFormat.format(Date(rangeStart))} - ${rangeFormat.format(Date(rangeEnd))}",
                style = MaterialTheme.typography.bodyMedium,
                color = accent
            )
        }
        Spacer(Modifier.height(14.dp))
        Text("Doanh thu", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                money(revenue),
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.headlineMedium,
                color = accent,
                maxLines = 1
            )
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        if (changePercent < 0f) Icons.Default.ArrowDownward
                        else Icons.Default.ArrowUpward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        String.format(
                            Locale("vi", "VN"),
                            "%.2f%%",
                            kotlin.math.abs(changePercent)
                        ),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        RevenueChart(values, Modifier.fillMaxWidth().height(190.dp))
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
            TextButton(onClick = onToggleDetails) {
                Text(if (expanded) "THU GỌN" else "XEM CHI TIẾT")
            }
        }
        if (expanded) {
            dayStarts.forEachIndexed { index, start ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "${detailFormat.format(Date(start))} · ${orderCounts.getOrElse(index) { 0 }} đơn",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        money(values.getOrElse(index) { 0L }),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
private fun RevenueChart(values: List<Long>, modifier: Modifier = Modifier) {
    val accent = MaterialTheme.colorScheme.primary
    val gridColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.8f)
    val chartMax = (values.maxOrNull() ?: 0L).coerceAtLeast(1L)
    val ticks = listOf(1.0, 0.75, 0.5, 0.25, 0.0).map { (chartMax.toDouble() * it).toLong() }
    Row(modifier) {
        Column(
            modifier = Modifier.width(54.dp).fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.End
        ) {
            ticks.forEach { tick ->
                Text(
                    compactMoney(tick),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.width(8.dp))
        Canvas(Modifier.weight(1f).fillMaxHeight()) {
            val width = size.width
            val height = size.height
            val stepY = height / 4f
            val dash = PathEffect.dashPathEffect(floatArrayOf(7f, 9f))
            for (index in 0..4) {
                val y = stepY * index
                drawLine(
                    color = gridColor,
                    start = Offset(0f, y),
                    end = Offset(width, y),
                    strokeWidth = 1.dp.toPx(),
                    pathEffect = dash
                )
            }
            drawLine(
                color = gridColor,
                start = Offset(0f, 0f),
                end = Offset(0f, height),
                strokeWidth = 1.dp.toPx()
            )
            if (values.isNotEmpty()) {
                val points = values.mapIndexed { index, value ->
                    val x = if (values.size == 1) width / 2f
                    else width * index / (values.size - 1f)
                    val y = height - (value.toFloat() / chartMax.toFloat()) * height
                    Offset(x, y)
                }
                val areaPath = Path().apply {
                    moveTo(points.first().x, height)
                    points.forEach { lineTo(it.x, it.y) }
                    lineTo(points.last().x, height)
                    close()
                }
                drawPath(
                    areaPath,
                    Brush.verticalGradient(
                        listOf(accent.copy(alpha = 0.30f), accent.copy(alpha = 0.0f))
                    )
                )
                val linePath = Path().apply {
                    moveTo(points.first().x, points.first().y)
                    points.drop(1).forEach { lineTo(it.x, it.y) }
                }
                drawPath(
                    linePath,
                    accent,
                    style = Stroke(width = 2.5.dp.toPx())
                )
                points.forEach { point ->
                    drawCircle(accent, radius = 3.dp.toPx(), center = point)
                }
            }
        }
    }
}

@Composable
private fun OverviewStatCard(
    title: String,
    subtitle: String,
    value: String,
    modifier: Modifier = Modifier
) {
    GlassCard(modifier) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Text(
            subtitle,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(6.dp))
        Text(
            value,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

private fun compactMoney(value: Long): String = when {
    value >= 1_000_000_000L ->
        String.format(Locale("vi", "VN"), "%.1fT", value / 1_000_000_000.0)
    value >= 1_000_000L ->
        String.format(Locale("vi", "VN"), "%.1fTr", value / 1_000_000.0)
    value >= 1_000L ->
        String.format(Locale("vi", "VN"), "%.0fk", value / 1_000.0)
    else -> value.toString()
}

@Composable
private fun UserAvatar(photo: String?, modifier: Modifier = Modifier) {
    val model = remember(photo) {
        when {
            photo.isNullOrBlank() -> null
            photo.startsWith("http://") || photo.startsWith("https://") ||
                photo.startsWith("content://") || photo.startsWith("file://") ->
                Uri.parse(photo)
            else -> File(photo)
        }
    }
    Box(
        modifier = modifier.clip(CircleShape)
            .background(MaterialTheme.colorScheme.secondaryContainer),
        contentAlignment = Alignment.Center
    ) {
        if (model == null) {
            Icon(
                Icons.Default.Person,
                contentDescription = "Ảnh tài khoản",
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.fillMaxSize().padding(8.dp)
            )
        } else {
            AsyncImage(
                model = model,
                contentDescription = "Ảnh tài khoản",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun AccountChooserDialog(
    displayName: String?,
    email: String?,
    photo: String?,
    localOnly: Boolean,
    canSignIn: Boolean,
    onDismiss: () -> Unit,
    onAddAccount: () -> Unit,
    onEnableCodeSync: (() -> Unit)?,
    onSignOut: (() -> Unit)?
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "Tài khoản và đồng bộ",
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.titleLarge
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Đóng tài khoản")
                    }
                }
                if (!localOnly) {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        UserAvatar(photo, Modifier.size(56.dp))
                        Column {
                            Text(displayName ?: "Tài khoản thiết bị", style = MaterialTheme.typography.titleMedium)
                            email?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
                        }
                    }
                } else {
                    Text("Bạn đang dùng kho ngoại tuyến trên thiết bị này.")
                    Text(
                        "Tài khoản đồng bộ gắn với thiết bị này. Không xóa dữ liệu ứng dụng trước khi có cách khôi phục tài khoản.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    onEnableCodeSync?.let { enableSync ->
                        TextButton(
                            onClick = enableSync,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Đăng nhập PocketBase để bật đồng bộ")
                        }
                    } ?: Text("Đồng bộ qua Internet cần đăng nhập PocketBase.")
                }
                if (canSignIn) {
                    TextButton(
                        onClick = onAddAccount,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(Modifier.size(10.dp))
                        Text(if (localOnly) "Đăng nhập PocketBase" else "Thêm hoặc đổi tài khoản")
                    }
                } else if (localOnly) {
                    Text("Đăng nhập PocketBase chưa khả dụng.")
                }
                if (!localOnly && onSignOut != null) {
                    HorizontalDivider()
                    TextButton(onClick = { onSignOut() }, modifier = Modifier.fillMaxWidth()) {
                        Text("Đăng xuất")
                    }
                }
            }
        }
    }
}

@Composable
private fun RenameWarehouseDialog(
    currentName: String,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var name by remember(currentName) { mutableStateOf(currentName) }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Đổi tên kho", onDismiss) },
        text = {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Tên kho") },
                singleLine = true
            )
        },
        confirmButton = {
            TextButton(
                onClick = { if (name.isNotBlank()) onSave(name.trim()) },
                enabled = name.isNotBlank()
            ) { Text("Lưu") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Hủy") } }
    )
}

@Composable
private fun InventoryImportDialog(
    imported: List<InventoryBackupProduct>,
    existingProducts: List<Product>,
    onDismiss: () -> Unit,
    onConfirm: (List<InventoryImportDecision>) -> Unit
) {
    val existingNames = existingProducts.map { normalizeProductName(it.name).lowercase(Locale.ROOT) }
    var decisions by remember(imported, existingProducts) {
        mutableStateOf(
            imported.map { product ->
                val duplicate = normalizeProductName(product.name).lowercase(Locale.ROOT) in existingNames
                InventoryImportDecision(
                    product = product,
                    action = if (duplicate) DuplicateImportAction.SKIP else DuplicateImportAction.CREATE_NEW,
                    newName = if (duplicate) suggestedProductName(product.name, existingNames) else product.name
                )
            }
        )
    }
    val newNames = decisions
        .filter { it.action == DuplicateImportAction.CREATE_NEW }
        .mapNotNull { it.newName?.let(::normalizeProductName) }
    val hasNameConflict = decisions.any {
        it.action == DuplicateImportAction.CREATE_NEW && it.newName.isNullOrBlank()
    } || newNames.map { it.lowercase(Locale.ROOT) }.distinct().size != newNames.size ||
        newNames.any { it.lowercase(Locale.ROOT) in existingNames }
    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose("Kiểm tra sản phẩm nhập", onDismiss) },
        text = {
            Column(
                modifier = Modifier.heightIn(max = 440.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Chọn cách xử lý cho từng sản phẩm trùng tên.")
                decisions.forEachIndexed { index, decision ->
                    val duplicate = normalizeProductName(decision.product.name)
                        .lowercase(Locale.ROOT) in existingNames
                    GlassCard(Modifier.fillMaxWidth()) {
                        Text(decision.product.name, style = MaterialTheme.typography.titleSmall)
                        if (duplicate) {
                            listOf(
                                DuplicateImportAction.SKIP to "Bỏ qua",
                                DuplicateImportAction.KEEP_CURRENT_PRICES to "Cập nhật tồn, giữ giá hiện tại",
                                DuplicateImportAction.CREATE_NEW to "Tạo sản phẩm mới"
                            ).forEach { (action, label) ->
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    RadioButton(
                                        selected = decision.action == action,
                                        onClick = {
                                            val updated = decisions.toMutableList()
                                            updated[index] = decision.copy(
                                                action = action,
                                                newName = if (action == DuplicateImportAction.CREATE_NEW) {
                                                    suggestedProductName(decision.product.name, existingNames)
                                                } else {
                                                    decision.newName
                                                }
                                            )
                                            decisions = updated
                                        }
                                    )
                                    Text(label)
                                }
                            }
                        } else {
                            Text("Sẽ thêm sản phẩm mới.")
                        }
                        if (decision.action == DuplicateImportAction.CREATE_NEW) {
                            OutlinedTextField(
                                value = decision.newName.orEmpty(),
                                onValueChange = { value ->
                                    val updated = decisions.toMutableList()
                                    updated[index] = decision.copy(newName = value)
                                    decisions = updated
                                },
                                modifier = Modifier.fillMaxWidth(),
                                label = { Text("Tên sản phẩm mới") },
                                singleLine = true
                            )
                        }
                    }
                }
                if (hasNameConflict) {
                    Text(
                        "Tên mới phải khác sản phẩm đang có và không được trùng nhau.",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(decisions) },
                enabled = !hasNameConflict && decisions.any { it.action != DuplicateImportAction.SKIP }
            ) { Text("Nhập dữ liệu") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Hủy") } }
    )
}

private fun suggestedProductName(name: String, existingNames: List<String>): String {
    var version = 1
    var suggestion: String
    do {
        suggestion = "$name v$version"
        version++
    } while (normalizeProductName(suggestion).lowercase(Locale.ROOT) in existingNames)
    return suggestion
}

@Composable
private fun ColorSettingButton(
    title: String,
    color: Color,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Box(
            Modifier.size(22.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(color)
        )
        Text(title, modifier = Modifier.weight(1f).padding(start = 10.dp), maxLines = 1)
        Icon(Icons.Default.Edit, contentDescription = "Chỉnh $title")
    }
}

@Composable
private fun ColorPickerDialog(
    initialHex: String,
    title: String,
    onDismiss: () -> Unit,
    onApply: (String) -> Unit
) {
    val initialColor = colorFromHex(initialHex) ?: Color(0xFF0EA5E9)
    val hsv = remember(initialHex) {
        FloatArray(3).also {
            android.graphics.Color.colorToHSV(initialColor.toArgb(), it)
        }
    }
    var hue by remember(initialHex) { mutableFloatStateOf(hsv[0]) }
    var saturation by remember(initialHex) { mutableFloatStateOf(hsv[1]) }
    var brightness by remember(initialHex) { mutableFloatStateOf(hsv[2]) }
    var alpha by remember(initialHex) { mutableFloatStateOf(initialColor.alpha) }
    val selectedColor = Color(
        android.graphics.Color.HSVToColor(floatArrayOf(hue, saturation, brightness))
    ).copy(alpha = alpha)

    fun updateHue(position: Float, width: Float) {
        hue = (position / width * 360f).coerceIn(0f, 360f)
    }

    fun updateTone(position: Offset, width: Float, height: Float) {
        saturation = (position.x / width).coerceIn(0f, 1f)
        brightness = (1f - position.y / height).coerceIn(0f, 1f)
    }

    GlassAlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitleWithClose(title, onDismiss) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Canvas(
                    Modifier.fillMaxWidth().height(120.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .pointerInput(hue) {
                            detectTapGestures { updateTone(it, size.width.toFloat(), size.height.toFloat()) }
                        }
                        .pointerInput(hue) {
                            detectDragGestures(
                                onDragStart = {
                                    updateTone(it, size.width.toFloat(), size.height.toFloat())
                                }
                            ) { change, _ ->
                                updateTone(change.position, size.width.toFloat(), size.height.toFloat())
                                change.consume()
                            }
                        }
                ) {
                    val hueColor = Color(
                        android.graphics.Color.HSVToColor(floatArrayOf(hue, 1f, 1f))
                    )
                    drawRect(color = hueColor)
                    drawRect(brush = Brush.horizontalGradient(listOf(Color.White, Color.Transparent)))
                    drawRect(brush = Brush.verticalGradient(listOf(Color.Transparent, Color.Black)))
                }
                Canvas(
                    Modifier.fillMaxWidth().height(20.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .pointerInput(Unit) {
                            detectTapGestures { updateHue(it.x, size.width.toFloat()) }
                        }
                        .pointerInput(Unit) {
                            detectDragGestures(
                                onDragStart = { updateHue(it.x, size.width.toFloat()) }
                            ) { change, _ ->
                                updateHue(change.position.x, size.width.toFloat())
                                change.consume()
                            }
                        }
                ) {
                    val colors = (0..6).map { step ->
                        Color(android.graphics.Color.HSVToColor(floatArrayOf(step * 60f, 1f, 1f)))
                    }
                    drawRect(brush = Brush.horizontalGradient(colors))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Độ đục ${(alpha * 100).toInt()}%", modifier = Modifier.weight(1f))
                    Box(
                        Modifier.size(28.dp).clip(RoundedCornerShape(6.dp))
                            .background(selectedColor)
                    )
                }
                Slider(value = alpha, onValueChange = { alpha = it })
                OutlinedTextField(
                    value = String.format(Locale.ROOT, "#%08X", selectedColor.toArgb()),
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Mã màu ARGB") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onApply(String.format(Locale.ROOT, "#%08X", selectedColor.toArgb()))
                }
            ) { Text("Dùng màu này") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Hủy") } }
    )
}

@Composable
private fun SettingsScreen(
    appName: String,
    canCreateShareCode: Boolean,
    shareCodeEnabled: Boolean,
    shareCode: String,
    savedShareCode: String?,
    onShareCodeInputChange: (String) -> Unit,
    onShareCodeEnabledChange: (Boolean) -> Unit,
    onCreateShareCode: (suspend (String?) -> String)?,
    onShareCodeCreated: (String) -> Unit,
    onLoadShareRequests: (suspend () -> List<String>)?,
    onDecideShareRequest: (suspend (String, Boolean) -> Unit)?,
    onReceiveNearbyShareCode: () -> Unit,
    accountDisplayName: String?,
    accountEmail: String?,
    accountPhoto: String?,
    localOnly: Boolean,
    syncError: String?,
    onRetrySync: () -> Unit,
    canChangeAccount: Boolean,
    onRequestSignIn: (() -> Unit)?,
    onEnableCodeSync: (() -> Unit)?,
    onSignOut: (() -> Unit)?,
    onPhotoChange: (String?) -> Unit,
    appearance: AppAppearance,
    products: List<Product>,
    onAppNameChange: (String) -> Unit,
    onAppearanceChange: (AppAppearance) -> Unit,
    onBackupMessage: (String) -> Unit,
    onImport: (List<InventoryImportDecision>) -> Unit,
    onExportSyncFile: (Uri) -> Unit,
    onImportSyncFile: (Uri) -> Unit,
    onShareSyncFile: () -> Unit,
    onDeleteAllProducts: () -> Unit,
    onClearAllHistory: () -> Unit,
    onClearAllWarehouseData: () -> Unit,
    lowStockNotificationsEnabled: Boolean,
    onLowStockNotificationsChange: (Boolean) -> Unit,
    syncAutoCreateMissing: Boolean,
    onSyncAutoCreateMissingChange: (Boolean) -> Unit,
    syncWindowDays: Int,
    onSyncWindowDaysChange: (Int) -> Unit,
    archivedRetentionDays: Int,
    onArchivedRetentionDaysChange: (Int) -> Unit,
    settingsBackupValues: Map<String, String>,
    qrBackupAccounts: List<SettingsQrAccount>,
    onApplySettingsBackup: (SettingsBackupData) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var backgroundHex by remember(appearance.backgroundHex) {
        mutableStateOf(appearance.backgroundHex)
    }
    var buttonHex by remember(appearance.buttonHex) {
        mutableStateOf(appearance.buttonHex)
    }
    var secondaryHex by remember(appearance.secondaryHex) {
        mutableStateOf(appearance.secondaryHex)
    }
    var textHex by remember(appearance.textHex) {
        mutableStateOf(appearance.textHex)
    }
    var appearanceExpanded by remember { mutableStateOf(false) }
    var working by remember { mutableStateOf(false) }
    var creatingShareCode by remember { mutableStateOf(false) }
    var showNearbyShareDialog by remember { mutableStateOf(false) }
    var shareRequests by remember { mutableStateOf<List<String>>(emptyList()) }
    var loadingShareRequests by remember { mutableStateOf(false) }
    var decidingShareRequest by remember { mutableStateOf<String?>(null) }
    var pendingImport by remember { mutableStateOf<List<InventoryBackupProduct>?>(null) }
    var pickerTarget by remember { mutableStateOf<String?>(null) }
    var showAdvancedDeleteDialog by remember { mutableStateOf(false) }
    var pendingAdvancedDelete by remember { mutableStateOf<String?>(null) }
    var pendingSettingsRestore by remember { mutableStateOf<SettingsBackupData?>(null) }
    var syncWindowDaysInput by remember(syncWindowDays) { mutableStateOf(syncWindowDays.toString()) }
    var archivedRetentionDaysInput by remember(archivedRetentionDays) {
        mutableStateOf(archivedRetentionDays.toString())
    }

    val settingsExportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) scope.launch {
            working = true
            try {
                withContext(Dispatchers.IO) {
                    SettingsBackup.write(context, uri, appName, settingsBackupValues, qrBackupAccounts)
                }
                onBackupMessage("Đã sao lưu cài đặt, tên kho và thông tin mã QR.")
            } catch (failure: Exception) {
                onBackupMessage("Không sao lưu được cài đặt: ${failure.localizedMessage ?: "lỗi tệp"}")
            } finally { working = false }
        }
    }
    val settingsImportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) scope.launch {
            working = true
            try {
                val backup = withContext(Dispatchers.IO) { SettingsBackup.read(context, uri) }
                if (backup.fileType != SettingsBackup.FILE_TYPE_SETTINGS) {
                    SettingsBackup.deleteImportedImages(backup)
                    onBackupMessage("Tệp này là tệp chia sẻ kho; hãy mở bằng chức năng Chia sẻ để nhận kho.")
                } else {
                    pendingSettingsRestore = backup
                }
            } catch (failure: Exception) {
                onBackupMessage("Không đọc được tệp cài đặt: ${failure.localizedMessage ?: "tệp không hợp lệ"}")
            } finally { working = false }
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/zip")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                working = true
                try {
                    withContext(Dispatchers.IO) {
                        InventoryBackup.write(context, uri, products)
                    }
                    onBackupMessage("Đã xuất ZIP gồm sản phẩm, số lượng, giá và ảnh trong kho.")
                } catch (failure: IOException) {
                    onBackupMessage("Không xuất được ZIP: ${failure.localizedMessage ?: "lỗi tệp"}")
                } finally {
                    working = false
                }
            }
        }
    }
    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                working = true
                try {
                    val imported = withContext(Dispatchers.IO) {
                        InventoryBackup.read(context, uri)
                    }
                    pendingImport = imported
                } catch (failure: IOException) {
                    onBackupMessage("Không nhập được ZIP: ${failure.localizedMessage ?: "lỗi tệp"}")
                } catch (failure: IllegalArgumentException) {
                    onBackupMessage("Tệp sao lưu không hợp lệ: ${failure.localizedMessage ?: "dữ liệu sai"}")
                } catch (failure: JSONException) {
                    onBackupMessage("Tệp sao lưu thiếu dữ liệu hợp lệ.")
                } finally {
                    working = false
                }
            }
        }
    }
    val syncExportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument(MovementSync.MIME_TYPE)
    ) { uri ->
        if (uri != null) onExportSyncFile(uri)
    }
    val syncImportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) onImportSyncFile(uri)
    }
    val accountPhotoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                try {
                    val savedPath = withContext(Dispatchers.IO) {
                        val directory = File(context.filesDir, "account-photos")
                        if (!directory.exists() && !directory.mkdirs()) {
                            throw IOException("Không tạo được thư mục ảnh tài khoản.")
                        }
                        val destination = File(directory, "${UUID.randomUUID()}.jpg")
                        try {
                            context.contentResolver.openInputStream(uri)?.use { input ->
                                FileOutputStream(destination).use { output -> input.copyTo(output) }
                            } ?: throw IOException("Không đọc được ảnh đã chọn.")
                            destination.absolutePath
                        } catch (failure: IOException) {
                            destination.delete()
                            throw failure
                        } catch (failure: SecurityException) {
                            destination.delete()
                            throw failure
                        }
                    }
                    onPhotoChange(savedPath)
                } catch (failure: IOException) {
                    onBackupMessage(
                        "Không lưu được ảnh tài khoản: ${failure.localizedMessage ?: "lỗi tệp"}"
                    )
                } catch (failure: SecurityException) {
                    onBackupMessage("Không có quyền đọc ảnh tài khoản đã chọn.")
                }
            }
        }
    }

    LaunchedEffect(shareCodeEnabled, canCreateShareCode, appName) {
        val loadRequests = onLoadShareRequests ?: return@LaunchedEffect
        if (!shareCodeEnabled || !canCreateShareCode) return@LaunchedEffect
        loadingShareRequests = true
        try {
            shareRequests = loadRequests()
        } catch (error: kotlinx.coroutines.CancellationException) {
            throw error
        } catch (error: IOException) {
            onBackupMessage(
                "Không tải được yêu cầu tham gia: ${error.localizedMessage ?: "lỗi PocketBase"}"
            )
        } catch (error: IllegalStateException) {
            onBackupMessage(error.message ?: "Không tải được yêu cầu tham gia.")
        } finally {
            loadingShareRequests = false
        }
    }

    Box(Modifier.fillMaxSize()) {
        LazyColumn(
            Modifier.align(Alignment.TopCenter).widthIn(max = 1120.dp).fillMaxSize().padding(16.dp),
            contentPadding = PaddingValues(bottom = bottomClearance()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
            GlassCard(Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    UserAvatar(accountPhoto, Modifier.size(56.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Tài khoản", style = MaterialTheme.typography.titleMedium)
                        Text(accountDisplayName ?: if (localOnly) "Ngoại tuyến" else "PocketBase")
                        accountEmail?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
                    }
                }
                TextButton(onClick = { accountPhotoPicker.launch(arrayOf("image/*")) }) {
                    Text(if (accountPhoto == null) "Thêm ảnh cá nhân" else "Đổi ảnh cá nhân")
                }
                if (localOnly) {
                    Text(
                        "Kho vẫn dùng được ngoại tuyến. Đăng nhập PocketBase để đồng bộ với các thiết bị khác qua Internet.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    onEnableCodeSync?.let { enableSync ->
                        TextButton(onClick = enableSync) {
                            Text("Đăng nhập PocketBase")
                        }
                    }
                    onRequestSignIn?.let { signIn ->
                        TextButton(onClick = signIn) {
                            Text("Đăng nhập PocketBase")
                        }
                    }
                } else {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (canChangeAccount) {
                            TextButton(onClick = { onRequestSignIn?.invoke() }) {
                                Text("Đổi tài khoản")
                            }
                        }
                        onSignOut?.let { signOut ->
                            TextButton(onClick = signOut) { Text("Đăng xuất") }
                        }
                    }
                }
            }
            }
        }
        item { Text("Cài đặt ứng dụng", style = MaterialTheme.typography.headlineSmall) }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Settings, contentDescription = null)
                    Text("  Sao lưu/phục hồi cài đặt", style = MaterialTheme.typography.titleMedium)
                }
                Text("Chỉ gồm giao diện, tùy chọn ứng dụng, tên kho và mã QR/thông tin nhận tiền. Tách riêng với dữ liệu sản phẩm và tệp đồng bộ.")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { settingsExportLauncher.launch(FileExportNames.settings()) },
                        enabled = !working,
                        modifier = Modifier.weight(1f)
                    ) { Text("Xuất cài đặt") }
                    OutlinedButton(
                        onClick = { settingsImportLauncher.launch(arrayOf("application/json", "application/octet-stream", "*/*")) },
                        enabled = !working,
                        modifier = Modifier.weight(1f)
                    ) { Text("Nhập cài đặt") }
                }
            }
            pendingSettingsRestore?.let { backup ->
                GlassAlertDialog(
                    onDismissRequest = {
                        SettingsBackup.deleteImportedImages(backup)
                        pendingSettingsRestore = null
                    },
                    title = { DialogTitleWithClose("Phục hồi cài đặt?") {
                        SettingsBackup.deleteImportedImages(backup)
                        pendingSettingsRestore = null
                    } },
                    text = { Text("Sẽ áp dụng cài đặt, đổi tên kho thành “${backup.warehouseName}” và thay danh sách QR bằng ${backup.qrAccounts.size} mục trong tệp.") },
                    confirmButton = {
                        TextButton(onClick = {
                            onApplySettingsBackup(backup)
                            pendingSettingsRestore = null
                        }) { Text("Phục hồi") }
                    },
                    dismissButton = {
                        TextButton(onClick = {
                            SettingsBackup.deleteImportedImages(backup)
                            pendingSettingsRestore = null
                        }) { Text("Hủy") }
                    }
                )
            }
        }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Warehouse, contentDescription = null)
                    Text(
                        "  Tên kho",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                OutlinedTextField(
                    value = appName,
                    onValueChange = onAppNameChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Tên hiển thị") },
                    singleLine = true
                )
                if (localOnly || canCreateShareCode) {
                    HorizontalDivider(Modifier.padding(vertical = 8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("Chia sẻ kho bằng mã", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Bật để tạo mã và cho phép thiết bị khác yêu cầu tham gia.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Switch(
                            checked = shareCodeEnabled,
                            onCheckedChange = onShareCodeEnabledChange
                        )
                    }
                    if (shareCodeEnabled) {
                        if (!canCreateShareCode || onCreateShareCode == null) {
                            Text(
                                "Đang kết nối tài khoản thiết bị. Sau khi kết nối xong, bạn có thể tạo hoặc nhập mã.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        OutlinedTextField(
                            value = shareCode,
                            onValueChange = { value ->
                                onShareCodeInputChange(
                                    value.filterNot(Char::isWhitespace)
                                        .uppercase()
                                        .take(32)
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Mã chia sẻ (32 ký tự A-F, 0-9)") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii)
                        )
                        Text(
                            if (shareCode.isBlank()) {
                                "Chưa có mã. Tạo mã ngẫu nhiên hoặc nhập mã cũ để khôi phục."
                            } else if (shareCode.length == 32 && shareCode.all {
                                    it.isDigit() || it in 'A'..'F'
                                }) {
                                "Mã hợp lệ. Lưu lại cùng mã cũ sẽ khôi phục quyền chia sẻ trước đó."
                            } else {
                                "Mã cần đúng 32 ký tự từ A-F và 0-9."
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                        onCreateShareCode?.let { createShareCode ->
                            Button(
                                onClick = {
                                scope.launch {
                                    creatingShareCode = true
                                    try {
                                        val code = createShareCode(
                                            shareCode.takeIf { it.isNotBlank() }
                                        )
                                        onShareCodeInputChange(code)
                                        onShareCodeCreated(code)
                                    } catch (error: kotlinx.coroutines.CancellationException) {
                                        throw error
                                    } catch (error: IOException) {
                                        onBackupMessage(
                                            "Không tạo được mã chia sẻ: " +
                                                (error.localizedMessage ?: "lỗi PocketBase")
                                        )
                                    } catch (error: IllegalArgumentException) {
                                        onBackupMessage(error.message ?: "Mã chia sẻ không hợp lệ.")
                                    } catch (error: IllegalStateException) {
                                        onBackupMessage(
                                            error.message ?: "Không thể tạo mã chia sẻ."
                                        )
                                    } finally {
                                        creatingShareCode = false
                                    }
                                }
                                },
                                enabled = !creatingShareCode &&
                                    (shareCode.isBlank() || (
                                        shareCode.length == 32 &&
                                            shareCode.all { it.isDigit() || it in 'A'..'F' }
                                        )),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (creatingShareCode) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp))
                                    Text("  Đang lưu mã...")
                                } else if (shareCode.isBlank()) {
                                    Icon(Icons.Default.Share, contentDescription = null)
                                    Text("  Tạo mã ngẫu nhiên")
                                } else {
                                    Icon(Icons.Default.Check, contentDescription = null)
                                    Text("  Lưu hoặc khôi phục mã này")
                                }
                            }
                        }
                        Text(
                            "Tắt mã sẽ ngừng yêu cầu mới. Thiết bị đã tham gia còn quyền tới 30 ngày nếu không đồng bộ; mã và dữ liệu cũ không bị xóa.",
                            style = MaterialTheme.typography.bodySmall
                        )
                        if (onLoadShareRequests != null && onDecideShareRequest != null) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Yêu cầu tham gia (${shareRequests.size})",
                                    style = MaterialTheme.typography.titleSmall,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(
                                    enabled = !loadingShareRequests,
                                    onClick = {
                                        scope.launch {
                                            loadingShareRequests = true
                                            try {
                                                shareRequests = onLoadShareRequests()
                                            } catch (error: kotlinx.coroutines.CancellationException) {
                                                throw error
                                            } catch (error: IOException) {
                                                onBackupMessage(
                                                    "Không tải được yêu cầu: " +
                                                        (error.localizedMessage ?: "lỗi mạng")
                                                )
                                            } catch (error: IllegalStateException) {
                                                onBackupMessage(
                                                    error.message ?: "Không tải được yêu cầu."
                                                )
                                            } finally {
                                                loadingShareRequests = false
                                            }
                                        }
                                    }
                                ) { Text(if (loadingShareRequests) "Đang tải..." else "Làm mới") }
                            }
                            shareRequests.forEach { memberUid ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "Thiết bị ${memberUid.takeLast(8)}",
                                        modifier = Modifier.weight(1f),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                    TextButton(
                                        enabled = decidingShareRequest != memberUid,
                                        onClick = {
                                            scope.launch {
                                                decidingShareRequest = memberUid
                                                try {
                                                    onDecideShareRequest(memberUid, true)
                                                    shareRequests = shareRequests - memberUid
                                                } catch (error: kotlinx.coroutines.CancellationException) {
                                                    throw error
                                                } catch (error: IOException) {
                                                    onBackupMessage(
                                                        "Không duyệt được yêu cầu: " +
                                                            (error.localizedMessage ?: "lỗi PocketBase")
                                                    )
                                                } catch (error: IllegalStateException) {
                                                    onBackupMessage(
                                                        error.message ?: "Không duyệt được yêu cầu."
                                                    )
                                                } finally {
                                                    decidingShareRequest = null
                                                }
                                            }
                                        }
                                    ) { Text("Duyệt") }
                                    TextButton(
                                        enabled = decidingShareRequest != memberUid,
                                        onClick = {
                                            scope.launch {
                                                decidingShareRequest = memberUid
                                                try {
                                                    onDecideShareRequest(memberUid, false)
                                                    shareRequests = shareRequests - memberUid
                                                } catch (error: kotlinx.coroutines.CancellationException) {
                                                    throw error
                                                } catch (error: IOException) {
                                                    onBackupMessage(
                                                        "Không từ chối được yêu cầu: " +
                                                            (error.localizedMessage ?: "lỗi PocketBase")
                                                    )
                                                } catch (error: IllegalStateException) {
                                                    onBackupMessage(
                                                        error.message ?: "Không từ chối được yêu cầu."
                                                    )
                                                } finally {
                                                    decidingShareRequest = null
                                                }
                                            }
                                        }
                                    ) { Text("Từ chối") }
                                }
                            }
                        }
                    }
                    OutlinedButton(
                        onClick = { showNearbyShareDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null)
                        Text("  Chia sẻ xung quanh")
                    }
                }
            }
        }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Palette, contentDescription = null)
                    Text("  Giao diện", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.weight(1f))
                    IconButton(onClick = { appearanceExpanded = !appearanceExpanded }) {
                        Icon(
                            if (appearanceExpanded) Icons.Default.ExpandLess
                            else Icons.Default.ExpandMore,
                            contentDescription = if (appearanceExpanded) {
                                "Thu gọn tùy chọn giao diện"
                            } else {
                                "Mở rộng tùy chọn giao diện"
                            }
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ThemeMode.entries.forEach { mode ->
                        val icon = when (mode) {
                            ThemeMode.SYSTEM -> Icons.Default.BrightnessAuto
                            ThemeMode.LIGHT -> Icons.Default.LightMode
                            ThemeMode.DARK -> Icons.Default.DarkMode
                            ThemeMode.CUSTOM -> Icons.Default.Palette
                        }
                        val selected = appearance.mode == mode
                        Surface(
                            modifier = Modifier.weight(1f).height(48.dp)
                                .clickable {
                                    onAppearanceChange(appearance.copy(mode = mode))
                                },
                            shape = RoundedCornerShape(14.dp),
                            color = if (selected) {
                                MaterialTheme.colorScheme.secondaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                            },
                            tonalElevation = if (selected) 2.dp else 0.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    icon,
                                    contentDescription = mode.title,
                                    tint = if (selected) {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                        }
                    }
                }
                if (appearanceExpanded) {
                    Text(
                        "Chiều cao thanh tab: ${appearance.bottomTabHeightDp.toInt()} dp",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Slider(
                        value = appearance.bottomTabHeightDp,
                        onValueChange = { height ->
                            onAppearanceChange(
                                appearance.copy(bottomTabHeightDp = height)
                            )
                        },
                        valueRange = 48f..72f,
                        steps = 11
                    )
                    Text(
                        "Khoảng cách giữa các nút: ${appearance.bottomTabSpacingDp.toInt()} dp",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Slider(
                        value = appearance.bottomTabSpacingDp,
                        onValueChange = { spacing ->
                            onAppearanceChange(
                                appearance.copy(bottomTabSpacingDp = spacing)
                            )
                        },
                        valueRange = 0f..24f,
                        steps = 11
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("Hiệu ứng kính mờ", style = MaterialTheme.typography.titleSmall)
                            Text(
                                "Mặc định bật với độ mờ 10 dp và nền trong suốt 20%; áp dụng cho thanh tab, các nút QR/Thêm/Lọc và menu ngăn kéo.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Switch(
                            checked = appearance.glassEffectEnabled,
                            onCheckedChange = { enabled ->
                                onAppearanceChange(appearance.copy(glassEffectEnabled = enabled))
                            }
                        )
                    }
                    if (appearance.glassEffectEnabled) {
                        Text(
                            if (appearance.glassBlurDp < 0.5f) {
                                "Độ mờ: tắt"
                            } else {
                                "Độ mờ: ${appearance.glassBlurDp.toInt()} dp"
                            },
                            style = MaterialTheme.typography.titleSmall
                        )
                        Slider(
                            value = appearance.glassBlurDp,
                            onValueChange = { blur ->
                                onAppearanceChange(appearance.copy(glassBlurDp = blur))
                            },
                            valueRange = 0f..30f,
                            steps = 5
                        )
                        Text(
                            "Độ trong suốt nền: " +
                                "${((1f - appearance.glassBackgroundAlpha) * 100).toInt()} %",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Slider(
                            value = (1f - appearance.glassBackgroundAlpha) * 100f,
                            onValueChange = { percent ->
                                onAppearanceChange(
                                    appearance.copy(
                                        glassBackgroundAlpha = (1f - percent / 100f)
                                            .coerceIn(0f, 1f)
                                    )
                                )
                            },
                            valueRange = 0f..100f,
                            steps = 19
                        )
                    }
                    Text("Màu giao diện", style = MaterialTheme.typography.titleSmall)
                    ColorSettingButton(
                        title = "Màu nền",
                        color = colorFromHex(backgroundHex) ?: MaterialTheme.colorScheme.background,
                        enabled = appearance.mode == ThemeMode.CUSTOM,
                        onClick = { pickerTarget = "background" }
                    )
                    ColorSettingButton(
                        title = "Màu nút",
                        color = colorFromHex(buttonHex) ?: MaterialTheme.colorScheme.primary,
                        onClick = { pickerTarget = "button" }
                    )
                    ColorSettingButton(
                        title = "Màu phụ",
                        color = MaterialTheme.colorScheme.secondary,
                        onClick = { pickerTarget = "secondary" }
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("Tùy chỉnh màu chữ và biểu tượng")
                            Text(
                                "Tắt: tự chọn trắng hoặc đen theo nền.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Switch(
                            checked = appearance.customTextEnabled,
                            onCheckedChange = { enabled ->
                                onAppearanceChange(appearance.copy(customTextEnabled = enabled))
                            }
                        )
                    }
                    if (appearance.customTextEnabled) {
                        ColorSettingButton(
                            title = "Màu chữ và biểu tượng",
                            color = colorFromHex(textHex) ?: MaterialTheme.colorScheme.onSurface,
                            onClick = { pickerTarget = "text" }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf("#0EA5E9", "#15803D", "#C2410C", "#BE123C").forEach { hex ->
                            Surface(
                                modifier = Modifier.weight(1f).height(38.dp).clickable {
                                    buttonHex = hex
                                    onAppearanceChange(appearance.copy(buttonHex = hex))
                                },
                                shape = RoundedCornerShape(12.dp),
                                color = colorFromHex(hex) ?: MaterialTheme.colorScheme.primary,
                                tonalElevation = if (buttonHex.equals(hex, ignoreCase = true)) 3.dp else 0.dp
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    if (buttonHex.equals(hex, ignoreCase = true)) {
                                        Icon(
                                            Icons.Default.Check,
                                            contentDescription = "Màu đang chọn",
                                            tint = MaterialTheme.colorScheme.onPrimary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Backup, contentDescription = null)
                    Text("  Sao lưu kho", style = MaterialTheme.typography.titleMedium)
                }
                Text(
                    "ZIP gồm tên hàng, đơn vị, tồn hiện tại, giá nhập/bán và ảnh. " +
                        "Khi trùng tên, bạn chọn bỏ qua, cập nhật tồn nhưng giữ giá hiện tại, hoặc tạo sản phẩm mới."
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { exportLauncher.launch(FileExportNames.inventory()) },
                        enabled = !working,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Backup, contentDescription = null)
                        Text("  Xuất file")
                    }
                    OutlinedButton(
                        onClick = {
                            scope.launch {
                                working = true
                                try {
                                    val uri = createShareDestination(context, FileExportNames.inventory())
                                    withContext(Dispatchers.IO) { InventoryBackup.write(context, uri, products) }
                                    launchFileShare(context, uri, "application/zip")
                                } catch (failure: Exception) {
                                    onBackupMessage("Không chia sẻ được tệp sao lưu: ${failure.localizedMessage ?: "lỗi tệp"}")
                                } finally { working = false }
                            }
                        },
                        enabled = !working,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null)
                        Text("  Chia sẻ")
                    }
                }
                OutlinedButton(
                    onClick = { importLauncher.launch(arrayOf("application/zip", "application/octet-stream")) },
                    enabled = !working,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Restore, contentDescription = null)
                    Text("  Nhập file")
                }
                if (working) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                }
            }
            pendingImport?.let { imported ->
                InventoryImportDialog(
                    imported = imported,
                    existingProducts = products,
                    onDismiss = {
                        try {
                            InventoryBackup.deleteImportedImages(imported)
                        } catch (failure: IOException) {
                            onBackupMessage(
                                "Không dọn được ảnh tạm: ${failure.localizedMessage ?: "lỗi tệp"}"
                            )
                        }
                        pendingImport = null
                    },
                    onConfirm = { decisions ->
                        onImport(decisions)
                        pendingImport = null
                    }
                )
            }
        }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Sync, contentDescription = null)
                    Text("  Đồng bộ thay đổi $syncWindowDays ngày", style = MaterialTheme.typography.titleMedium)
                }
                Text(
                    "Tệp JSON gồm thay đổi tồn kho, giá bán và đơn bán trong $syncWindowDays ngày gần nhất. " +
                        "Khi nhập, tồn được cộng/trừ tiếp vào lịch sử; thay đổi chỉ áp dụng một lần, " +
                        "còn giá bán được cập nhật theo sản phẩm và đơn vị khớp tên."
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { syncExportLauncher.launch(FileExportNames.sync()) },
                        enabled = !working,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.UploadFile, contentDescription = null)
                        Text("  Xuất file")
                    }
                    OutlinedButton(
                        onClick = onShareSyncFile,
                        enabled = !working,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null)
                        Text("  Chia sẻ")
                    }
                }
                OutlinedButton(
                    onClick = {
                        syncImportLauncher.launch(
                            arrayOf(
                                MovementSync.MIME_TYPE,
                                "application/octet-stream",
                                "*/*"
                            )
                        )
                    },
                    enabled = !working,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Download, contentDescription = null)
                    Text("  Nhập file")
                }
            }
        }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.DeleteForever, contentDescription = null)
                    Text("  Cài đặt nâng cao", style = MaterialTheme.typography.titleMedium)
                }
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Thông báo sản phẩm sắp hết")
                        Text(
                            "Khi tắt, ứng dụng không thêm huy hiệu hay cảnh báo mới",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Switch(
                        checked = lowStockNotificationsEnabled,
                        onCheckedChange = onLowStockNotificationsChange
                    )
                }
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Tự tạo sản phẩm khi nhập tệp đồng bộ")
                        Text(
                            "Bỏ qua bước hỏi khi tệp có sản phẩm/đơn vị chưa tồn tại ở máy này",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Switch(
                        checked = syncAutoCreateMissing,
                        onCheckedChange = onSyncAutoCreateMissingChange
                    )
                }
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = syncWindowDaysInput,
                    onValueChange = { input ->
                        val digits = input.filter(Char::isDigit).take(4)
                        syncWindowDaysInput = digits
                        digits.toIntOrNull()?.takeIf { it in 1..3650 }?.let(onSyncWindowDaysChange)
                    },
                    label = { Text("Phạm vi đồng bộ tệp") },
                    suffix = { Text("ngày") },
                    supportingText = { Text("Đồng bộ ${syncWindowDays} ngày gần nhất; mặc định 30 ngày.") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = archivedRetentionDaysInput,
                    onValueChange = { input ->
                        val digits = input.filter(Char::isDigit).take(4)
                        archivedRetentionDaysInput = digits
                        digits.toIntOrNull()?.takeIf { it in 1..3650 }
                            ?.let(onArchivedRetentionDaysChange)
                    },
                    label = { Text("Thời gian lưu hàng đã ẩn") },
                    suffix = { Text("ngày") },
                    supportingText = {
                        Text("Tự xóa hàng trong mục Ẩn sau $archivedRetentionDays ngày; mặc định 30 ngày.")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { showAdvancedDeleteDialog = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.DeleteForever, contentDescription = null)
                    Text("  Xóa nâng cao")
                }
            }
        }
        }
    }
    if (showNearbyShareDialog) {
        GlassAlertDialog(
            onDismissRequest = { showNearbyShareDialog = false },
            title = { DialogTitleWithClose("Chia sẻ xung quanh") { showNearbyShareDialog = false } },
            text = {
                Text(
                    "Phát sẽ mở bảng chia sẻ Android, trong đó có Quick Share nếu thiết bị hỗ trợ. " +
                        "Nhận mã bằng cách chọn ứng dụng này từ Quick Share hoặc nhập/dán mã. " +
                        "Việc chuyển mã có thể ở gần; đồng bộ dữ liệu kho vẫn cần Internet."
                )
            },
            confirmButton = {
                TextButton(
                    enabled = shareCodeEnabled &&
                        shareCode.isNotBlank() &&
                        shareCode == savedShareCode,
                    onClick = {
                        showNearbyShareDialog = false
                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, "QL-kho share code: $shareCode")
                        }
                        try {
                            context.startActivity(
                                Intent.createChooser(sendIntent, "Phát mã kho")
                            )
                        } catch (error: android.content.ActivityNotFoundException) {
                            onBackupMessage("Không tìm thấy ứng dụng chia sẻ trên thiết bị.")
                        } catch (error: SecurityException) {
                            onBackupMessage("Không thể mở bảng chia sẻ trên thiết bị.")
                        }
                    }
                ) { Text("Phát mã") }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showNearbyShareDialog = false
                        onReceiveNearbyShareCode()
                    }
                ) { Text("Nhận mã") }
            }
        )
    }
    pickerTarget?.let { target ->
        ColorPickerDialog(
            initialHex = when (target) {
                "background" -> backgroundHex
                "button" -> buttonHex
                "secondary" -> secondaryHex
                else -> textHex
            },
            title = when (target) {
                "background" -> "Chọn màu nền"
                "button" -> "Chọn màu nút"
                "secondary" -> "Chọn màu phụ"
                else -> "Chọn màu chữ và biểu tượng"
            },
            onDismiss = { pickerTarget = null },
            onApply = { colorHex ->
                when (target) {
                    "background" -> {
                        backgroundHex = colorHex
                        onAppearanceChange(appearance.copy(mode = ThemeMode.CUSTOM, backgroundHex = colorHex))
                    }
                    "button" -> {
                        buttonHex = colorHex
                        onAppearanceChange(appearance.copy(buttonHex = colorHex))
                    }
                    "secondary" -> {
                        secondaryHex = colorHex
                        onAppearanceChange(appearance.copy(secondaryHex = colorHex))
                    }
                    else -> {
                        textHex = colorHex
                        onAppearanceChange(appearance.copy(textHex = colorHex))
                    }
                }
                pickerTarget = null
            }
        )
    }
    if (showAdvancedDeleteDialog) {
        GlassAlertDialog(
            onDismissRequest = { showAdvancedDeleteDialog = false },
            title = { DialogTitleWithClose("Xóa nâng cao") { showAdvancedDeleteDialog = false } },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Chọn dữ liệu cần xóa trong kho hiện tại:")
                    OutlinedButton(
                        onClick = { showAdvancedDeleteDialog = false; pendingAdvancedDelete = "products" },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Xóa tất cả sản phẩm") }
                    OutlinedButton(
                        onClick = { showAdvancedDeleteDialog = false; pendingAdvancedDelete = "history" },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Xóa tất cả lịch sử") }
                    OutlinedButton(
                        onClick = { showAdvancedDeleteDialog = false; pendingAdvancedDelete = "all" },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Xóa tất cả dữ liệu kho") }
                }
            },
            confirmButton = {
                TextButton(onClick = { showAdvancedDeleteDialog = false }) { Text("Đóng") }
            }
        )
    }
    pendingAdvancedDelete?.let { deleteAction ->
        GlassAlertDialog(
            onDismissRequest = { pendingAdvancedDelete = null },
            title = {
                DialogTitleWithClose(
                    when (deleteAction) {
                        "products" -> "Xóa tất cả sản phẩm?"
                        "history" -> "Xóa tất cả lịch sử?"
                        else -> "Xóa tất cả dữ liệu kho?"
                    }
                ) { pendingAdvancedDelete = null }
            },
            text = {
                Text(
                    when (deleteAction) {
                        "products" -> "Sản phẩm sẽ bị xóa khỏi kho; lịch sử bán hàng và nhập xuất được giữ lại."
                        "history" -> "Lịch sử bán hàng và nhập xuất sẽ bị xóa. Sản phẩm và số lượng tồn hiện tại được giữ lại."
                        else -> "Toàn bộ sản phẩm, tồn kho, lịch sử nhập xuất, đơn bán và dữ liệu kho hiện tại sẽ bị xóa."
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        when (deleteAction) {
                            "products" -> onDeleteAllProducts()
                            "history" -> onClearAllHistory()
                            else -> onClearAllWarehouseData()
                        }
                        pendingAdvancedDelete = null
                    }
                ) { Text("Xóa") }
            },
            dismissButton = {
                TextButton(onClick = { pendingAdvancedDelete = null }) { Text("Hủy") }
            }
        )
    }
}

@Composable
private fun ProductDialog(
    vm: KhoViewModel,
    product: Product?,
    initialImageUri: Uri? = null,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var name by remember(product?.id) { mutableStateOf(product?.name.orEmpty()) }
    var unitType by remember(product?.id) { mutableStateOf(UnitType.PIECE) }
    var openingStock by remember(product?.id) { mutableStateOf("0") }
    var buyPrice by remember(product?.id) { mutableStateOf("0") }
    var sellPrice by remember(product?.id) { mutableStateOf("0") }
    var imagePaths by remember(product?.id) {
        mutableStateOf(
            (listOfNotNull(product?.imagePath) + product?.additionalImagePaths.orEmpty())
                .take(10)
        )
    }
    var error by remember { mutableStateOf<String?>(null) }
    var savingImage by remember { mutableStateOf(false) }
    var cropUri by remember { mutableStateOf<Uri?>(null) }
    var cropBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var pendingImageUris by remember { mutableStateOf<List<Uri>>(emptyList()) }
    var imageSourceSizeBytes by remember { mutableStateOf<Long?>(null) }
    var cameraCaptureFile by remember { mutableStateOf<File?>(null) }
    var cameraCaptureUri by remember { mutableStateOf<Uri?>(null) }
    var createdImagePaths by remember(product?.id) { mutableStateOf(emptyList<String>()) }

    fun openNextQueuedImage() {
        val next = pendingImageUris.firstOrNull() ?: return
        pendingImageUris = pendingImageUris.drop(1)
        cropUri = next
        cropBitmap = null
        imageSourceSizeBytes = queryImageSize(context, next)
    }

    fun cleanupNewImages(retainedPaths: Set<String>) {
        val unusedPaths = createdImagePaths.filterNot { it in retainedPaths }
        try {
            InventoryBackup.deleteImages(unusedPaths)
            createdImagePaths = createdImagePaths.filter { it in retainedPaths }
        } catch (failure: IOException) {
            vm.message = "Không dọn được ảnh chưa lưu: ${failure.localizedMessage ?: "lỗi tệp"}"
        }
    }

    fun dismissProductDialog() {
        cleanupNewImages(emptySet())
        onDismiss()
    }

    fun saveImage(bitmap: Bitmap, onSaved: () -> Unit = {}) {
        val sourceSize = imageSourceSizeBytes
        scope.launch {
            savingImage = true
            try {
                val savedPath = withContext(Dispatchers.IO) {
                    persistProductImage(context, null, bitmap, sourceSize)
                }
                imagePaths = (imagePaths + savedPath).distinct().take(10)
                createdImagePaths = createdImagePaths + savedPath
                error = null
                onSaved()
            } catch (failure: IOException) {
                error = "Không lưu được ảnh: ${failure.localizedMessage ?: "lỗi tệp"}"
            } finally {
                savingImage = false
            }
        }
    }

    fun prepareProductImages(uris: List<Uri>) {
        if (imagePaths.size + uris.size > 10) {
            error = "Mỗi sản phẩm có thể có tối đa 10 ảnh, tính cả ảnh chính."
            return
        }
        pendingImageUris = uris
        openNextQueuedImage()
    }

    LaunchedEffect(initialImageUri) {
        if (initialImageUri != null) {
            cropUri = initialImageUri
            cropBitmap = null
            imageSourceSizeBytes = queryImageSize(context, initialImageUri)
        }
    }

    val cameraPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { captured ->
        val captureFile = cameraCaptureFile
        if (captured && captureFile?.isFile == true) {
            cropUri = cameraCaptureUri
            imageSourceSizeBytes = captureFile.length()
            cropBitmap = null
        } else {
            captureFile?.delete()
            cameraCaptureFile = null
            cameraCaptureUri = null
            if (!captured) error = "Không chụp được ảnh."
        }
    }
    val galleryPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.GetMultipleContents()
    ) { uris ->
        prepareProductImages(uris)
    }
    fun captureImage() {
        if (imagePaths.size >= 10) {
            error = "Mỗi sản phẩm có thể có tối đa 10 ảnh, tính cả ảnh chính."
            return
        }
        try {
            val directory = File(context.cacheDir, "product-captures")
            if (!directory.exists() && !directory.mkdirs()) {
                throw IOException("Không tạo được thư mục ảnh tạm.")
            }
            val file = File.createTempFile("capture_", ".jpg", directory)
            cameraCaptureFile = file
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
            cameraCaptureUri = uri
            cameraPicker.launch(uri)
        } catch (failure: IOException) {
            error = "Không thể mở máy ảnh: ${failure.localizedMessage ?: "lỗi tệp"}"
        } catch (failure: IllegalArgumentException) {
            error = "Không thể tạo địa chỉ ảnh tạm."
        }
    }
    GlassAlertDialog(
        onDismissRequest = { dismissProductDialog() },
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        ),
        title = {
            DialogTitleWithClose(
                if (product == null) "Thêm sản phẩm" else "Sửa sản phẩm",
                { dismissProductDialog() }
            )
        },
        text = {
            Column(
                modifier = Modifier.heightIn(max = 480.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ProductImage(imagePaths.firstOrNull(), Modifier.size(76.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        OutlinedButton(
                            onClick = { galleryPicker.launch("image/*") },
                            enabled = !savingImage && imagePaths.size < 10
                        ) {
                            Icon(Icons.Default.PhotoLibrary, contentDescription = null)
                            Spacer(Modifier.size(8.dp))
                            Text("Chọn ảnh")
                        }
                        OutlinedButton(
                            onClick = { captureImage() },
                            enabled = !savingImage && imagePaths.size < 10
                        ) {
                            Icon(Icons.Default.PhotoCamera, contentDescription = null)
                            Text("Thêm ảnh chụp")
                        }
                    }
                }
                Text("Danh sách ảnh (${imagePaths.size}/10) · nhấn giữ để sắp xếp", style = MaterialTheme.typography.titleSmall)
                if (imagePaths.isNotEmpty()) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(imagePaths, key = { it }) { path ->
                            val index = imagePaths.indexOf(path)
                            ProductImageItem(
                                path = path,
                                index = index,
                                count = imagePaths.size,
                                isMain = index == 0,
                                onMove = { targetIndex ->
                                    val fromIndex = imagePaths.indexOf(path)
                                    if (fromIndex >= 0 && targetIndex in imagePaths.indices) {
                                        val reordered = imagePaths.toMutableList()
                                        val moved = reordered.removeAt(fromIndex)
                                        reordered.add(targetIndex.coerceIn(0, reordered.size), moved)
                                        imagePaths = reordered
                                    }
                                },
                                onDelete = { imagePaths = imagePaths.filterNot { it == path } }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Tên sản phẩm") },
                    singleLine = true
                )
                if (product == null) {
                    Text("Đơn vị quản lý")
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = unitType == UnitType.PIECE,
                            onClick = { unitType = UnitType.PIECE }
                        )
                        Text("Cái")
                        RadioButton(
                            selected = unitType == UnitType.WEIGHT,
                            onClick = { unitType = UnitType.WEIGHT }
                        )
                        Text("Kg")
                    }
                    OutlinedTextField(
                        value = openingStock,
                        onValueChange = { openingStock = it },
                        label = {
                            Text("Tồn đầu kỳ (${if (unitType == UnitType.WEIGHT) "kg" else "cái"})")
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = if (unitType == UnitType.WEIGHT) {
                                KeyboardType.Decimal
                            } else {
                                KeyboardType.Number
                            }
                        )
                    )
                    CurrencyTextField(
                        value = buyPrice,
                        onValueChange = { buyPrice = it },
                        label = "Giá nhập / ${if (unitType == UnitType.WEIGHT) "kg" else "cái"}"
                    )
                    CurrencyTextField(
                        value = sellPrice,
                        onValueChange = { sellPrice = it },
                        label = "Giá bán / ${if (unitType == UnitType.WEIGHT) "kg" else "cái"}"
                    )
                }
                if (savingImage) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp))
                        Text(" Đang lưu ảnh…")
                    }
                }
                error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (savingImage) return@TextButton
                if (product != null) {
                    error = when {
                        name.isBlank() -> "Nhập tên sản phẩm."
                        vm.products.value.any {
                            it.id != product.id &&
                                normalizeProductName(it.name).equals(
                                    normalizeProductName(name),
                                    ignoreCase = true
                                )
                        } -> "Tên này đang được dùng cho sản phẩm khác."
                        else -> null
                    }
                    if (error == null) {
                        cleanupNewImages(imagePaths.toSet())
                        vm.updateProduct(
                            product.id,
                            name,
                            imagePaths.firstOrNull(),
                            imagePaths.drop(1)
                        )
                        onDismiss()
                    }
                } else {
                    val stock = openingStock.toDoubleOrNull()
                    val buy = parseCurrencyInput(buyPrice)
                    val sell = parseCurrencyInput(sellPrice)
                    val duplicate = vm.products.value.firstOrNull {
                        normalizeProductName(it.name).equals(
                            normalizeProductName(name),
                            ignoreCase = true
                        )
                    }
                    error = when {
                        name.isBlank() -> "Nhập tên sản phẩm."
                        stock == null || !stock.isFinite() || stock < 0.0 ->
                            "Tồn đầu kỳ không hợp lệ."
                        unitType == UnitType.PIECE && stock % 1.0 != 0.0 ->
                            "Số lượng Cái phải là số nguyên."
                        buy == null || buy < 0L -> "Giá nhập không hợp lệ."
                        sell == null || sell < 0L -> "Giá bán không hợp lệ."
                        else -> null
                    }
                    if (error == null) {
                        if (duplicate == null) {
                            cleanupNewImages(imagePaths.toSet())
                            vm.saveProduct(
                                name,
                                unitType,
                                openingStock,
                                buyPrice,
                                sellPrice,
                                imagePaths.firstOrNull(),
                                imagePaths.drop(1)
                            )
                        } else {
                            val matchingBranch = duplicate.branches.firstOrNull {
                                it.unitType == unitType
                            }
                            when {
                                matchingBranch == null -> {
                                    error = "Sản phẩm đã có nhưng khác đơn vị. Mở sản phẩm đó để thêm đơn vị."
                                }
                                stock == 0.0 -> {
                                    error = "Sản phẩm đã tồn tại. Không tạo bản trùng."
                                }
                                else -> {
                                    if (
                                        imagePaths.isNotEmpty()
                                    ) {
                                        cleanupNewImages(imagePaths.toSet())
                                        vm.updateProduct(
                                            duplicate.id,
                                            duplicate.name,
                                            imagePaths.firstOrNull() ?: duplicate.imagePath,
                                            (imagePaths.drop(1) + duplicate.additionalImagePaths)
                                                .distinct().take(10)
                                        )
                                    }
                                    vm.mergeDuplicateProduct(
                                        duplicate.name,
                                        matchingBranch.id,
                                        openingStock,
                                        buyPrice
                                    )
                                }
                            }
                        }
                    }
                }
            }) { Text(if (product == null) "Lưu sản phẩm" else "Lưu thay đổi") }
        },
    )
    if (cropUri != null || cropBitmap != null) {
        PhotoCropDialog(
            sourceUri = cropUri,
            sourceBitmap = cropBitmap,
            onDismiss = {
                cropUri = null
                cropBitmap = null
                pendingImageUris = emptyList()
                cameraCaptureFile?.delete()
                cameraCaptureFile = null
                cameraCaptureUri = null
            },
            onCropComplete = { bitmap ->
                cropUri = null
                cropBitmap = null
                saveImage(bitmap) { openNextQueuedImage() }
                cameraCaptureFile?.delete()
                cameraCaptureFile = null
                cameraCaptureUri = null
                imageSourceSizeBytes = null
            },
            onCropError = { message ->
                error = "Không cắt được ảnh: $message"
            }
        )
    }
}

@Composable
private fun ProductImage(path: String?, modifier: Modifier = Modifier) {
    val bitmap = remember(path) { path?.let(::decodeProductThumbnail) }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        if (bitmap != null) {
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = "Ảnh sản phẩm",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            Icon(Icons.Default.Inventory2, contentDescription = null)
        }
    }
}

private fun galleryPermissionNames(): Array<String> = when {
    Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE -> arrayOf(
        Manifest.permission.READ_MEDIA_IMAGES,
        Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED
    )
    Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ->
        arrayOf(Manifest.permission.READ_MEDIA_IMAGES)
    else -> arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
}

private fun hasGalleryPermission(context: Context): Boolean = when {
    Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE ->
        context.checkSelfPermission(Manifest.permission.READ_MEDIA_IMAGES) ==
            PackageManager.PERMISSION_GRANTED ||
            context.checkSelfPermission(Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED) ==
            PackageManager.PERMISSION_GRANTED
    Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ->
        context.checkSelfPermission(Manifest.permission.READ_MEDIA_IMAGES) ==
            PackageManager.PERMISSION_GRANTED
    else -> context.checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) ==
        PackageManager.PERMISSION_GRANTED
}

private suspend fun queryGalleryImages(context: Context): List<GalleryImage> =
    withContext(Dispatchers.IO) {
        val images = mutableListOf<GalleryImage>()
        val collection = MediaStore.Images.Media.EXTERNAL_CONTENT_URI
        val projection = arrayOf(
            MediaStore.Images.Media._ID,
            MediaStore.Images.Media.DISPLAY_NAME,
            MediaStore.Images.Media.DATE_ADDED
        )
        context.contentResolver.query(
            collection,
            projection,
            null,
            null,
            "${MediaStore.Images.Media.DATE_ADDED} DESC"
        )?.use { cursor ->
            val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
            val nameColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DISPLAY_NAME)
            val dateColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATE_ADDED)
            while (cursor.moveToNext()) {
                val id = cursor.getLong(idColumn)
                val name = cursor.getString(nameColumn).orEmpty().ifBlank { "Ảnh" }
                images += GalleryImage(
                    uri = ContentUris.withAppendedId(collection, id),
                    name = name,
                    dateAdded = cursor.getLong(dateColumn)
                )
            }
        } ?: throw IOException("Không truy cập được thư viện ảnh.")
        images
    }

@Composable
private fun AppGalleryPicker(
    onDismiss: () -> Unit,
    onSelect: (Uri) -> Unit
) {
    val context = LocalContext.current
    var images by remember { mutableStateOf<List<GalleryImage>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(Unit) {
        try {
            images = queryGalleryImages(context)
        } catch (failure: SecurityException) {
            error = "Không có quyền xem ảnh. Cho phép quyền ảnh rồi thử lại."
        } catch (failure: IOException) {
            error = failure.localizedMessage ?: "Không tải được thư viện ảnh."
        } finally {
            loading = false
        }
    }
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(0.96f).fillMaxHeight(0.92f),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(Modifier.fillMaxSize().padding(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Chọn ảnh", style = MaterialTheme.typography.titleLarge)
                        Text("${images.size} ảnh · Mới nhất trước")
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Đóng thư viện ảnh")
                    }
                }
                when {
                    loading -> Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator() }
                    error != null -> Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) { Text(error!!, color = MaterialTheme.colorScheme.error) }
                    images.isEmpty() -> Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) { EmptyState("Chưa tìm thấy ảnh trong thư viện trên thiết bị.") }
                    else -> LazyVerticalGrid(
                        columns = GridCells.Fixed(3),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(images, key = { it.uri.toString() }) { image ->
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { onSelect(image.uri) }
                            ) {
                                GalleryThumbnail(image.uri, Modifier.fillMaxSize())
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GalleryThumbnail(uri: Uri, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val bitmap by produceState<Bitmap?>(initialValue = null, uri) {
        value = withContext(Dispatchers.IO) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    context.contentResolver.loadThumbnail(uri, Size(320, 320), null)
                } else {
                    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                    context.contentResolver.openInputStream(uri)?.use {
                        BitmapFactory.decodeStream(it, null, bounds)
                    }
                    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) null
                    else {
                        var sample = 1
                        while (maxOf(bounds.outWidth, bounds.outHeight) / sample > 320) {
                            sample *= 2
                        }
                        context.contentResolver.openInputStream(uri)?.use {
                            BitmapFactory.decodeStream(
                                it,
                                null,
                                BitmapFactory.Options().apply { inSampleSize = sample }
                            )
                        }
                    }
                }
            } catch (_: IOException) {
                null
            } catch (_: SecurityException) {
                null
            }
        }
    }
    if (bitmap == null) {
        Box(modifier.background(MaterialTheme.colorScheme.surfaceVariant))
    } else {
        Image(
            bitmap = bitmap!!.asImageBitmap(),
            contentDescription = "Ảnh trong thư viện",
            modifier = modifier,
            contentScale = ContentScale.Crop
        )
    }
}

private fun decodeProductThumbnail(path: String): Bitmap? {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeFile(path, bounds)
    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
    var sampleSize = 1
    while (maxOf(bounds.outWidth, bounds.outHeight) / sampleSize > 512) {
        sampleSize *= 2
    }
    return BitmapFactory.decodeFile(
        path,
        BitmapFactory.Options().apply { inSampleSize = sampleSize }
    )
}

private const val PRODUCT_IMAGE_MAX_DIMENSION = 1280
private const val PRODUCT_IMAGE_TARGET_BYTES = 280 * 1024
private const val PRODUCT_IMAGE_MAX_BYTES = 560 * 1024
private const val PRODUCT_IMAGE_MIN_QUALITY = 72
private const val PRODUCT_IMAGE_KEEP_BYTES = 220 * 1024

private fun persistProductImage(
    context: Context,
    uri: Uri?,
    bitmap: Bitmap?,
    sourceSizeBytes: Long? = null
): String {
    require((uri == null) != (bitmap == null)) { "Chọn một ảnh để lưu." }
    val imageDirectory = File(context.filesDir, "product-images")
    if (!imageDirectory.exists() && !imageDirectory.mkdirs()) {
        throw IOException("Không tạo được thư mục ảnh.")
    }
    val destination = File(imageDirectory, "${java.util.UUID.randomUUID()}.jpg")
    try {
        if (bitmap == null) {
            val sourceUri = checkNotNull(uri)
            val bounds = readImageBounds(context, sourceUri)
            val inputSize = sourceSizeBytes ?: queryImageSize(context, sourceUri)
            val isJpeg = context.contentResolver.getType(sourceUri)
                ?.equals("image/jpeg", ignoreCase = true) == true
            val withinLimit = bounds != null &&
                maxOf(bounds.first, bounds.second) <= PRODUCT_IMAGE_MAX_DIMENSION
            if (isJpeg && withinLimit && inputSize != null &&
                inputSize <= PRODUCT_IMAGE_KEEP_BYTES
            ) {
                val copied = context.contentResolver.openInputStream(sourceUri)?.use { input ->
                    FileOutputStream(destination).use { output -> input.copyTo(output) }
                    true
                } ?: false
                if (copied && destination.length() > 0L) return destination.absolutePath
            }
        }
        var sourceBitmap = bitmap ?: decodeProductImage(context, checkNotNull(uri))
        try {
            if (maxOf(sourceBitmap.width, sourceBitmap.height) > PRODUCT_IMAGE_MAX_DIMENSION) {
                val scale = PRODUCT_IMAGE_MAX_DIMENSION.toFloat() /
                    maxOf(sourceBitmap.width, sourceBitmap.height)
                val resized = Bitmap.createScaledBitmap(
                    sourceBitmap,
                    (sourceBitmap.width * scale).toInt().coerceAtLeast(1),
                    (sourceBitmap.height * scale).toInt().coerceAtLeast(1),
                    true
                )
                if (resized !== sourceBitmap) sourceBitmap.recycle()
                sourceBitmap = resized
            }
            var quality = 88
            var encoded = encodeJpeg(sourceBitmap, quality)
            while (
                encoded.size > PRODUCT_IMAGE_TARGET_BYTES &&
                quality > PRODUCT_IMAGE_MIN_QUALITY
            ) {
                quality = (quality - 8).coerceAtLeast(PRODUCT_IMAGE_MIN_QUALITY)
                encoded = encodeJpeg(sourceBitmap, quality)
            }
            var shrinkAttempts = 0
            while (encoded.size > PRODUCT_IMAGE_MAX_BYTES && shrinkAttempts < 2) {
                val scaled = Bitmap.createScaledBitmap(
                    sourceBitmap,
                    (sourceBitmap.width * 0.75f).toInt().coerceAtLeast(1),
                    (sourceBitmap.height * 0.75f).toInt().coerceAtLeast(1),
                    true
                )
                if (scaled !== sourceBitmap) sourceBitmap.recycle()
                sourceBitmap = scaled
                encoded = encodeJpeg(sourceBitmap, 84)
                shrinkAttempts++
            }
            FileOutputStream(destination).use { it.write(encoded) }
        } finally {
            sourceBitmap.recycle()
        }
        return destination.absolutePath
    } catch (failure: IOException) {
        destination.delete()
        throw failure
    } catch (failure: SecurityException) {
        destination.delete()
        throw IOException("Không có quyền đọc ảnh đã chọn.", failure)
    }
}

private fun encodeJpeg(bitmap: Bitmap, quality: Int): ByteArray =
    java.io.ByteArrayOutputStream(64 * 1024).use { output ->
        if (!bitmap.compress(Bitmap.CompressFormat.JPEG, quality, output)) {
            throw IOException("Không mã hóa được ảnh.")
        }
        output.toByteArray()
    }

private fun readImageBounds(context: Context, uri: Uri): Pair<Int, Int>? =
    try {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        context.contentResolver.openInputStream(uri)?.use {
            BitmapFactory.decodeStream(it, null, bounds)
        }
        if (bounds.outWidth > 0 && bounds.outHeight > 0) {
            bounds.outWidth to bounds.outHeight
        } else {
            null
        }
    } catch (_: IOException) {
        null
    } catch (_: SecurityException) {
        null
    }

private fun copyQrImageToCropCache(context: Context, source: Uri): File {
    val directory = File(context.cacheDir, "product-captures")
    if (!directory.exists() && !directory.mkdirs()) {
        throw IOException("Không tạo được thư mục ảnh tạm.")
    }
    val temporaryFile = File.createTempFile("qr_crop_", ".jpg", directory)
    try {
        val input = context.contentResolver.openInputStream(source)
            ?: throw IOException("Trình chọn ảnh không mở được tệp đã chọn.")
        input.use { sourceStream ->
            FileOutputStream(temporaryFile).use { destination ->
                sourceStream.copyTo(destination)
            }
        }
        if (temporaryFile.length() == 0L) {
            throw IOException("Ảnh được chọn không có dữ liệu.")
        }
        return temporaryFile
    } catch (failure: SecurityException) {
        temporaryFile.delete()
        throw IOException("Không có quyền đọc ảnh QR đã chọn.", failure)
    } catch (failure: IOException) {
        temporaryFile.delete()
        throw failure
    }
}

private fun queryImageSize(context: Context, uri: Uri): Long? =
    try {
        context.contentResolver.openAssetFileDescriptor(uri, "r")?.use { descriptor ->
            descriptor.length.takeIf { it >= 0L }
        }
    } catch (_: IOException) {
        null
    } catch (_: SecurityException) {
        null
    }

private fun decodeProductImage(context: Context, uri: Uri): Bitmap {
    val resolver = context.contentResolver
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
        ?: throw IOException("Không đọc được ảnh đã chọn.")
    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
        throw IOException("Tệp ảnh không hợp lệ.")
    }
    var sampleSize = 1
    while (maxOf(bounds.outWidth, bounds.outHeight) / sampleSize > 1280) {
        sampleSize *= 2
    }
    val options = BitmapFactory.Options().apply { inSampleSize = sampleSize }
    return resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, options) }
        ?: throw IOException("Không giải mã được ảnh.")
}

@Composable
private fun EmptyState(message: String) {
    GlassCard(Modifier.fillMaxWidth()) { Text(message) }
}

@Composable
private fun CurrencyTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier.fillMaxWidth()
) {
    OutlinedTextField(
        value = value,
        onValueChange = { onValueChange(formatCurrencyInput(it)) },
        modifier = modifier,
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}

private fun money(value: Long): String =
    NumberFormat.getNumberInstance(Locale("vi", "VN")).format(value) + " ₫"

private fun normalizeProductName(name: String): String =
    name.trim().replace(Regex("\\s+"), " ")

private fun quantity(value: Double): String =
    NumberFormat.getNumberInstance(Locale("vi", "VN")).format(value)

private fun quantity(value: Double, unitType: UnitType): String =
    if (unitType == UnitType.WEIGHT && value < 1.0) {
        "${NumberFormat.getNumberInstance(Locale("vi", "VN")).format(value * 1000.0)} g"
    } else {
        "${quantity(value)} ${if (unitType == UnitType.WEIGHT) "kg" else ""}".trim()
    }

private fun isLowStock(branch: UnitBranch): Boolean =
    branch.stock < 0.0 || if (branch.unitType == UnitType.WEIGHT) {
        branch.stock < branch.lowStockThreshold
    } else {
        branch.stock <= branch.lowStockThreshold
    }

private fun dateTime(value: Long): String =
    SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("vi", "VN")).format(Date(value))

private fun orderStatus(value: String): String = when (value) {
    "COMPLETED" -> "Đã thanh toán"
    "PARTIALLY_PAID" -> "Thanh toán một phần"
    "CANCELLED" -> "Đã hủy"
    else -> "Chưa thanh toán"
}

private fun createShareDestination(context: Context, fileName: String): Uri {
    val directory = File(context.cacheDir, "shared-files")
    if (!directory.exists() && !directory.mkdirs()) {
        throw IOException("Không tạo được thư mục chia sẻ tệp.")
    }
    val file = File(directory, fileName)
    if (file.exists() && !file.delete()) throw IOException("Không thể thay tệp chia sẻ cũ.")
    return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
}

private fun launchFileShare(context: Context, uri: Uri, mimeType: String) {
    val send = Intent(Intent.ACTION_SEND).apply {
        type = mimeType
        putExtra(Intent.EXTRA_STREAM, uri)
        clipData = ClipData.newUri(context.contentResolver, "Tệp QL-kho", uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    val chooser = Intent.createChooser(send, "Chia sẻ tệp QL-kho")
    if (context !is Activity) chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(chooser)
}

private fun contentDisplayName(context: Context, uri: Uri): String? =
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
        ?.use { cursor ->
            if (!cursor.moveToFirst()) null
            else cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME).takeIf { it >= 0 } ?: 0)
        }

private fun collectSettingsBackupValues(
    preferences: android.content.SharedPreferences,
    warehousePrefix: String
): Map<String, String> {
    val safeKeys = setOf(
        "theme_mode", "background_hex", "button_hex", "secondary_hex", "text_hex",
        "custom_text_enabled", "bottom_tab_height_dp", "bottom_tab_spacing_dp",
        "glass_effect_enabled", "glass_blur_dp", "glass_alpha",
        "low_stock_notifications_enabled", "sync_window_days",
        LocalStore.ARCHIVED_RETENTION_DAYS_KEY, KhoViewModel.SYNC_AUTO_CREATE_KEY
    )
    val values = safeKeys.mapNotNull { key ->
        preferences.all[key]?.let { value -> key to value.toString() }
    }.toMap().toMutableMap()
    val uiSuffixes = setOf(
        "sort_field", "sort_ascending", "unit_filter", "add_fab_x", "add_fab_y",
        "filter_fab_x", "filter_fab_y", "qr_fab_x", "qr_fab_y"
    )
    uiSuffixes.forEach { suffix ->
        preferences.all["$warehousePrefix$suffix"]?.let { values["ui.$suffix"] = it.toString() }
    }
    return values
}
