package com.ravi.practical5.ui.tables

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ravi.practical5.data.local.entity.RestaurantTableEntity
import com.ravi.practical5.data.repository.RestaurantRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class TableFloorItem(
    val table: RestaurantTableEntity,
    val activeBill: Double
)

data class TablesUiState(
    val tables: List<TableFloorItem> = emptyList(),
    val availableCount: Int = 0,
    val occupiedCount: Int = 0
)

class TablesViewModel(private val repository: RestaurantRepository) : ViewModel() {

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    val uiState: StateFlow<TablesUiState> = combine(
        repository.observeTables(),
        repository.observeActiveTableTotals()
    ) { tables, totals ->
        val totalMap = totals.associate { it.tableId to it.totalAmount }
        val floorItems = tables.map { table ->
            TableFloorItem(
                table = table,
                activeBill = if (table.isOccupied) (totalMap[table.id] ?: 0.0) else 0.0
            )
        }
        TablesUiState(
            tables = floorItems,
            availableCount = tables.count { !it.isOccupied },
            occupiedCount = tables.count { it.isOccupied }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = TablesUiState()
    )

    fun addTable(tableNumber: Int, seatingCapacity: Int) {
        viewModelScope.launch {
            repository.addTable(tableNumber = tableNumber, seatingCapacity = seatingCapacity)
        }
    }

    fun deleteTable(table: RestaurantTableEntity) {
        viewModelScope.launch {
            if (!table.isOccupied) {
                repository.deleteTable(table)
            }
        }
    }
}

class TablesViewModelFactory(private val repository: RestaurantRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TablesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TablesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
