package com.litecashtop.shizuku

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Greeting(

            )
        }
    }
}

@Composable
fun Greeting() {
    val vm: ShizukuViewModel = viewModel()
    val state by vm.state.collectAsStateWithLifecycle()
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally){
        Text("Shizuku: запущен? ${state.isActiviveShiz}")
        Text("Разрешение: выдано? ${state.hasPerm}")
        Text("UID сервиса: ${state.uid}")
        Text("Текущие параметры:")
        Text("window_animation_scale: ${state.windowScale}")
        Text("transition_animation_scale: ${state.transitionScale}")
        Text("animator_duration_scale: ${state.animatorScale}")

        Button(
            onClick = {vm.onIntent(ShizukuIntent.checkActive )}
        ){
            Text("Проверить подключение")
        }
        Button(
            enabled = state.isActiviveShiz,
            onClick = {vm.onIntent(ShizukuIntent.askPermission )}
        ){
            Text("Спросить разрешение")
        }
        Button(
            enabled = state.isActiviveShiz && state.hasPerm,
            onClick = {vm.onIntent(ShizukuIntent.disableAnimations )}
        ){
            Text("Выключить анимации")
        }
        Button(
            enabled = state.isActiviveShiz && state.hasPerm,
            onClick = {vm.onIntent(ShizukuIntent.restoreAnimations )}
        ){
            Text("Восстановить анимации")
        }
        Button(
            enabled = state.isActiviveShiz && state.hasPerm,
            onClick = {vm.onIntent(ShizukuIntent.checkAnimations )}
        ){
            Text("Проверить текущие значения")
        }


    }
}
