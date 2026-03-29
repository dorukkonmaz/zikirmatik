package com.zekir.zikirmatik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.zekir.zikirmatik.data.AsmaulHusna
import com.zekir.zikirmatik.ui.screens.NameSelectionScreen
import com.zekir.zikirmatik.ui.screens.ZikirScreen
import com.zekir.zikirmatik.ui.theme.ZikirMatikTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ZikirMatikTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var selectedName by remember { mutableStateOf<AsmaulHusna?>(null) }

                    if (selectedName != null) {
                        ZikirScreen(
                            selectedName = selectedName!!,
                            onBack = { selectedName = null }
                        )
                    } else {
                        NameSelectionScreen(
                            onNameSelected = { name -> selectedName = name }
                        )
                    }
                }
            }
        }
    }
}
