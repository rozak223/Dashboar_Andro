package com.example.dashboard_iot.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dashboard_iot.ui.components.SensorCardItem
import com.example.dashboard_iot.ui.theme.Blue500
import com.example.dashboard_iot.ui.theme.Gray400
import com.example.dashboard_iot.ui.theme.Red500
import com.example.dashboard_iot.ui.theme.Slate900
import com.example.dashboard_iot.viewmodel.SensorViewModel

@Composable
fun DashboardScreen(viewModel: SensorViewModel = viewModel()) {
    val dataSensor by viewModel.sensorData.collectAsState()
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Slate900
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Spacer(modifier = Modifier.height(32.dp))
            Text(text = "Dashboard IoT Pintar", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(40.dp))
            if (dataSensor != null) {
                SensorCardItem("Suhu Udara", "${dataSensor?.temperature} °C", Red500)
                Spacer(modifier = Modifier.height(24.dp))
                SensorCardItem("Kelembaban", "${dataSensor?.humidity} %", Blue500)
                Spacer(modifier = Modifier.height(32.dp))
                Text(text = "Update: ${dataSensor?.createdAt}", fontSize = 12.sp, color = Gray400)
            } else {
                CircularProgressIndicator(color = Color.White)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Menghubungkan ke Server...", color = Gray400)
            }
        }
    }
}
