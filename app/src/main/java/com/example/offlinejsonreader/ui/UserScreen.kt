package com.example.offlinejsonreader.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.offlinejsonreader.data.UsersItemModel

@Composable
fun UserScreen(
    users: List<UsersItemModel>,
){
    Column(
        modifier = Modifier.fillMaxSize().padding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //AnimatedUserTextScreen()
        Text("All users", fontSize = 40.sp, modifier = Modifier.padding(16.dp))
        LazyColumn(
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            items(users){item->
                Text("${item.id} - ${item.name}", fontSize = 30.sp)
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun UserScreenPreview(){
    UserScreen(
        users = Users.usersList
    )
}

object Users{
     val usersList= listOf(
        UsersItemModel(1, "Jason"),
        UsersItemModel(2, "Emily"),
        UsersItemModel(3, "David"),
        UsersItemModel(4, "Sarah"),
        UsersItemModel(5, "Michael"),
        UsersItemModel(6, "Jessica"),
        UsersItemModel(7, "Andrew"),
        UsersItemModel(8, "Olivia"),
        UsersItemModel(9, "Robert"),
        UsersItemModel(10, "Megan"),
        UsersItemModel(11, "Daniel"),
        UsersItemModel(12, "Chloe"),
        UsersItemModel(13, "James"),
        UsersItemModel(15, "Joseph")
    )

}