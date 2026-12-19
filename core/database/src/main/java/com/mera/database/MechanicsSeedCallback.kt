package com.mera.database

import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.mera.database.dao.MechanicsConfigDao
import com.mera.database.entity.MechanicsConfigEntity
import javax.inject.Provider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

class MechanicsSeedCallback @Inject constructor(
    private val daoProvider: Provider<MechanicsConfigDao>
) : RoomDatabase.Callback() {

    override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            daoProvider.get().upsert(MechanicsConfigEntity(id = 1))
        }
    }
}
