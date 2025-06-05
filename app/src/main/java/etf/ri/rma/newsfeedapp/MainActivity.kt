package etf.ri.rma.newsfeedapp

import NewsDetailsScreen
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import etf.ri.rma.newsfeedapp.screen.NewsFeedScreen
import etf.ri.rma.newsfeedapp.ui.theme.NewsfeedappTheme
import androidx.compose.material3.Surface
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import etf.ri.rma.newsfeedapp.data.network.ImagaDAO
import etf.ri.rma.newsfeedapp.screen.FilterScreen
import etf.ri.rma.newsfeedapp.screen.FilterState
import etf.ri.rma.newsfeedapp.data.network.NewsDAO


class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val newsDao = NewsDAO()
        newsDao.getAllStories()
        val imageDao=ImagaDAO()

        FilterState.resetFilters()

        setContent {
            NewsfeedappTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "/home"
                    ) {
                        composable("/home") {
                            NewsFeedScreen(navController = navController)
                        }
                        composable("/filters") {
                            FilterScreen(
                                onBack = {
                                    navController.navigate("/home")
                                }
                            )
                        }
                        composable(
                            route = "/details/{id}",
                            arguments = listOf(navArgument("id") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val newsId = backStackEntry.arguments?.getString("id")
                            if (newsId != null) {
                                NewsDetailsScreen(newsId = newsId, newsDAO=newsDao,navController=navController,imagaDAO=imageDao)
                            } else {
                                navController.navigate("/home")
                            }
                        }
                    }
                }
            }
        }
    }
}

