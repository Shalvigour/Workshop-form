package com.example.projectca2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.graphics.Color
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavController
import androidx.compose.ui.unit.*
import androidx.navigation.compose.composable
import androidx.compose.foundation.layout.*
import androidx.navigation.compose.NavHost
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.projectca2.ui.theme.ProjectCA2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectCA2Theme {
                navbar()
            }
        }
    }
}

@Composable
fun navbar(){
    var navcontroller = rememberNavController()

    NavHost(
        navController = navcontroller,
        startDestination = "home"
    ){
        composable("home"){
            HomeScreen(navcontroller)
        }
        composable("screen1/{title}/{id}/{session}",
            arguments = listOf(
                navArgument("title"){type = NavType.StringType},
                        navArgument("id"){type = NavType.StringType},
                        navArgument("session"){type = NavType.StringType}
            )){
                backStackEntry ->
            var title = backStackEntry.arguments?.getString("title")?:""
            var id = backStackEntry.arguments?.getString("id")?:""
            var session = backStackEntry.arguments?.getString("session")?:""
            screen1(title,id,session,navcontroller)
        }
        composable("screen2"){
            screen2(navcontroller)
        }
    }
}

@Composable
fun HomeScreen(navcontroller : NavController){

    var title by remember{mutableStateOf("")}
    var id by remember{mutableStateOf("")}
    var session by remember{mutableStateOf("")}
    var isChecked by remember{mutableStateOf(false)}

    Surface(modifier = Modifier.fillMaxSize(),
        color = Color(0xFFE3F2FD)){
        Column(modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally)
        {
            Spacer(modifier = Modifier.height(80.dp))
            Text(text="Registration form for Workshop", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            OutlinedTextField(value = title, onValueChange={title = it}, label = {Text("Workshop Title")},colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Blue,   // Type karte waqt Blue hoga
                unfocusedTextColor = Color.Black, // Type nahi karte waqt Black hoga
                focusedBorderColor = Color.Blue,  // Jab click nahi kiya hoga tab Red dikhega
                cursorColor = Color.Black        // Cursor ka color
            ))
            OutlinedTextField(value = id, onValueChange= {id = it}, label = {Text("Workshop Id")},colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Blue,   // Type karte waqt Blue hoga
                unfocusedTextColor = Color.Black, // Type nahi karte waqt Black hoga
                focusedBorderColor = Color.Blue,  // Jab click nahi kiya hoga tab Red dikhega
                cursorColor = Color.Black        // Cursor ka color
            ))
            OutlinedTextField(value = session, onValueChange=  {session = it}, label = {Text("Workshop Sessions")},colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Blue,   // Type karte waqt Blue hoga
                unfocusedTextColor = Color.Black, // Type nahi karte waqt Black hoga
                focusedBorderColor = Color.Blue,  // Jab click nahi kiya hoga tab Red dikhega
                cursorColor = Color.Black        // Cursor ka color
            ))
            Spacer(modifier = Modifier.height(20.dp))
            Row(modifier = Modifier.padding(horizontal=15.dp)){
                Checkbox(checked = isChecked, onCheckedChange = {isChecked = it})
                Text("I have read and agree to the terms and conditions")
            }
            Button(
                onClick = {
                    if ((session.toIntOrNull()?:0) >0 && isChecked){
                        navcontroller.navigate("screen1/$title/$id/$session")
                    }else{
                        navcontroller.navigate("screen2")
                    }
                }
            ){
                Text("Submit")
            }

        }
    }
}

@Composable
fun screen1(title:String, id:String, session:String, navcontroller:NavController){
    Surface(modifier = Modifier.fillMaxSize(),
        color = Color(0xFFE8F5E9)){
        Column(modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally){
            Text("Submitted Successfully!")
            Text("$title workshop with id - $id has completed $session here ")
        }
    }
}

@Composable
fun screen2(navcontroller : NavController){
    Surface(modifier = Modifier.fillMaxSize(),color = Color(0xFFFFEBEE)){
        Column(modifier = Modifier.fillMaxSize(),verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally){
            Text("Please enter the details again")
        }
    }
}