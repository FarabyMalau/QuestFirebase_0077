package com.example.questfirebase_0077.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.questfirebase_0077.modeldata.DetailSiswa
import com.example.questfirebase_0077.modeldata.UIStateSiswa
import com.example.questfirebase_0077.modeldata.toDataSiswa
import com.example.questfirebase_0077.modeldata.toUiStateSiswa
import com.example.questfirebase_0077.repositori.RepositorySiswa
import com.example.questfirebase_0077.view.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    val idSiswa: Long = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    init {
        viewModelScope.launch {
            val siswa = repositorySiswa.getSatuSiswa(idSiswa)
            if (siswa != null) {
                uiStateSiswa = siswa.toUiStateSiswa(isEntryValid = true)
            }
        }
    }

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    suspend fun editSatuSiswa() {
        if (validasiInput()) {
            repositorySiswa.editSatuSiswa(idSiswa, uiStateSiswa.detailSiswa.toDataSiswa())
        }
    }
}