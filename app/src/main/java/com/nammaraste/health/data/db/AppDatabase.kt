package com.nammaraste.health.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.nammaraste.health.data.model.DamageReport
import com.nammaraste.health.data.model.Road
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Road::class, DamageReport::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun roadDao(): RoadDao
    abstract fun damageReportDao(): DamageReportDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "namma_raste_db"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateSeedData(database.roadDao())
                    }
                }
            }
        }

        // ---------------------------------------------------------------
        // SEED DATA — 10 simulated PMGSY roads in Mysuru district, Karnataka
        // ---------------------------------------------------------------
        suspend fun populateSeedData(roadDao: RoadDao) {
            val roads = listOf(
                Road(
                    name = "Bannur–Srirangapatna Road",
                    taluka = "Srirangapatna",
                    district = "Mysuru",
                    lengthKm = 12.4,
                    contractorName = "K. Rajesh Constructions",
                    contractorPhone = "9845001234",
                    warrantyYears = 5,
                    constructionYear = 2021,
                    startLat = 12.4200, startLng = 76.7100,
                    endLat = 12.4800, endLng = 76.6900,
                    healthStatus = "GREEN"
                ),
                Road(
                    name = "Hunsur–Kushalnagar Link Road",
                    taluka = "Hunsur",
                    district = "Mysuru",
                    lengthKm = 18.7,
                    contractorName = "Sri Venkateshwara Infra Pvt Ltd",
                    contractorPhone = "9900112233",
                    warrantyYears = 7,
                    constructionYear = 2020,
                    startLat = 12.3000, startLng = 76.2900,
                    endLat = 12.4100, endLng = 75.9800,
                    healthStatus = "YELLOW"
                ),
                Road(
                    name = "Nanjangud–T. Narasipur Road",
                    taluka = "Nanjangud",
                    district = "Mysuru",
                    lengthKm = 22.1,
                    contractorName = "Deccan Road Builders",
                    contractorPhone = "9741223344",
                    warrantyYears = 5,
                    constructionYear = 2019,
                    startLat = 12.1100, startLng = 76.6800,
                    endLat = 12.2100, endLng = 76.8900,
                    healthStatus = "RED"
                ),
                Road(
                    name = "K R Nagar–Arakere Village Road",
                    taluka = "K R Nagar",
                    district = "Mysuru",
                    lengthKm = 8.3,
                    contractorName = "Kaveri Infrastructure Ltd",
                    contractorPhone = "9880445566",
                    warrantyYears = 5,
                    constructionYear = 2022,
                    startLat = 12.4200, startLng = 76.0300,
                    endLat = 12.4500, endLng = 76.0700,
                    healthStatus = "GREEN"
                ),
                Road(
                    name = "Piriyapatna–Kodagu Border Road",
                    taluka = "Piriyapatna",
                    district = "Mysuru",
                    lengthKm = 31.5,
                    contractorName = "Western Ghat Roads Co.",
                    contractorPhone = "9632112233",
                    warrantyYears = 10,
                    constructionYear = 2020,
                    startLat = 12.3400, startLng = 76.1000,
                    endLat = 12.4200, endLng = 75.7500,
                    healthStatus = "GREEN"
                ),
                Road(
                    name = "H D Kote–Begur Road",
                    taluka = "H D Kote",
                    district = "Mysuru",
                    lengthKm = 14.2,
                    contractorName = "Sharavathi Constructions",
                    contractorPhone = "9845667788",
                    warrantyYears = 5,
                    constructionYear = 2018,
                    startLat = 11.9800, startLng = 76.0000,
                    endLat = 12.0400, endLng = 76.1200,
                    healthStatus = "RED"
                ),
                Road(
                    name = "Mysuru–Varuna Hobli Link",
                    taluka = "Mysuru",
                    district = "Mysuru",
                    lengthKm = 9.8,
                    contractorName = "Chamundi Builders",
                    contractorPhone = "9731889900",
                    warrantyYears = 5,
                    constructionYear = 2023,
                    startLat = 12.2400, startLng = 76.4100,
                    endLat = 12.2700, endLng = 76.4800,
                    healthStatus = "GREEN"
                ),
                Road(
                    name = "T. Narasipur–Malavalli Road",
                    taluka = "T. Narasipur",
                    district = "Mysuru",
                    lengthKm = 27.6,
                    contractorName = "Mysore Rural Roads Ltd",
                    contractorPhone = "9448778899",
                    warrantyYears = 7,
                    constructionYear = 2021,
                    startLat = 12.2100, startLng = 76.8900,
                    endLat = 12.3800, endLng = 77.0300,
                    healthStatus = "YELLOW"
                ),
                Road(
                    name = "Srirangapatna–Pandavapura Road",
                    taluka = "Srirangapatna",
                    district = "Mysuru",
                    lengthKm = 16.0,
                    contractorName = "Hoysala Road Works",
                    contractorPhone = "9972334455",
                    warrantyYears = 5,
                    constructionYear = 2020,
                    startLat = 12.4800, startLng = 76.6900,
                    endLat = 12.5300, endLng = 76.6700,
                    healthStatus = "YELLOW"
                ),
                Road(
                    name = "Heggadadevankote–Nagarahole Road",
                    taluka = "H D Kote",
                    district = "Mysuru",
                    lengthKm = 35.0,
                    contractorName = "Forest Road Infra Pvt Ltd",
                    contractorPhone = "9880001122",
                    warrantyYears = 10,
                    constructionYear = 2019,
                    startLat = 11.9300, startLng = 76.0200,
                    endLat = 11.9800, endLng = 75.7500,
                    healthStatus = "GREEN"
                )
            )
            roadDao.insertAllRoads(roads)
        }
    }
}
