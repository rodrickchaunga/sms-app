package com.example.smsapp.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp

/** Text for the items of the 3-dot menus: a little larger than the default (16sp) without touching the app-wide text size. */
@Composable
fun MenuText(text: String) = Text(text, style = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp))
