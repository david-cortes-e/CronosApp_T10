package com.mexiti.cronoapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

//hay que agregar esta clase vacía para que pueda hacer la inserción de dependencias
@HiltAndroidApp
class CronosApplication:Application() {
}

