package com.example.gameapplication.presentation.auth.common.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.gameapplication.common.components.AppButton
import com.example.gameapplication.common.components.AppTextField
import com.example.gameapplication.presentation.auth.signin.components.DividerWithText
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun SignContent(
    email: String,
    password: String,
    username : String = "",
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onUsernameChange : (String) -> Unit,
    onNavigate: () -> Unit,
    isFormValid : Boolean,
    onSubmitWithAuth: () -> Unit,
    onSubmitWithGuest : () -> Unit,
    isLoading: Boolean,
    isSignUp: Boolean = true,
){
    val colors = LocalColors.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = BaseTheme.dimens.dp16),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(Drawables.app_icon),
                contentDescription = null,
                modifier = Modifier.size(
                    width = BaseTheme.dimens.splashIconWidth,
                    height = BaseTheme.dimens.splashIconHeight
                ),
                tint = Color.Unspecified
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(BaseTheme.dimens.backgroundIconHeight)
                .align(Alignment.BottomCenter)
        ) {
            Icon(
                painter = painterResource(Drawables.surface),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                tint = Color.Unspecified
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = BaseTheme.dimens.dp10)
                    .padding(bottom = BaseTheme.dimens.dp15),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {

                Text(
                    text = stringResource(if(isSignUp)Strings.signUp else Strings.signIn),
                    color = colors.onBackgroundText,
                    style = BaseTheme.textStyle.t24,
                )

                Spacer(modifier = Modifier.height(BaseTheme.dimens.dp15))

                if(isSignUp){
                    AppTextField(
                        value = username,
                        onValueChange = onUsernameChange,
                        placeholder = stringResource(Strings.username),
                        color = colors.onBackgroundText,
                        unselectedTextFieldColor = colors.primaryColor,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(BaseTheme.dimens.dp06))
                }

                AppTextField(
                    value = email,
                    onValueChange = onEmailChange,
                    placeholder = stringResource(Strings.email),
                    color = colors.onBackgroundText,
                    unselectedTextFieldColor = colors.primaryColor,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(BaseTheme.dimens.dp06))

                AppTextField(
                    value = password,
                    onValueChange = onPasswordChange,
                    placeholder = stringResource(Strings.password),
                    isPasswordField = true,
                    color = colors.onBackgroundText,
                    unselectedTextFieldColor = colors.primaryColor,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(BaseTheme.dimens.dp15))

                AppButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(BaseTheme.dimens.authTextFieldHeight),
                    isLoading = isLoading,
                    text = stringResource(if(isSignUp) Strings.signUp else Strings.signIn),
                    action = onSubmitWithAuth,
                    borderColor = Color.Transparent,
                    buttonContainerColor = colors.secondaryColor,
                    buttonDisableContainerColor = colors.secondaryColor.copy(alpha = 0.5f) ,
                    enabled = isFormValid,
                    textColor = colors.onBackgroundText
                )
                if(!isSignUp) {
                    DividerWithText()
                    AppButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(BaseTheme.dimens.authTextFieldHeight),
                        text = stringResource(Strings.continue_guest),
                        action = onSubmitWithGuest,
                        borderColor = colors.onBackgroundText,
                        buttonContainerColor = Color.Transparent,
                        buttonDisableContainerColor = Color.Transparent,
                        textColor = colors.onBackgroundText,
                        enabled = true
                    )
                }

                Spacer(modifier = Modifier.height(BaseTheme.dimens.dp78))

                ClickableText(text = stringResource(if(isSignUp)Strings.have_account else Strings.not_account),
                    actionText = stringResource(if(isSignUp)Strings.signIn else Strings.signUp),
                    onClick = onNavigate)
            }
        }
    }

}