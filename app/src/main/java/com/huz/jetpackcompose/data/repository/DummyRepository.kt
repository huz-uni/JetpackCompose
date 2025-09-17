package com.huz.jetpackcompose.data.repository

import com.huz.jetpackcompose.data.model.DummyItem
import kotlinx.coroutines.flow.Flow

interface DummyRepository {
    fun getDummyItems(): Flow<List<DummyItem>>
}
