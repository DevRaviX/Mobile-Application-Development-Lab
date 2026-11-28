package com.ravi.practical5.ui.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ravi.practical5.data.local.entity.MenuItemEntity
import com.ravi.practical5.data.repository.RestaurantRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MenuUiState(
    val items: List<MenuItemEntity> = emptyList(),
    val selectedCategory: String = "All",
    val categories: List<String> = listOf("All", "Starters", "Main Course", "Beverages", "Desserts")
)

class MenuViewModel(private val repository: RestaurantRepository) : ViewModel() {

    private val selectedCategory = MutableStateFlow("All")

    val uiState: StateFlow<MenuUiState> = combine(
        repository.observeMenuItems(),
        selectedCategory
    ) { items, category ->
        val filtered = if (category == "All") items else items.filter { it.category == category }
        MenuUiState(
            items = filtered,
            selectedCategory = category
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MenuUiState()
    )

    fun selectCategory(category: String) {
        selectedCategory.value = category
    }

    fun addMenuItem(name: String, price: Double, category: String) {
        viewModelScope.launch {
            repository.addMenuItem(name = name, price = price, category = category)
        }
    }

    fun deleteMenuItem(item: MenuItemEntity) {
        viewModelScope.launch {
            repository.deleteMenuItem(item)
        }
    }
}

class MenuViewModelFactory(private val repository: RestaurantRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MenuViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MenuViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
