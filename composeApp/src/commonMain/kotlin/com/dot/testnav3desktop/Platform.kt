package com.dot.testnav3desktop

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform