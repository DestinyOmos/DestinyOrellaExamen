package com.example.destinyorellaexamen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            column()
            contador()
            column2()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun column() {
    Column(modifier = Modifier.padding(top = 40.dp)) {
        Text("Destiny")
        Text("Orella Omoregie")
    }
}

@Preview(showBackground = true)
@Composable
fun contador() {
    var contador by rememberSaveable { mutableStateOf(0) }
    Row(modifier = Modifier.padding(top = 80.dp)) {
        Image(
            painter = painterResource(R.drawable.outline_2d_24),
            contentDescription = "simbolo", modifier = Modifier.clickable { contador++ })
        Text(contador.toString(), modifier = Modifier, color = Color.Blue)
    }
}

@Preview(showBackground = true)
@Composable
fun column2() {
    LazyColumn(modifier = Modifier.padding(top = 120.dp)) {
        item {
            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            LazyRow() {
                item {
                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                            painter = painterResource(R.drawable.outline_account_child_invert_24),
                    contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_account_child_invert_24),
                        contentDescription = "logo"
                    )
                }
            }

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)

            Image(
                painter = painterResource(R.drawable.outline_2d_24),
                contentDescription = "simbolo"
            )
            Text("Imagen simbolo", color = Color.Cyan)
        }
    }
}

