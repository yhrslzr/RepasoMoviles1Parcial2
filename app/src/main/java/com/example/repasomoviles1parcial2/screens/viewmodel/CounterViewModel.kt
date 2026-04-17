package com.example.repasomoviles1parcial2.screens.viewmodel

import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel(){
    private val _counter = mutableIntStateOf(0)
    val counter get() = _counter

    fun increase(){
        _counter.intValue++
    }

    fun reset() {
        _counter.intValue = 0
    }
}