package com.example.spaceapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.spaceapplication.ui.theme.retrofit.SpaceItem
import com.example.spaceapplication.ui.theme.retrofit.SpaceViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel: SpaceViewModel by viewModels()
        viewModel.getSpaceItems()
        setContent {
            val spaceList = viewModel.spaceList.collectAsState().value
            MainScreen(spaceList)
        }
    }
}


@Composable
fun MainScreen(spaceList:List<SpaceItem>){
    Column() {
       Text(text = "Space List", modifier = Modifier.
       padding(start = 20.dp, top = 30.dp, end = 30.dp), fontSize = 30.sp)
        LazyColumn {
            itemsIndexed(spaceList){index,item->
                Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier =
                    Modifier.fillMaxWidth().padding(start = 20.dp, top = 20.dp, end = 20.dp)
                        .background(color = Color.LightGray)) {
                    ImageViewer(item.links.mission_patch, 30.dp)

                    Text(
                        text = item.mission_name,
                        modifier = Modifier.fillMaxWidth()
                            .padding(start = 20.dp, top = 20.dp, end = 20.dp)
                            .background(color = Color.LightGray),
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun ImageViewer(imageUrl: String, imageSize: Dp){
    AsyncImage(model =imageUrl, contentDescription = "space image" ,
        modifier = Modifier.padding(end = 20.dp).size(imageSize))

    AsyncImage(model = "", contentDescription = "bhjebfjerhgkt")

}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

}