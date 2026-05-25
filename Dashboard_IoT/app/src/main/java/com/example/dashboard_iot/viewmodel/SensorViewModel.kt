package com.example.dashboard_iot.viewmodel

import com.example.dashboard_iot.network.NetworkConfig

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dashboard_iot.model.SensorData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
class SensorViewModel : ViewModel() {
    private val _sensorData = MutableStateFlow<SensorData?>(null)
    val sensorData: StateFlow<SensorData?> = _sensorData
    init {
        startPolling()
    }
    private fun startPolling() {
        viewModelScope.launch {
            while (true) {
                try
                {
                    val response =
                    NetworkConfig.getService().getSensorData()
                    _sensorData.value = response
                }
                catch (e: Exception) {
                    e.printStackTrace()
                }
                delay(2000)
            }
        }
    }
}