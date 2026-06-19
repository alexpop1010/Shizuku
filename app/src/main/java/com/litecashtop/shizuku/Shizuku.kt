package com.litecashtop.shizuku

import android.content.pm.PackageManager
import rikka.shizuku.Shizuku

object ShizukuManager{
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
}