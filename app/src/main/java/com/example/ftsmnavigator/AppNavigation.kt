
package com.example.ftsmnavigator

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    // One shared ViewModel for all five screens
    val roomViewModel: RoomViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "map"
    ) {

        // Screen 1: Map
        composable("map") {

            MapScreen(
                savedRooms = roomViewModel.savedRooms,

                onPlacesClick = {
                    navController.navigate("places")
                },

                onRoomSelected = { room ->
                    roomViewModel.selectRoom(room)
                    navController.navigate("details")
                }
            )
        }

        // Screen 2: Places
        composable("places") {

            PlacesScreen(
                savedRooms = roomViewModel.savedRooms,

                onRoomClick = { room ->
                    roomViewModel.selectRoom(room)
                    navController.navigate("details")
                },

                onBackClick = {
                    navController.popBackStack()
                },

                onAddClick = {
                    navController.navigate("add_place")
                },

                onSavedClick = {
                    navController.navigate("saved_places")
                }
            )
        }

        // Screen 3: Room Details
        composable("details") {

            RoomDetailsScreen(
                room = roomViewModel.selectedRoom,

                onBackClick = {
                    navController.popBackStack()
                },

                onMapClick = {
                    navController.navigate("map") {
                        popUpTo("map") {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // Screen 4: Add Place
        composable("add_place") {

            AddPlaceScreen(
                onSaveClick = { newRoom ->

                    // Save new data in ViewModel
                    roomViewModel.addRoom(newRoom)

                    // Navigate to Saved Places
                    navController.navigate("saved_places") {
                        popUpTo("add_place") {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Screen 5: Saved Places
        composable("saved_places") {

            SavedPlacesScreen(
                rooms = roomViewModel.savedRooms,

                onRoomClick = { room ->
                    roomViewModel.selectRoom(room)
                    navController.navigate("details")
                },

                onAddClick = {
                    navController.navigate("add_place")
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
