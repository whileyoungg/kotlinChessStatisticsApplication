package com.example.chesstracker.ui.view


import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.chesstracker.navigation.NavHost

@Composable
fun Footer() {
    val navController = rememberNavController()
    val context = LocalContext.current

    @Composable
    fun Footer() {
        NavigationBar {
            SocialLink("GitHub", "https://github.com/whileyoungg")
            SocialLink("Instagram", "https://www.instagram.com/danyaminajj/")
        }
    }
}

@Composable
fun SocialLink(name: String, url: String) {
    val context = LocalContext.current
    Text(
        text = name,
        modifier = Modifier
            .padding(horizontal = 12.dp)
            .clickable {
                context.startActivity(
                    Intent(Intent.ACTION_VIEW, Uri.parse(url))
                )
            }
    )
}