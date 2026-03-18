package com.example.com527_network_coms

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.com527_network_coms.ui.theme.COM527_Network_ComsTheme
import com.github.kittinunf.fuel.httpGet
import com.github.kittinunf.fuel.core.Parameters
import com.github.kittinunf.fuel.httpGet
import com.github.kittinunf.fuel.json.responseJson
// import com.github.kittinunf.fuel.gson.responseObject // for GSON - uncomment when needed
import com.github.kittinunf.fuel.httpPost
import com.github.kittinunf.result.Result


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            COM527_Network_ComsTheme {
                /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                }*/
                SearchArtist()
            }
        }
    }
}


@Composable
fun SearchArtist() {
    var inputText by remember { mutableStateOf("") }
    var responseText by remember { mutableStateOf("") }
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            TextField(value=inputText, onValueChange = {
                    inputText = it
            })
            Button(onClick = {
                // URL which returns JSON artists
                var url = "http://10.0.2.2:3000/artist/" + inputText
                url.httpGet().responseJson { request, response, result ->

                    when (result) {
                        is Result.Success -> {
                            // result.get() gives ByteArray, decode to string
                            val jsonArray = result.get().array()
                            var str = ""
                            for(i in 0 until jsonArray.length()) {
                                val curObj = jsonArray.getJSONObject(i)
                                str += "Title: ${curObj.getString("title")} Year: ${curObj.getString("year")}\n"
                            }
                            responseText = str
                        }

                        is Result.Failure -> {
                            // is failure if HTTP error
                            responseText = "ERROR ${result.error.message}"
                        }

                    }
                }
            }) {
                Text("Get data from Web!")
            }
            Text(responseText)
        }
    }
}