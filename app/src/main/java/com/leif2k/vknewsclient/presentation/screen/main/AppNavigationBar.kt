package com.leif2k.vknewsclient.presentation.screen.main

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource


@Composable
fun AppNavigationBar(
    currentRout: String?,
    onItemSelected: (NavigationItem) -> Unit
) {
    val items = remember {
        listOf(
            NavigationItem.Home,
            NavigationItem.Favourite,
            NavigationItem.Profile
        )
    }

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = if (currentRout == item.screen.route) item.selectedIcon else item.unselectedIcon,
                        contentDescription = stringResource(item.titleResId)
                    )
                },
                label = { Text(stringResource(item.titleResId)) },
                selected = currentRout == item.screen.route,
                onClick = { onItemSelected(item) }
            )
        }
    }
}