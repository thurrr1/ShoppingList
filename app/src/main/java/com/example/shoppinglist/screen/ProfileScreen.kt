package com.example.shoppinglist.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R // Make sure to create a placeholder drawable for your photo

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(top = 56.dp), // Adjust for TopAppBar/Scaffold padding
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //         // You should have a drawable resource named 'placeholder_photo' or similar
        Image(
            painter = painterResource(id = R.drawable.win_20251001_15_04_46_pro),
            contentDescription = "Foto Diri",
            modifier = Modifier
                .size(150.dp)
                .padding(bottom = 16.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                ProfileDataRow(label = "Nama", value = "Fathurrahman Kamil") // Example data
                ProfileDataRow(label = "NIM", value = "2311522027") // Example data
                ProfileDataRow(label = "Hobi", value = "Menggambar, Ngoding") // Example data
                ProfileDataRow(label = "TTL", value = "Padang Panjang, 4 September 2004") // Example data
                ProfileDataRow(label = "Peminatan", value = "Mobile Programming") // Example data
            }
        }
    }
}

@Composable
fun ProfileDataRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(
            text = "$label:",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(120.dp)
        )
        Text(text = value)
    }
}