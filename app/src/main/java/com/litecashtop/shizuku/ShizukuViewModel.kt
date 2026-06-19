package com.litecashtop.shizuku

import androidx.lifecycle.ViewModel
import com.litecashtop.shizuku.ShizukuManager.getPerm
import com.litecashtop.shizuku.ShizukuManager.getUid
import com.litecashtop.shizuku.ShizukuManager.hasPermission
import com.litecashtop.shizuku.ShizukuManager.shizukuIsActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ShizukuViewModel: ViewModel() {

    private val _state = MutableStateFlow(ShizukuScreenState())
    val state = _state.asStateFlow()


    fun onIntent(intent: ShizukuIntent){
        when(intent){
            is ShizukuIntent.checkActive -> checkActive()
            is ShizukuIntent.askPermission -> askPerm()

        }
    }

    private fun checkActive(){
        _state.update { it.copy(isActiviveShiz = shizukuIsActive(),
            hasPerm = hasPermission(), uid = getUid())}
    }
    private fun askPerm(){
        getPerm()
        _state.update { it.copy(isActiviveShiz = shizukuIsActive(),
            hasPerm = hasPermission(), uid = getUid())}
    }



}