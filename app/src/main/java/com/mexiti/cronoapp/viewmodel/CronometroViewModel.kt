package com.mexiti.cronoapp.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mexiti.cronoapp.repository.CronosRepository
import com.mexiti.cronoapp.state.CronoState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
/*
En este viewmodel está el control de ejecución como guardar, pausar, etc.
 */
@HiltViewModel
class CronometroViewModel @Inject constructor(
    private val repository: CronosRepository) :ViewModel()  {

    var state by mutableStateOf(CronoState())
        private set
    var cronoJob by mutableStateOf<Job?>(null)
        private set
    var time by mutableStateOf(0L)
        private set

    fun getCronoById(id:Long){
        viewModelScope.launch(Dispatchers.IO) {
            repository.getCronByID(id).collect{        //usamos el id para no usar el "where" y que se pueda mostrar la info en la pantalla
                    item ->
                if(item !=  null){
                    time = item.crono
                    state = state.copy(title = item.title)
                }else{
                    Log.d("Error","El objeto crono es nulo")
                }

            }
        }
    }

    fun onValue(value:String){
        state = state.copy(title = value)
    }
    fun iniciar(){
        state = state.copy(
            cronometroActivo = true
        )
    }

    fun pausar(){
        state = state.copy(
            cronometroActivo = false,
            showSaveButton = true

        )
    }

    fun detener(){
        cronoJob?.cancel()
        time = 0
        state = state.copy(
            cronometroActivo = false,
            showSaveButton = false,
            showTextField = false
        )
    }

    fun showTextField(){
        state = state.copy(
            showTextField = true
        )
    }
    //el contador, común y corriente
    fun cronos(){
        if(state.cronometroActivo){
            cronoJob?.cancel()
            cronoJob = viewModelScope.launch {
                while (true){
                    delay(50)
                    time += 1
                }
            }
        }else{
            cronoJob?.cancel()
        }
    }


}