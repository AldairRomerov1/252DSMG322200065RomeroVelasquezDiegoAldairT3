package com.example.superheroes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.superheroes.model.Hero
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.superheroes.model.heroes
import com.example.superheroes.ui.theme.SuperheroesTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuperheroesTheme {
                SuperApp()
            }
        }
    }
}


@Composable
fun SuperApp(){
            ListHeroes()
}

@Composable
fun ListHeroes(){
    Scaffold(
        topBar = {
            HeroeTopAppBar()
        }
    ){ it ->
        LazyColumn(contentPadding = it) {
            items(heroes){
                TarjetaHeroe(
                    heroe = it,
                    modifier = Modifier
                        .padding(dimensionResource(R.dimen.padding_small))
                )
            }
        }
    }

}

@Composable
fun HeroeTopAppBar(){

    Box(modifier = Modifier
        .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.displayLarge,

        )
    }

}

@Composable
fun TarjetaHeroe(
    heroe: Hero,
    modifier: Modifier= Modifier
){

    Card( modifier=modifier) {
        Row(modifier=Modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.padding_small))
        ) {
            Column() {
                Text(
                    text = stringResource(heroe.nameRes),
                    style = MaterialTheme.typography.displayMedium,
                    modifier= Modifier.padding(top = dimensionResource(R.dimen.padding_small))

                )
                Text(
                    text = stringResource(heroe.descriptionRes),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Spacer(modifier= Modifier.weight(1f))
            Box(modifier= Modifier
                .size(72.dp)
            ) {
                Image(
                    painter = painterResource(heroe.imageRes),
                    contentDescription = null
                )
            }
        }
    }

}

@Preview
@Composable
fun HeroePreview() {
    SuperheroesTheme(darkTheme = false) {
        SuperApp()
    }
}

/**Tema oscuro*/
@Preview
@Composable
fun HeroeThemePreview() {
    SuperheroesTheme(darkTheme = true) {
        SuperApp()
    }
}
