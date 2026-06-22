package com.litecashtop.shizuku

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.litecashtop.shizuku.ShizukuManager.disableAnimations
import com.litecashtop.shizuku.ShizukuManager.getPerm
import com.litecashtop.shizuku.ShizukuManager.getAnimationScales
import com.litecashtop.shizuku.ShizukuManager.getUid
import com.litecashtop.shizuku.ShizukuManager.hasPermission
import com.litecashtop.shizuku.ShizukuManager.restoreAnimations
import com.litecashtop.shizuku.ShizukuManager.shizukuIsActive
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ShizukuViewModel: ViewModel() {

    private val _state = MutableStateFlow(ShizukuScreenState())
    val state = _state.asStateFlow()


    fun onIntent(intent: ShizukuIntent){
        when(intent){
            is ShizukuIntent.checkActive -> checkActive()
            is ShizukuIntent.askPermission -> askPerm()
            is ShizukuIntent.disableAnimations -> disableAnim()
            is ShizukuIntent.restoreAnimations -> restoreAnim()
            is ShizukuIntent.checkAnimations -> checkAnim()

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

    private fun disableAnim(){
        viewModelScope.launch(Dispatchers.IO) {
            updateAnimationScales(disableAnimations())
        }
    }

    private fun restoreAnim(){
        viewModelScope.launch(Dispatchers.IO) {
            updateAnimationScales(restoreAnimations())
        }
    }

    private fun checkAnim(){
        viewModelScope.launch(Dispatchers.IO) {
            updateAnimationScales(getAnimationScales())
        }
    }

    private fun updateAnimationScales(scales: AnimationScales){
        _state.update { it.copy(
            isActiviveShiz = shizukuIsActive(),
            hasPerm = hasPermission(),
            uid = getUid(),
            windowScale = scales.windowScale,
            transitionScale = scales.transitionScale,
            animatorScale = scales.animatorScale,
        )}
    }



}
