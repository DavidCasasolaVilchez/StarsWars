package com.example.starswars.ui.base.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.starswars.R
import com.example.starswars.data.model.Action

import com.example.starswars.ui.base.composables.base_drawer.BaseDrawerItem
import com.example.starswars.ui.base.composables.base_drawer.BaseDrawerState
import com.example.starswars.ui.base.composables.base_top_app_bar.BaseTopAppBarState
import com.example.starswars.ui.home.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutUsScreen(
    navController: NavController,
    onConfigureTopBar: (BaseTopAppBarState) -> Unit,
    onConfigureDrawer: (BaseDrawerState) -> Unit,
    onUpAction: () -> Unit
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        onConfigureTopBar(
            BaseTopAppBarState(
                title = "About Us",
                iconUpAction = Icons.Default.ArrowBackIosNew,
                upAction = { onUpAction() },
                actions = listOf(
                    Action.ActionImageVector(
                        name = "Refresh",
                        icon = Icons.Default.Refresh,
                        contentDescription = "Boton Refrescar",
                        onClick = { navController.navigate(Routes.LIST) },
                        isVisible = true
                    )
                )
            )
        )

        onConfigureDrawer(
            BaseDrawerState(
                listScreens = listOf(
                    BaseDrawerItem(
                        title = "People List",
                        icon = Icons.Default.People,
                        onClick = { navController.navigate(Routes.LIST) }
                    )
                )
            )
        )

    }

    Scaffold() { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(24.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Nombre Desarrollador
            Text(
                text = stringResource(R.string.nombreDesarrollador),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.image_aboutus),
                    contentDescription = "Imagen de About Us",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(10.dp)
                        .height(100.dp)
                        .width(100.dp)
                        .clip(CircleShape)
                )

                // Edad y Ocupación
                Text(
                    text = stringResource(R.string.edadOcupacion),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Instagram
            SocialMediaButton(
                text = "Instagram",
                color = Color(0xFFE4405F),
                icon = Icons.Default.AccountCircle,
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/davidcv_25/"))
                    context.startActivity(intent)
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // GitHub
            SocialMediaButton(
                text = "GitHub",
                color = Color(0xFF24292e),
                icon = Icons.Default.Code,
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/DavidCV25/"))
                    context.startActivity(intent)
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // WhatsApp
            SocialMediaButton(
                text = "WhatsApp",
                color = Color(0xFF25D366),
                icon = Icons.Default.Message,
                onClick = {
                    val phoneNumber = "+34658253125" // Reemplaza con tu número
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/$phoneNumber"))
                    context.startActivity(intent)
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // LinkedIn
            SocialMediaButton(
                text = "LinkedIn",
                color = Color(0xFF0077B5),
                icon = Icons.Default.Work,
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.linkedin.com/in/david-casasola-vílchez-b38114388/"))
                    context.startActivity(intent)
                }
            )

            // Footer
            Text(
                text = "© 2026 Casasola SL",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun SocialMediaButton(
    text: String,
    color: Color,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color
        )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = text,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Preview (
    name = "AboutUs Screen",
    fontScale = 1.2f,
    showBackground = true
)
@Composable
fun PreviewAboutUsScreen() {
    AboutUsScreen(
        navController = NavController(context = LocalContext.current),
        onConfigureTopBar = {},
        onConfigureDrawer = {},
        onUpAction = {}
    )
}