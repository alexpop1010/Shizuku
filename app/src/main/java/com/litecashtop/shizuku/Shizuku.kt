package com.litecashtop.shizuku

import android.content.pm.PackageManager
import rikka.shizuku.Shizuku

object ShizukuManager{
    private val animationSettings = listOf(
        "window_animation_scale",
        "transition_animation_scale",
        "animator_duration_scale",
    )

    fun shizukuIsActive(): Boolean{
        val running = Shizuku.pingBinder()
        return running
    }

    fun hasPermission(): Boolean{
        if (!shizukuIsActive()){
            return false
        }
        val perm = Shizuku.checkSelfPermission()
        if (perm == PackageManager.PERMISSION_GRANTED){
            return true
        }else{
            return false
        }

    }
    fun getPerm(){
        Shizuku.requestPermission(1000)

    }
    fun getUid(): String{
        return try{
            Shizuku.getUid().toString()
        }catch(e: Exception){
            ""
        }
    }

    fun disableAnimations(): AnimationScales{
        setAnimations("0")
        return getAnimationScales()
    }

    fun restoreAnimations(): AnimationScales{
        setAnimations("1")
        return getAnimationScales()
    }

    fun getAnimationScales(): AnimationScales{
        return AnimationScales(
            windowScale = getGlobalSetting(animationSettings[0]),
            transitionScale = getGlobalSetting(animationSettings[1]),
            animatorScale = getGlobalSetting(animationSettings[2]),
        )
    }

    private fun setAnimations(value: String){
        animationSettings.forEach { key ->
            runShellCommand("settings put global $key $value")
        }
    }

    private fun getGlobalSetting(key: String): String{
        return runShellCommand("settings get global $key").ifBlank { "unknown" }
    }

    private fun runShellCommand(command: String): String{
        return try{
            val process = Shizuku.newProcess(arrayOf("sh", "-c", command), null, null)
            val output = process.inputStream.bufferedReader().readText().trim()
            val error = process.errorStream.bufferedReader().readText().trim()
            process.waitFor()
            output.ifBlank { error }
        }catch(e: Exception){
            e.message ?: ""
        }
    }
}

