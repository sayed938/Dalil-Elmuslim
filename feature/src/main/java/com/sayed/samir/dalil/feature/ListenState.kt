package com.sayed.samir.dalil.feature

sealed class ListenState {
    object Start: ListenState()
    object Play: ListenState()
    object Resume: ListenState()
    object Pause: ListenState()
    object Stop: ListenState()
}