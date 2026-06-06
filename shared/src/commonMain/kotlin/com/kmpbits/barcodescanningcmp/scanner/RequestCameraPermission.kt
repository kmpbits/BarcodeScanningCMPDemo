package com.kmpbits.barcodescanningcmp.scanner

import androidx.compose.runtime.Composable

@Composable
expect fun RequestCameraPermission(
    onGranted: () -> Unit,
    onDenied: () -> Unit
)
