package com.example.shopinglist.ui.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.shopinglist.R

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.elevatedCardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Foto diri
                Image(
                    painter = painterResource(id = R.drawable.my_photo), // letakkan gambar di res/drawable/
                    contentDescription = "Foto diri",
                    modifier = Modifier
                        .size(128.dp)
                        .clip(CircleShape)
                )

                Spacer(Modifier.height(16.dp))

                // Data diri
                Text("Ririn Fauzia Rahma", style = MaterialTheme.typography.titleLarge)
                Text("NIM: 2311522040", style = MaterialTheme.typography.bodyMedium)
                Text("Hobi: Nonton film & Menulis", style = MaterialTheme.typography.bodyMedium)
                Text("TTL: Sungai Puar, 13 September 2004", style = MaterialTheme.typography.bodyMedium)
                Text("Peminatan: Data Analytics", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
