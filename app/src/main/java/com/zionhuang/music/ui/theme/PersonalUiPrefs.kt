package com.zionhuang.music.ui.theme

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp

object PersonalUiPrefs {
    private const val PREFS_NAME = "simplytune_personal_ui"
    private const val KEY_BUTTON_COLOR = "button_color"
    private const val KEY_BUTTON_ALPHA = "button_alpha"

    fun getButtonColor(context: Context): Color {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val argb = prefs.getInt(KEY_BUTTON_COLOR, Color(0xFF1E1E1E).toArgb())
        return Color(argb)
    }

    fun setButtonColor(context: Context, color: Color) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putInt(KEY_BUTTON_COLOR, color.toArgb())
            .apply()
    }

    fun getButtonAlpha(context: Context): Float {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getFloat(KEY_BUTTON_ALPHA, 1f).coerceIn(0.05f, 1f)
    }

    fun setButtonAlpha(context: Context, alpha: Float) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putFloat(KEY_BUTTON_ALPHA, alpha.coerceIn(0.05f, 1f))
            .apply()
    }
}

@Composable
fun PersonalColorAlphaDialog(
    initialColor: Color,
    initialAlpha: Float,
    onDismiss: () -> Unit,
    onApply: (Color, Float) -> Unit
) {
    var hue by remember(initialColor) {
        val hsv = FloatArray(3)
        android.graphics.Color.colorToHSV(initialColor.toArgb(), hsv)
        mutableFloatStateOf(if (hsv[1] < 0.05f) 0f else hsv[0])
    }
    var saturation by remember(initialColor) {
        val hsv = FloatArray(3)
        android.graphics.Color.colorToHSV(initialColor.toArgb(), hsv)
        mutableFloatStateOf(hsv[1].coerceIn(0f, 1f))
    }
    var value by remember(initialColor) {
        val hsv = FloatArray(3)
        android.graphics.Color.colorToHSV(initialColor.toArgb(), hsv)
        mutableFloatStateOf(hsv[2].coerceIn(0.08f, 1f))
    }
    var alpha by remember(initialAlpha) {
        mutableFloatStateOf(initialAlpha.coerceIn(0.05f, 1f))
    }

    val pickedColor = Color.hsv(
        hue = hue.coerceIn(0f, 360f),
        saturation = saturation.coerceIn(0f, 1f),
        value = value.coerceIn(0f, 1f),
        alpha = 1f
    )

    val presets = listOf(
        Color(0xFF050505),
        Color(0xFF1A1A1A),
        Color(0xFFE53935),
        Color(0xFFFF7043),
        Color(0xFFFDD835),
        Color(0xFF43A047),
        Color(0xFF00ACC1),
        Color(0xFF1E88E5),
        Color(0xFF8E24AA),
        Color(0xFFEC407A),
        Color(0xFFFFFFFF)
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Color y transparencia de botones") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(pickedColor.copy(alpha = alpha))
                        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    presets.take(6).forEach { preset ->
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(preset)
                                .border(1.dp, Color.Gray, CircleShape)
                                .clickable {
                                    val hsv = FloatArray(3)
                                    android.graphics.Color.colorToHSV(preset.toArgb(), hsv)
                                    hue = hsv[0]
                                    saturation = hsv[1]
                                    value = hsv[2]
                                }
                        )
                    }
                }

                Text("Tono (${hue.toInt()}°)")
                Slider(value = hue, onValueChange = { hue = it }, valueRange = 0f..360f)

                Text("Saturación (${(saturation * 100).toInt()}%)")
                Slider(value = saturation, onValueChange = { saturation = it }, valueRange = 0f..1f)

                Text("Brillo (${(value * 100).toInt()}%)")
                Slider(value = value, onValueChange = { value = it }, valueRange = 0.05f..1f)

                Text("Transparencia de botones (${(alpha * 100).toInt()}%)")
                Slider(value = alpha, onValueChange = { alpha = it }, valueRange = 0.05f..1f)

                Spacer(modifier = Modifier.height(2.dp))
            }
        },
        confirmButton = {
            Button(onClick = { onApply(pickedColor, alpha) }) {
                Text("Aplicar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
