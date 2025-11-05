/*
Name: Sabri Abounozha
abounozs@oregonstate.edu / Oregon State University
CS 492 / Mobile Software Development
 */
package com.example.corvalliscity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.corvalliscity.data.RecommendationDataSource
import com.example.corvalliscity.model.Category
import com.example.corvalliscity.ui.theme.CorvallisCityTheme
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.corvalliscity.model.Recommendation


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CorvallisCityTheme {
                val navController = rememberNavController()
                AppNavigation(navController)
            }
        }
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "categoryList") {
        composable("categoryList") {
            CategoryList(
                categories = RecommendationDataSource.categories,
                onCategoryClick = { categoryName ->
                    navController.navigate("recommendations/$categoryName")
                }
            )
        }
        composable("recommendations/{categoryName}") { backStackEntry ->
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
            val recommendations = RecommendationDataSource.getRecommendationsByCategory(categoryName)
            RecommendationList(
                categoryName,
                recommendations,
                onRecommendationClick = { recommendation ->
                    navController.navigate("details/${recommendation.name}")
                },
                onBackClick = { navController.popBackStack() } // Back to Category List
            )
        }
        composable("details/{recommendationName}") { backStackEntry ->
            val recommendationName = backStackEntry.arguments?.getString("recommendationName") ?: ""
            val recommendation = RecommendationDataSource.recommendations.find { it.name == recommendationName }
            recommendation?.let {
                RecommendationDetail(it, onBackClick = { navController.popBackStack() }) // Back to Recommendation List
            }
        }
    }
}



@Composable
fun CategoryList(categories: List<Category>, onCategoryClick: (String) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "Corvallis City",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(categories) { category ->
                CategoryItem(category = category, onClick = { onCategoryClick(category.name) })
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun CategoryItem(category: Category, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = category.imageResource),
            contentDescription = category.name,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = category.name,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun RecommendationList(
    categoryName: String,
    recommendations: List<Recommendation>,
    onRecommendationClick: (Recommendation) -> Unit,
    onBackClick: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        // Back Button
        Text(
            text = "← Back",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .clickable { onBackClick() }
                .padding(bottom = 16.dp)
        )

        Text(
            text = "$categoryName Recommendations",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(recommendations) { recommendation ->
                RecommendationItem(recommendation) {
                    onRecommendationClick(recommendation)
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}


@Composable
fun RecommendationItem(recommendation: Recommendation, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp)
    ) {
        Text(
            text = recommendation.name,
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = recommendation.address,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = recommendation.description,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CategoryListPreview() {
    CorvallisCityTheme {
        CategoryList(categories = RecommendationDataSource.categories, onCategoryClick = {})
    }
}

@Composable
fun RecommendationDetail(recommendation: Recommendation, onBackClick: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        // Back Button
        Text(
            text = "← Back",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .clickable { onBackClick() }
                .padding(bottom = 16.dp)
        )

        Text(
            text = recommendation.name,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = recommendation.imageResource),
            contentDescription = recommendation.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Address: ${recommendation.address}",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = recommendation.description,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

