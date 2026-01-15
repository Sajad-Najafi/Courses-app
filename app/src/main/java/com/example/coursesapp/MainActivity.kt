package com.example.coursesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coursesapp.data.DataSource
import com.example.coursesapp.model.Topic
import com.example.coursesapp.ui.theme.CoursesAppTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      CoursesAppTheme {
        HomeScreen()
      }
    }
  }
}

@Composable
fun HomeScreen() {
  Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
    HomeContent(modifier = Modifier.padding(innerPadding))
  }
}

@Composable
fun HomeContent(modifier: Modifier = Modifier) {
  Surface(
    color = MaterialTheme.colorScheme.background,
    modifier = modifier
      .fillMaxSize()
      .padding(4.dp)
  ) {
    TopicGrid()
  }
}

@Composable
fun TopicGrid(modifier: Modifier = Modifier) {
  LazyVerticalGrid(
    verticalArrangement = Arrangement.spacedBy(8.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    columns = GridCells.Fixed(2),
    modifier = modifier
  ) {
    items(DataSource.topics) { topic ->
      TopicCard(topic)
    }
  }
}

@Composable
fun TopicCard(topic: Topic, modifier: Modifier = Modifier) {
  Card(modifier = modifier) {
    Row {
      Box {
        Image(
          painter = painterResource(topic.imageResourceId),
          contentDescription = stringResource(topic.nameResourceId),
          contentScale = ContentScale.Crop,
          modifier = Modifier
            .size(width = 68.dp, height = 68.dp)
            .aspectRatio(1f)
        )
      }

      Column {
        Text(
          text = stringResource(topic.nameResourceId),
          style = MaterialTheme.typography.bodyMedium,
          modifier = Modifier
            .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
          Image(
            painter = painterResource(R.drawable.ic_grain),
            contentDescription = "Grain Icon",
            modifier = Modifier.padding(start = 16.dp)
          )
          Text(
            text = topic.numberOfCourses.toString(),
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(start = 8.dp)
          )
        }
      }
    }
  }
}

@Preview(
  showBackground = true,
  showSystemUi = true
)
@Composable
fun AppPreview() {
  CoursesAppTheme {
    HomeScreen()
  }
}