package ru.yandex.practicum.contacts.presentation.sorting

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.yandex.practicum.contacts.R
import ru.yandex.practicum.contacts.data.models.SortOrder
import ru.yandex.practicum.contacts.presentation.ui.components.CommonBottomSheet

@Composable
fun SortBottomSheet(
    currentSortOrder: SortOrder,
    onSortOrderSelected: (SortOrder) -> Unit,
    onDismiss: () -> Unit
) {
    CommonBottomSheet(
        title = stringResource(R.string.sort_by_default),
        items = SortOrder.entries,
        selectedItems = setOf(currentSortOrder),
        onSelectionChange = { selected ->
            selected.firstOrNull()?.let { onSortOrderSelected(it) }
        },
        onDismiss = onDismiss
    ) { sortOrder ->
        Text(text = sortOrder.displayName)
    }
}