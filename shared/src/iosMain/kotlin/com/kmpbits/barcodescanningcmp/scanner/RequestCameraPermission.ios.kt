package com.kmpbits.barcodescanningcmp.scanner

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

// On iOS, the system automatically shows the camera permission dialog when
// AVCaptureDeviceInput is first created. We call onGranted() eagerly here
// to show the scanner UI; the OS will block camera access if denied.
@Composable
actual fun RequestCameraPermission(
    onGranted: () -> Unit,
    onDenied: () -> Unit
) {
    LaunchedEffect(Unit) { onGranted() }
}
