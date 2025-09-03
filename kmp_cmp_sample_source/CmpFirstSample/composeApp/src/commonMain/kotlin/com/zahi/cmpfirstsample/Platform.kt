package com.zahi.cmpfirstsample

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform