package com.example.simplecounter.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simplecounter.R

@Composable
fun CounterControls(
    onDecrement: () -> Unit,
    onReset: () -> Unit,
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(onClick = onDecrement) {
            Text(text = stringResource(R.string.btn_decrement), fontSize = 18.sp)
        }
        OutlinedButton(onClick = onReset) {
            Text(text = stringResource(R.string.btn_reset), fontSize = 18.sp)
        }
        Button(onClick = onIncrement) {
            Text(text = stringResource(R.string.btn_increment), fontSize = 18.sp)
        }
    }
}
