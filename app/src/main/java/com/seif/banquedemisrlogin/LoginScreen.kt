package com.seif.banquedemisrlogin

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seif.banquedemisrlogin.ui.theme.Red
import com.seif.banquedemisrlogin.ui.theme.RedOff
import com.seif.banquedemisrlogin.ui.theme.White

@Composable
fun LoginScreen(modifier: Modifier = Modifier, viewModel: LanguageViewModel) {
    val username by viewModel.username
    val password by viewModel.password
    val onUsernameChange = viewModel::onUsernameChange
    val onPasswordChange = viewModel::onPasswordChange
    val onLanguageChange = viewModel::onLanguageChange

    Column(
        modifier
            .padding(start = 16.dp, end = 16.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        LoginHeader(onLanguageChange = onLanguageChange)
        LoginFields(
            username = username,
            password = password,
            onUsernameChange = onUsernameChange,
            onPasswordChange = onPasswordChange
        )
        BanqueServices()
    }
}

@Composable
fun LoginHeader(modifier: Modifier = Modifier, onLanguageChange: () -> Unit) {
    Row(
        modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.bm_icon),
            contentDescription = stringResource(R.string.banque_misr_logo),
            modifier = Modifier.size(128.dp)
        )
        Text(
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Red,
            text = stringResource(R.string.change_language_to),
            modifier = Modifier.clickable { onLanguageChange() }
        )
    }
}

@Composable
fun LoginFields(
    modifier: Modifier = Modifier,
    username: String,
    password: String,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit
) {
    // State is no longer managed here. This is now a "stateless" composable.
    OutlinedTextField(
        value = username,
        onValueChange = onUsernameChange,
        label = {
            Text(
                text = stringResource(R.string.username), color = Color.Gray,
                fontWeight = FontWeight.Medium
            )
        },
        modifier = modifier.fillMaxWidth()
    )

    // This state is purely for UI (toggling visibility) and doesn't need to be hoisted.
    var isPasswordShown by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        label = {
            Text(
                text = stringResource(R.string.password),
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )
        },
        visualTransformation = if (isPasswordShown) VisualTransformation.None else PasswordVisualTransformation('\u0024'),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        trailingIcon = {
            val image = if (isPasswordShown)
                R.drawable.ic_visibility_on
            else R.drawable.ic_visibility_off

            IconButton(onClick = {
                isPasswordShown = !isPasswordShown
            }) {
                Icon(
                    painter = painterResource(id = image),
                    contentDescription = stringResource(R.string.password_toggle)
                )
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
    )
    Text(
        text = stringResource(R.string.forgot_username_password),
        textDecoration = TextDecoration.Underline,
        fontSize = 12.sp,
        modifier = modifier.padding(top = 16.dp)
    )
    Button(
        onClick = {  },
        colors = ButtonDefaults
            .buttonColors(
                containerColor = Red,
                disabledContainerColor = RedOff,
                disabledContentColor = White
            ),
        enabled = username.isNotBlank() && password.isNotBlank(),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
            .padding(top = 32.dp)
            .fillMaxWidth()
            .height(60.dp)
    ) {
        Text(text = stringResource(R.string.login), fontSize = 16.sp)
    }
    Text(text = buildAnnotatedString {
        append(stringResource(R.string.need_help))
        withLink(
            LinkAnnotation.Url(
                "https://www.banquemisr.com/en/Home/CONTACT-US/Call-Center",
                TextLinkStyles(
                    style = SpanStyle(
                        color = Red,
                        textDecoration = TextDecoration.Underline
                    )
                )
            )
        )
        {
            append(stringResource(R.string.contact_us))
        }
    }, fontSize = 16.sp, modifier = modifier.padding(top = 12.dp))
    HorizontalDivider(
        modifier.padding(top = 40.dp),
        DividerDefaults.Thickness,
        DividerDefaults.color
    )
}

@Composable
fun BanqueServices(modifier: Modifier = Modifier) {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
    ) {
        BanqueServiceItem(
            image = R.drawable.our_products,
            service = stringResource(R.string.our_products)
        )
        BanqueServiceItem(
            image = R.drawable.exchange_rate,
            service = stringResource(R.string.exchange_rate)
        )
        BanqueServiceItem(
            image = R.drawable.security_tips,
            service = stringResource(R.string.security_tips)
        )
        BanqueServiceItem(
            image = R.drawable.nearest_branch_or_atm,
            service = stringResource(R.string.nearest_branch_or_atm)
        )
    }
}

@Composable
fun BanqueServiceItem(image: Int, service: String, modifier: Modifier = Modifier) {
    Column {
        Image(
            painter = painterResource(id = image),
            contentDescription = service,
            modifier = modifier.size(68.dp)
        )
        Text(
            text = service, textAlign = TextAlign.Center, fontSize = 14.sp,
            modifier = modifier.width(68.dp)
        )
    }
}


@Preview(showBackground = true, locale = "ar")
@Composable
fun LoginScreenPreview() {
    LoginScreen(viewModel = LanguageViewModel())

}
