package com.leif2k.vknewsclient.presentation.screen.main

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import com.leif2k.vknewsclient.domain.entity.FeedPost
import com.leif2k.vknewsclient.presentation.ViewModelFactory
import com.leif2k.vknewsclient.presentation.navigation.AppNavGraph
import com.leif2k.vknewsclient.presentation.navigation.rememberNavigationState
import com.leif2k.vknewsclient.presentation.screen.comments.CommentsScreen
import com.leif2k.vknewsclient.presentation.screen.favourites.FavouriteScreen
import com.leif2k.vknewsclient.presentation.screen.home.HomeScreen
import com.leif2k.vknewsclient.presentation.screen.profile.ProfileScreen
import com.vk.id.VKID

@Composable
fun AppMainScreen() {

    val navigationState = rememberNavigationState()
    val commentsToPost: MutableState<FeedPost?> = remember { mutableStateOf(null) }
    Log.d("my_log", VKID.instance.accessToken?.scopes.toString())
    Log.d("my_log", "current token: " + VKID.instance.accessToken?.token.toString())

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navigationState.navHostController.currentBackStackEntryAsState()

                val items = remember {
                    listOf(
                        NavigationItem.Home,
                        NavigationItem.Favourite,
                        NavigationItem.Profile
                    )
                }

                items.forEach { item ->

                    val selected = navBackStackEntry?.destination?.hierarchy?.any {
                        it.route == item.screen.route
                    } ?: false

                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = stringResource(item.titleResId)
                            )
                        },
                        label = { Text(stringResource(item.titleResId)) },
                        selected = selected,
                        onClick = {
                            if (!selected) {
                                navigationState.navigateTo(item.screen.route)
                            }
                        }
                    )
                }
            }
        },
    ) { innerPadding ->
        AppNavGraph(
            navHostController = navigationState.navHostController,
            newsFeedScreenContent = {
                HomeScreen(
                    innerPadding = innerPadding,
                    onCommentClickListener = {
                        commentsToPost.value = it
                        navigationState.navigateToComments(it)
                    }
                )
            },
            commentsScreenContent = {
                CommentsScreen(
                    onBackPressed = {
                        navigationState.navHostController.popBackStack()
                    },
                    feedPost = commentsToPost.value!!
                )
            },
            favouriteScreenContent = { FavouriteScreen(innerPadding) },
            profileScreenContent = { ProfileScreen(innerPadding) }
        )
    }
}
