package com.example.offlinejsonreader

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.offlinejsonreader.data.UsersItemModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import javax.inject.Inject

@HiltViewModel
class UsersViewModel @Inject constructor(
    @ApplicationContext private val appContext: Context
): ViewModel() {
    // user state to be used in UI
    private val _user = MutableStateFlow<List<UsersItemModel>>(emptyList())
    val userState = _user.asStateFlow()

    init {
        loadUsers()
    }

    // load users
   private fun loadUsers(){
        // translate the json to readable
       viewModelScope.launch(Dispatchers.IO) {
           try {
               val json = appContext.loadJsonFromAssets("users.json")
               val usersList=Json.decodeFromString<List<UsersItemModel>>(json)
               _user.value = usersList
           }catch (e:Exception){
               e.printStackTrace()
               _user.value = emptyList()
           }

       }
    }

    fun Context.loadJsonFromAssets(fileName: String): String {
        return assets.open(fileName).bufferedReader().use { it.readText() }
    }

}