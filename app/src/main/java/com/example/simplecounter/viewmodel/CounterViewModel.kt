package com.example.simplecounter.viewmodel

import androidx.lifecycle.ViewModel
import com.example.simplecounter.model.CounterAction
import com.example.simplecounter.model.CounterState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel : ViewModel() {
    private val _state = MutableStateFlow(CounterState())
    val state: StateFlow<CounterState> = _state.asStateFlow()

    fun increment() {
        _state.update {
            it.copy(count = it.count + 1, lastAction = CounterAction.INCREMENT)
        }
    }

    fun decrement() {
        _state.update {
            it.copy(count = it.count - 1, lastAction = CounterAction.DECREMENT)
        }
    }

    fun reset() {
        _state.update {
            CounterState(count = 0, lastAction = CounterAction.RESET)
        }
    }
}
