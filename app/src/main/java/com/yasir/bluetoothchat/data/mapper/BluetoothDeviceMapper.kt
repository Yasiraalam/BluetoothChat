package com.yasir.bluetoothchat.data.mapper

import android.bluetooth.BluetoothDevice
import com.yasir.bluetoothchat.domain.chat.BluetoothDeviceDomain

fun BluetoothDevice.toBluetoothDeviceDomain(): BluetoothDeviceDomain {
    return BluetoothDeviceDomain(
        name = name ?: "Unknown",
        address = address
    )
}