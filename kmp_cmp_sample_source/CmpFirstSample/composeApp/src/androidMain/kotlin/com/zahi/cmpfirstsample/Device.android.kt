package com.zahi.cmpfirstsample

import android.os.Build

actual fun getDeviceInfo(): String {
    return "${Build.MANUFACTURER} ${Build.MODEL}"
}