package com.litecashtop.shizuku

data class ShizukuScreenState(
    val isActiviveShiz: Boolean = false,
    val hasPerm: Boolean = false,
    val uid: String = "",
    val windowScale: String = "",
    val transitionScale: String = "",
    val animatorScale: String = "",
)
