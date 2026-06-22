package com.litecashtop.shizuku

interface ShizukuIntent {
    data object checkActive: ShizukuIntent
    data object askPermission: ShizukuIntent
    data object disableAnimations: ShizukuIntent
    data object restoreAnimations: ShizukuIntent
    data object checkAnimations: ShizukuIntent



}
