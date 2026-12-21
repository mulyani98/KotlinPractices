package com.mououoo.kotlinpractices.jetpack_compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FaceRetouchingNatural
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout

@Composable
fun HaloCompose() {
    println("Call Screen")
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Hallo My Coffee")
    }
}

@Preview(showBackground = true)
@Composable
fun HaloComposePreview() {
    HaloCompose()
}

@Preview(showBackground = true)
@Composable
fun ModifierOrderA() {
    Text (
        text = "My Coffee",
        modifier = Modifier
            .background(Color.Yellow)
            .padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun ModifierOrderB() {
    Text (
        text = "My Coffee",
        modifier = Modifier
            .padding(16.dp)
            .background(Color.Yellow)
    )
}

@Preview
@Composable
fun RecompositionDemo() {
    println("RecompositionDemo called")

    var count by remember {
        mutableIntStateOf(0)
    }

    Column {
        Text("Total = $count")

        Button(
            onClick = {
                count++
            }
        ) {
            Text("Add")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ImageDemo() {
    Image (
        painter = painterResource(android.R.drawable.ic_menu_agenda),
        contentDescription = "Image"
    )
}

@Preview(showBackground = true)
@Composable
fun IconDemo() {
    Icon (
        imageVector = Icons.Default.FaceRetouchingNatural,
        contentDescription = "FaceRetouchingNatural",
        tint = Color.Blue
    )
}

@Preview
@Composable
fun BoxDemo() {
    Box(
        modifier = Modifier
            .size(250.dp)
            .background(Color.Cyan)
    ) {
        Text(
            text = "Top Start",
            modifier = Modifier.align(Alignment.TopStart)
        )

        Text(
            text = "Center",
            modifier = Modifier.align(Alignment.Center)
        )

        Text(
            text = "Bottom End",
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Preview
@Composable
fun ItemVsItemsLazyColumn() {
    LazyColumn {
        item {
            Text("Header", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(15.dp))
        }

        items(count = 10) { index ->
            Text("Item $index")
        }

        item {
            Spacer(modifier = Modifier.height(15.dp))
            Text("Footer", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview
@Composable
fun ExampleOfSpacerInsideRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Cyan)
            .padding(12.dp)
            .background(Color.White),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Left")

        Spacer(modifier = Modifier.height(10.dp))

        Text("Right")
    }
}

@Preview
@Composable
fun ConstraintExample() {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Create reference
        val (title, button) = createRefs()

        // Create element and constraint
        Text(
            text = "Page Title",
            modifier = Modifier.constrainAs(title) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }
        )

        Button(
            onClick = { },
            modifier = Modifier.constrainAs(button) {
                top.linkTo(title.bottom, margin = 16.dp)
                start.linkTo(parent.start)
            }
        ) {
            Text("Click Me")
        }
    }
}

@Preview
@Composable
fun CounterWithState() {
    var number by rememberSaveable {
        mutableIntStateOf(0)
    }

    val numberTwo = remember {
        mutableIntStateOf(0)
    }

    var numberThree = remember {
        0
    }

    Column {
        Text("Number = $number")
        Text("Number Two = ${numberTwo.intValue}")
        Text("Number Three = $numberThree")

        Button(
            onClick = {
                number++
                numberTwo.intValue++
                numberThree++
            }
        ) {
            Text("Addition")
        }
    }
}

@Preview
@Composable
fun CounterWithReadyOnlyState() {

    val mutable = remember {
        mutableIntStateOf(0)
    }

    val readOnly: State<Int> = mutable

    Column {
        Text(
            text = "Value = ${readOnly.value}"
        )

        Button(
            onClick = {
                mutable.intValue++
            }
        ) {
            Text("Addition")
        }
    }
}


@Composable
fun Counter(
    number: Int,
    onAddition: () -> Unit
) {
    Button(
        onClick = onAddition
    ) {
        Text("$number")
    }
}

@Preview
@Composable
fun CounterScreen() {
    var number by remember {
        mutableIntStateOf(0)
    }

    Column {
        Counter(
            number = number,
            onAddition = {
                number++
            }
        )

        Text(
            text = "Total = $number"
        )
    }
}
