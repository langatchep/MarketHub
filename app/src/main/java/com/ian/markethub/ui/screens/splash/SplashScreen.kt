package com.ian.markethub.ui.screens.splash

import android.window.SplashScreenView
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ian.markethub.R
import com.ian.markethub.navigation.ROUT_ONBOARDING
import com.ian.markethub.ui.theme.neworange
import kotlinx.coroutines.launch
import kotlinx.coroutines.time.delay

@Composable
fun SplashScreen(navController: NavController){
        //Navigation
   val coroutineScope = rememberCoroutineScope ()
    coroutine.launch {
        delay(timeMillis = 2000)
        navController.navigate(ROUT_ONBOARDING)
    }

    //End of navigation

    Column(
        modifier = Modifier.
        fillMaxSize()
            .background(neworange),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center

    ) {

        // image
        Image(painter= painterResource(id = R.drawable.product),
            contentDescription = "product",
            modifier = Modifier.size(100.dp)
        )




    }


}

@Preview(showBackground = true)
@Composable
fun SplashScreenViewPreview(){
    SplashScreen(rememberNavController() )
}