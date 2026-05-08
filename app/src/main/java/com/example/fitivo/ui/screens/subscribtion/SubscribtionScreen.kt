package com.example.fitivo.ui.screens.subscribtion

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.fitivo.ui.theme.FitIvoTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionScreen(navController: NavController) {
    val context = LocalContext.current
    var selectedMethod by remember { mutableStateOf("MPESA") }
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("UPGRADE TO PREMIUM", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, letterSpacing = 2.sp)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.primary)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(scrollState)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(48.dp))
                    .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f), RoundedCornerShape(48.dp))
                    .padding(32.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "FITIVO PREMIUM",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black),
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "KSH 999",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                            color = if (selectedMethod == "MPESA") MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.5f)
                        )
                        Text(
                            " / ",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                            color = Color.White.copy(alpha = 0.5f)
                        )
                        Text(
                            "$9.99 USD",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                            color = if (selectedMethod != "MPESA") MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.5f)
                        )
                    }
                    Text(
                        "PER MONTH",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
                        color = Color.White.copy(alpha = 0.5f)
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Text("• UNLIMITED AI COACHING\n• PERSONALIZED WORKOUT PLANS\n• ADVANCED PROGRESS TRACKING", 
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                "SELECT PAYMENT METHOD",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(12.dp))

            PaymentMethodCard(
                title = "M-PESA",
                subtitle = "Pay via M-Pesa (KSH 999)",
                icon = Icons.Default.PhoneAndroid,
                isSelected = selectedMethod == "MPESA",
                onClick = { selectedMethod = "MPESA" }
            )

            PaymentMethodCard(
                title = "PAYPAL",
                subtitle = "International Payment ($9.99 USD)",
                icon = Icons.Default.AccountBalanceWallet,
                isSelected = selectedMethod == "PAYPAL",
                onClick = { selectedMethod = "PAYPAL" }
            )

            PaymentMethodCard(
                title = "STRIPE / CARD",
                subtitle = "Credit/Debit Card ($9.99 USD)",
                icon = Icons.Default.CreditCard,
                isSelected = selectedMethod == "STRIPE",
                onClick = { selectedMethod = "STRIPE" }
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { 
                    when (selectedMethod) {
                        "MPESA" -> {
                            // Logic for M-Pesa STK Push to +254748158979
                        }
                        "PAYPAL" -> {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.paypal.com/cgi-bin/webscr?cmd=_xclick&business=manuchoholic@gmail.com&item_name=FitIvo%20Premium&amount=9.99&currency_code=USD"))
                            context.startActivity(intent)
                        }
                        "STRIPE" -> {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://buy.stripe.com/test_fivo_premium")) 
                            context.startActivity(intent)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(32.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.Black
                )
            ) {
                Text(
                    when (selectedMethod) {
                        "MPESA" -> "PAY KSH 999 VIA M-PESA"
                        "PAYPAL" -> "PAY $9.99 USD VIA PAYPAL"
                        "STRIPE" -> "PAY $9.99 USD VIA STRIPE"
                        else -> "CONTINUE TO PAYMENT"
                    },
                    fontWeight = FontWeight.Black, 
                    fontSize = 16.sp, 
                    letterSpacing = 1.sp
                )
            }
        }
    }
}

@Composable
fun PaymentMethodCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(
                if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) 
                else MaterialTheme.colorScheme.surface, 
                RoundedCornerShape(32.dp)
            )
            .border(
                1.dp, 
                if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f), 
                RoundedCornerShape(32.dp)
            )
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                icon, 
                contentDescription = null, 
                tint = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    title, 
                    fontWeight = FontWeight.Black, 
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (isSelected) MaterialTheme.colorScheme.primary else Color.White
                )
                Text(
                    subtitle, 
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            RadioButton(
                selected = isSelected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun SubscriptionScreenPreview() {
    FitIvoTheme {
        SubscriptionScreen(rememberNavController())
    }
}
