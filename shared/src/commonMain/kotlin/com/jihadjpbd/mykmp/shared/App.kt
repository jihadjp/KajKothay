package com.jihadjpbd.mykmp.shared

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.jihadjpbd.mykmp.shared.navigation.AppNavGraph
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun App() {
    KajKothayTheme {
        AppNavGraph()
    }
}

@Preview
@Composable
fun AppPreview() {
    App()
}


