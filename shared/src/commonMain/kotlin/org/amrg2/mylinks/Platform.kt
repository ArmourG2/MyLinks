package org.amrg2.mylinks

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform