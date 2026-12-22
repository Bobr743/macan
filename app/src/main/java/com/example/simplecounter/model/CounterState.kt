package com.example.simplecounter.model

enum class CounterAction {
    NONE,
    INCREMENT,
    DECREMENT,
    RESET
}

data class CounterState(
    val count: Int = 0,
    val lastAction: CounterAction = CounterAction.NONE
)
