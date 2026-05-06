package com.teach.actividadfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.teach.actividadfirebase.ui.ProductViewModel
import com.teach.actividadfirebase.ui.ProductUiState
import com.teach.actividadfirebase.ui.screens.CreateProductScreen
import com.teach.actividadfirebase.ui.screens.ProductListScreen
import com.teach.actividadfirebase.ui.theme.ActividadFirebaseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ActividadFirebaseTheme {
                ProductApp()
            }
        }
    }
}

private object Routes {
    const val ProductList = "product_list"
    const val CreateProduct = "create_product"
}

@Composable
fun ProductApp(
    viewModel: ProductViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Routes.ProductList
    ) {
        composable(Routes.ProductList) {
            ProductListScreen(
                uiState = uiState,
                onCreateClick = {
                    viewModel.clearError()
                    navController.navigate(Routes.CreateProduct)
                }
            )
        }

        composable(Routes.CreateProduct) {
            CreateProductScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onSaveProduct = { name, quantity, price ->
                    viewModel.saveProduct(name, quantity, price) {
                        navController.popBackStack()
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductAppPreview() {
    ActividadFirebaseTheme {
        ProductListScreen(
            uiState = ProductUiState(
                isLoading = false
            ),
            onCreateClick = {}
        )
    }
}