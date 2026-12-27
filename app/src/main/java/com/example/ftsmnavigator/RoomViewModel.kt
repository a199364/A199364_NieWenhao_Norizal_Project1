
package com.example.ftsmnavigator

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf

class RoomViewModel : ViewModel() {

    // Lab 4: Currently selected room
    var selectedRoom by mutableStateOf<Room?>(null)
        private set

    // Project 1: List of rooms added by the user
    val savedRooms = mutableStateListOf<Room>()

    // Select a room for the Details Screen
    fun selectRoom(room: Room) {
        selectedRoom = room
    }

    // Clear the current selection
    fun clearSelection() {
        selectedRoom = null
    }

    // Add a new room to the shared list
    fun addRoom(room: Room) {
        savedRooms.add(room)
    }
}
