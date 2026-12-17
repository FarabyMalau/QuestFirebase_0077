package com.example.questfirebase_0077.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.questfirebase_0077.modeldata.Siswa
import com.example.questfirebase_0077.repositori.RepositorySiswa
import com.example.questfirebase_0077.view.route.DestinasiDetail
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface DetailUiState {
    data class Success(val siswa: Siswa) : DetailUiState
    object Error : DetailUiState
    object Loading : DetailUiState
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    val idSiswa: Long = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var detailUiState: DetailUiState by mutableStateOf(DetailUiState.Loading)
        private set

    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelScope.launch {
            detailUiState = DetailUiState.Loading
            detailUiState = try {
                val siswa = repositorySiswa.getSatuSiswa(idSiswa)
                if (siswa != null) {
                    DetailUiState.Success(siswa)
                } else {
                    DetailUiState.Error
                }
            } catch (e: IOException) {
                DetailUiState.Error
            } catch (e: Exception) {
                DetailUiState.Error
            }
        }
    }

    suspend fun hapusSatuSiswa() {
        repositorySiswa.hapusSatuSiswa(idSiswa)
    }
}