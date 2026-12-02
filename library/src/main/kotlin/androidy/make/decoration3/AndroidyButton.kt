package androidy.make.decoration3

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun AndroidyButton(
    text: String,
    onClick: () -> Unit
) {
    Button(onClick = onClick) {
        Text(text)
    }
}
