package com.huz.jetpackcompose.data.repository

import com.huz.jetpackcompose.data.model.DummyItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton // Makes this repository a singleton
class DummyRepositoryImpl @Inject constructor() : DummyRepository {
    override fun getDummyItems(): Flow<List<DummyItem>> {
        // Create a static list of dummy items
        val items = List(20) { i ->
            DummyItem(
                id = i + 1,
                title = "Item ${i + 1}",
                description = "This is the description for dummy item number ${i + 1}. It showcases some sample text."
            )
        }
        return flowOf(items) // Emit the list as a Flow
    }
}
