package com.example.gameapplication.common.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPasswordField: Boolean = false,
    requiredSuffixIcon: Boolean = false,
    placeholder: String = "",
    color: Color,
    unselectedTextFieldColor : Color,
    isPin: Boolean = false,
) {
  val colors = LocalColors.current

    val isFocused = remember { mutableStateOf(false) }

    val showPassword = remember { mutableStateOf(false) }

    BasicTextField(
        value = value,
        modifier = modifier.onFocusChanged {
            isFocused.value = it.isFocused
        },
        onValueChange = onValueChange,
        textStyle = BaseTheme.textStyle.t15Bold.copy(color = color),

        visualTransformation =
            if (isPasswordField && !showPassword.value)
                PasswordVisualTransformation()
            else
                VisualTransformation.None,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (!isPasswordField) {
                keyboardType
            } else {
                if (showPassword.value) KeyboardType.Text else KeyboardType.Password
            }
        ),
        decorationBox = { innerTextField ->

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .clip(RoundedCornerShape(BaseTheme.dimens.dp05))
                    .height(BaseTheme.dimens.authTextFieldHeight)

                    .background(
                        color = if (!isFocused.value) unselectedTextFieldColor else
                            colors.secondaryColor.copy(alpha = 0.1f),
                    )
                    .border(
                        border = BorderStroke(
                            width = BaseTheme.dimens.dpHalf,
                            color = if (isFocused.value)
                                colors.secondaryColor
                             else Color.Transparent
                        ),
                        shape = RoundedCornerShape(BaseTheme.dimens.dp05)
                    )
                    .fillMaxWidth()


                    .padding(start = BaseTheme.dimens.dp16)
            ) {
                Box(modifier = Modifier.weight(1f)) {

                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = BaseTheme.textStyle.t15Bold.copy(color = color )
                        )
                    }

                    innerTextField()
                }

                if ((isPasswordField || requiredSuffixIcon) && !isPin) {

                    IconButton(
                        onClick = { if (isPasswordField) showPassword.value = !showPassword.value }
                    ) {
                        Icon(
                            painter = painterResource(if (showPassword.value)
                                Drawables.visible else Drawables.invisible),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.eyeIconWidth, BaseTheme.dimens.eyeIconHeight),
                            tint = if (isFocused.value) colors.secondaryColor else
                                colors.onBackgroundText
                            )

                    }
                }
            }
        }
    )
}
