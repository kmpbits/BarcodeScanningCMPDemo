package com.kmpbits.barcodescanningcmp.scanner

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView

@Composable
actual fun BarcodeScanner(
    onBarcodeDetected: (String) -> Unit,
    modifier: Modifier
) {
    UIKitView(
        modifier = modifier,
        factory = { BarcodeScannerView(onBarcodeDetected) }
    )
}
