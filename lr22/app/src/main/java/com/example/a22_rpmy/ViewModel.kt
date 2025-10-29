package com.example.a22_rpmy

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

object OrderViewModel : ViewModel() {
    var isHot: MutableState<Boolean> = mutableStateOf(true)
        private set

    var needMilk: MutableState<Boolean> = mutableStateOf(false)
        private set

    var needCream: MutableState<Boolean> = mutableStateOf(false)
        private set

    var needSugar: MutableState<Boolean> = mutableStateOf(false)
        private set

    var needSyrup: MutableState<Boolean> = mutableStateOf(false)
        private set

    var isPickUp: MutableState<Boolean> = mutableStateOf(true)
        private set

    fun setTemperature(hot: Boolean) {
        isHot.value = hot
    }

    fun toggleMilk() {
        needMilk.value = !needMilk.value
    }

    fun toggleCream() {
        needCream.value = !needCream.value
    }

    fun toggleSugar() {
        needSugar.value = !needSugar.value
    }

    fun toggleSyrup() {
        needSyrup.value = !needSyrup.value
    }

    fun setPickUp(pickUp: Boolean) {
        isPickUp.value = pickUp
    }
}