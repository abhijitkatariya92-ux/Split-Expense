package com.example.splitshare.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.splitshare.ui.screens.addexpense.AddExpenseScreen
import com.example.splitshare.ui.screens.auth.AuthViewModel
import com.example.splitshare.ui.screens.auth.LoginScreen
import com.example.splitshare.ui.screens.auth.SignUpScreen
import com.example.splitshare.ui.screens.groups.CreateGroupScreen
import com.example.splitshare.ui.screens.groups.GroupDetailViewModel
import com.example.splitshare.ui.screens.groups.GroupListScreen
import com.example.splitshare.ui.screens.groups.JoinGroupScreen
import com.example.splitshare.ui.screens.groupsummary.GroupSummaryScreen

private object Routes {
    const val LOGIN = "login"
    const val SIGN_UP = "sign_up"
    const val GROUP_LIST = "group_list"
    const val CREATE_GROUP = "create_group"
    const val JOIN_GROUP = "join_group"
    const val GROUP_SUMMARY = "group_summary/{groupId}"
    const val ADD_EXPENSE = "add_expense/{groupId}"

    fun groupSummary(groupId: String) = "group_summary/$groupId"
    fun addExpense(groupId: String) = "add_expense/$groupId"
}

@Composable
fun SplitShareNavHost() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.authState.collectAsState()

    val startDestination = if (authState != null) Routes.GROUP_LIST else Routes.LOGIN

    NavHost(
        navController = navController,
        startDestination = startDestination,
        enterTransition = { fadeIn(animationSpec = tween(400)) + slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(400)) },
        exitTransition = { fadeOut(animationSpec = tween(400)) + slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(400)) },
        popEnterTransition = { fadeIn(animationSpec = tween(400)) + slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(400)) },
        popExitTransition = { fadeOut(animationSpec = tween(400)) + slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(400)) }
    ) {

        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.GROUP_LIST) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToSignUp = { navController.navigate(Routes.SIGN_UP) }
            )
        }

        composable(Routes.SIGN_UP) {
            SignUpScreen(
                onSignUpSuccess = {
                    navController.navigate(Routes.GROUP_LIST) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }

        composable(Routes.GROUP_LIST) {
            GroupListScreen(
                onGroupClick = { group -> navController.navigate(Routes.groupSummary(group.groupId)) },
                onCreateGroupClick = { navController.navigate(Routes.CREATE_GROUP) },
                onJoinGroupClick = { navController.navigate(Routes.JOIN_GROUP) },
                onSignedOut = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.GROUP_LIST) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.CREATE_GROUP) {
            CreateGroupScreen(
                onGroupCreated = { group ->
                    navController.navigate(Routes.groupSummary(group.groupId)) {
                        popUpTo(Routes.GROUP_LIST)
                    }
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Routes.JOIN_GROUP) {
            JoinGroupScreen(
                onGroupJoined = { group ->
                    navController.navigate(Routes.groupSummary(group.groupId)) {
                        popUpTo(Routes.GROUP_LIST)
                    }
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.GROUP_SUMMARY,
            arguments = listOf(navArgument("groupId") { type = NavType.StringType })
        ) { backStackEntry ->
            val groupId = checkNotNull(backStackEntry.arguments?.getString("groupId"))
            val detailViewModel: GroupDetailViewModel = hiltViewModel()
            val detailState by detailViewModel.uiState.collectAsState()

            GroupSummaryScreen(
                groupName = detailState.groupName.ifEmpty { "Group" },
                onAddExpenseClick = { navController.navigate(Routes.addExpense(groupId)) },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.ADD_EXPENSE,
            arguments = listOf(navArgument("groupId") { type = NavType.StringType })
        ) {
            val detailViewModel: GroupDetailViewModel = hiltViewModel()
            val detailState by detailViewModel.uiState.collectAsState()

            AddExpenseScreen(
                groupMembers = detailState.members,
                onExpenseSaved = { navController.popBackStack() },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
