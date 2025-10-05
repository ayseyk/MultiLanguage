package com.sirius.language

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import com.sirius.language.ui.theme.LanguageTheme
import java.util.Locale

@Composable
fun ChangeLanguageScreen() {
    var language by remember { mutableStateOf(Locale.getDefault().language) }

    val isRTL = language == AR_LANGUAGE
    val langImage = when (language) {
        TR_LANGUAGE -> R.drawable.ic_tr
        EN_LANGUAGE -> R.drawable.ic_uk
        AR_LANGUAGE -> R.drawable.ic_ar
        else -> R.drawable.ic_tr
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides if (isRTL) LayoutDirection.Rtl else LayoutDirection.Ltr
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(langImage),
                    contentDescription = "Language Icon",
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .padding(8.dp)
                        .size(46.dp)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF009688),
                        contentColor = Color.White
                    ),
                    onClick = {
                        language = when (language) {
                            TR_LANGUAGE -> EN_LANGUAGE
                            EN_LANGUAGE -> AR_LANGUAGE
                            AR_LANGUAGE -> TR_LANGUAGE
                            else -> TR_LANGUAGE
                        }
                        AppCompatDelegate.setApplicationLocales(
                            LocaleListCompat.forLanguageTags(language)
                        )
                    }
                ) {
                    Text(stringResource(R.string.change_language_button_text))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(stringResource(R.string.change_language_description))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChangeLanguageScreenPreview() {
    LanguageTheme {
        ChangeLanguageScreen()
    }
}
