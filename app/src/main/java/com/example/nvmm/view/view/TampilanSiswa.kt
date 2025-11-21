package com.example.nvmm.view.view

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier


fun FormSiswa(
    //edit 1 : parameter pilihanJK dan onSubmitButtonClicked
    pilihanJK: List<String> ,
    onSubmitButtonClicked: (MutableList<String>) -> Unit,
    modifer: Modifier = Modifier
){
    //edit 2 : tambahkan 4 variable dibwah ini
    var txtNama by rememberSaveable { mutableStateOf("")}
    var txtAlamat by remember { mutableStateOf("")}
    var txtGender by remember { mutableStateOf("")}
    val listdata: MutableList<String> = mutableListOf(txtNama,txtGender,txtAlamat)

    Scaffold(modifier =
            
    )

}