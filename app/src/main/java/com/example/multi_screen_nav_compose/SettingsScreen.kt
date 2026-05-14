package com.example.multi_screen_nav_compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.multi_screen_nav_compose.ui.theme.AppBackground
import com.example.multi_screen_nav_compose.ui.theme.CardSurface
import com.example.multi_screen_nav_compose.ui.theme.Divider
import com.example.multi_screen_nav_compose.ui.theme.SettingsEnd
import com.example.multi_screen_nav_compose.ui.theme.SettingsStart
import com.example.multi_screen_nav_compose.ui.theme.TextSecondary

@Composable
fun SettingsScreen(navController: NavController) {
    var engineerName by remember { mutableStateOf("Ing. David Pimentel") }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var darkModeEnabled by remember { mutableStateOf(false) }
    var analyticsEnabled by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize()) {
        // ── Hero ──────────────────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Brush.linearGradient(colors = listOf(SettingsStart, SettingsEnd))),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Settings,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(38.dp)
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text("Configuración", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Personaliza tu experiencia", color = Color.White.copy(alpha = 0.75f), fontSize = 14.sp)
            }
        }

        // ── Content ───────────────────────────────────────────────────────────
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = (-20).dp),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            color = AppBackground
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Developer card
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardSurface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                        Text(
                            text = "DESARROLLADOR",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextSecondary,
                            letterSpacing = 1.sp
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(
                            value = engineerName,
                            onValueChange = { engineerName = it },
                            label = { Text("Nombre del Ingeniero") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = SettingsStart,
                                focusedLabelColor = SettingsStart
                            )
                        )
                    }
                }

                // Preferences card
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardSurface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "PREFERENCIAS",
                            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 4.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextSecondary,
                            letterSpacing = 1.sp
                        )
                        SettingsToggleItem(
                            label = "Notificaciones",
                            description = "Recibir alertas de la app",
                            checked = notificationsEnabled,
                            onCheckedChange = { notificationsEnabled = it },
                            accentColor = SettingsStart
                        )
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Divider)
                        SettingsToggleItem(
                            label = "Modo Oscuro",
                            description = "Cambiar tema de la app",
                            checked = darkModeEnabled,
                            onCheckedChange = { darkModeEnabled = it },
                            accentColor = SettingsStart
                        )
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Divider)
                        SettingsToggleItem(
                            label = "Analíticas",
                            description = "Compartir datos de uso",
                            checked = analyticsEnabled,
                            onCheckedChange = { analyticsEnabled = it },
                            accentColor = SettingsStart
                        )
                    }
                }

                Spacer(Modifier.height(4.dp))

                Button(
                    onClick = { navController.navigate(Screen.Profile.route) },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SettingsStart)
                ) {
                    Text("Super Botón", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                }

                Text(
                    text = "Navega a Perfil →",
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
private fun SettingsToggleItem(
    label: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    accentColor: Color
) {
    ListItem(
        headlineContent = { Text(label, fontSize = 15.sp, fontWeight = FontWeight.Medium) },
        supportingContent = { Text(description, fontSize = 13.sp) },
        trailingContent = {
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(checkedTrackColor = accentColor)
            )
        },
        colors = ListItemDefaults.colors(containerColor = Color.Transparent)
    )
}
