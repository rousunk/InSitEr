package com.insiter.app.data

import android.content.Context
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

// ---------- Entities (all local only; dates are epoch millis at start of day) ----------
// Internal legacy name: Building = a "Site" in every user-facing label.
// Table/column names stay unchanged so existing installs keep their data.

@Entity(tableName = "buildings")
data class Building(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val address: String = "",
    val type: String = "House",
    val ownerName: String = "",
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val mapsUrl: String = "",
    val photoPath: String = "",
    val pinned: Boolean = false,
    /** Recycle Bin: non-null = deleted, auto-purged after 30 days. */
    val deletedAt: Long? = null
)

/** A structural member or a room, e.g. "Column C1", "Beam B2", "Room 101". */
@Entity(
    tableName = "members",
    foreignKeys = [ForeignKey(
        entity = Building::class, parentColumns = ["id"],
        childColumns = ["buildingId"], onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("buildingId")]
)
data class Member(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val buildingId: Long,
    val name: String,
    val type: String = "Room",
    val floor: String = "",
    val notes: String = "",
    /** Building / block inside the site, e.g. "Main Building". Hierarchy: Site > Building/Floor > Element/Member. */
    @ColumnInfo(defaultValue = "") val block: String = "",
    val deletedAt: Long? = null
)

@Entity(
    tableName = "photo_records",
    foreignKeys = [ForeignKey(
        entity = Building::class, parentColumns = ["id"],
        childColumns = ["buildingId"], onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("buildingId")]
)
data class PhotoRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val buildingId: Long,
    val memberId: Long? = null,
    val photoPath: String,
    val date: Long,
    val note: String = "",
    val deletedAt: Long? = null
)

@Entity(
    tableName = "crack_records",
    foreignKeys = [ForeignKey(
        entity = Building::class, parentColumns = ["id"],
        childColumns = ["buildingId"], onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("buildingId")]
)
data class CrackRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val buildingId: Long,
    val memberId: Long? = null,
    val title: String,
    val location: String = "",
    val closePhotoPath: String = "",
    val widePhotoPath: String = "",
    val date: Long,
    val widthMm: Double? = null,
    /** Comma-separated serious-sign checklist labels that were ticked. */
    val seriousSigns: String = "",
    val note: String = "",
    val engineerRemark: String = "",
    val repeatDate: Long? = null,
    val done: Boolean = false,
    val deletedAt: Long? = null
)

/** One entry in a crack's history timeline. */
@Entity(
    tableName = "crack_updates",
    foreignKeys = [ForeignKey(
        entity = CrackRecord::class, parentColumns = ["id"],
        childColumns = ["crackId"], onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("crackId")]
)
data class CrackUpdate(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val crackId: Long,
    val date: Long,
    val note: String = "",
    val widthMm: Double? = null,
    val photoPath: String = ""
)

/** One concrete pour / batch. */
@Entity(
    tableName = "pours",
    foreignKeys = [ForeignKey(
        entity = Building::class, parentColumns = ["id"],
        childColumns = ["buildingId"], onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("buildingId")]
)
data class Pour(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val buildingId: Long,
    val title: String,
    val grade: String = "M25",
    val castingDate: Long,
    /** Free text, e.g. "Slab S1, Beam B2". memberId optionally links one member. */
    val membersText: String = "",
    val memberId: Long? = null,
    val notes: String = "",
    val deletedAt: Long? = null
)

/** A cube sample planned for one test age (7 days, 28 days, ...). */
@Entity(
    tableName = "samples",
    foreignKeys = [ForeignKey(
        entity = Pour::class, parentColumns = ["id"],
        childColumns = ["pourId"], onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("pourId")]
)
data class Sample(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val pourId: Long,
    val label: String,
    val plannedAgeDays: Int,
    val plannedDate: Long
)

@Entity(
    tableName = "specimens",
    foreignKeys = [ForeignKey(
        entity = Sample::class, parentColumns = ["id"],
        childColumns = ["sampleId"], onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("sampleId")]
)
data class Specimen(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sampleId: Long,
    val label: String,
    val resultMpa: Double? = null,
    val testedDate: Long? = null
)

/** One simple progress note inside a site (date + text). */
@Entity(
    tableName = "progress_notes",
    foreignKeys = [ForeignKey(
        entity = Building::class, parentColumns = ["id"],
        childColumns = ["buildingId"], onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("buildingId")]
)
data class ProgressNote(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val buildingId: Long,
    val date: Long,
    val note: String,
    val done: Boolean = false,
    val pinned: Boolean = false,
    val deletedAt: Long? = null
)

@Entity(tableName = "reminders", indices = [Index("buildingId")])
data class Reminder(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val buildingId: Long? = null,
    val title: String,
    val date: Long,
    val note: String = "",
    val done: Boolean = false,
    val deletedAt: Long? = null
)

/** One generated report PDF kept in local history (file in app-private reports/). */
@Entity(
    tableName = "report_records",
    foreignKeys = [ForeignKey(
        entity = Building::class, parentColumns = ["id"],
        childColumns = ["buildingId"], onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("buildingId")]
)
data class ReportRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val buildingId: Long,
    val siteName: String,
    val fileName: String,
    val filePath: String,
    val createdAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)

// ---------- DAO ----------

@Dao
interface InSitErDao {
    @Query("SELECT * FROM buildings WHERE deletedAt IS NULL ORDER BY name")
    fun buildings(): Flow<List<Building>>
    @Insert suspend fun insertBuilding(b: Building): Long
    @Update suspend fun updateBuilding(b: Building)
    @Delete suspend fun deleteBuilding(b: Building)

    @Query("SELECT * FROM members WHERE deletedAt IS NULL ORDER BY buildingId, name")
    fun members(): Flow<List<Member>>
    @Insert suspend fun insertMember(m: Member): Long
    @Update suspend fun updateMember(m: Member)
    @Delete suspend fun deleteMember(m: Member)
    // Orphan guard: deleting a member must not leave dangling memberId refs.
    @Query("UPDATE photo_records SET memberId = NULL WHERE memberId = :memberId")
    suspend fun clearPhotoMember(memberId: Long)
    @Query("UPDATE crack_records SET memberId = NULL WHERE memberId = :memberId")
    suspend fun clearCrackMember(memberId: Long)
    @Query("UPDATE pours SET memberId = NULL WHERE memberId = :memberId")
    suspend fun clearPourMember(memberId: Long)

    @Query("SELECT * FROM photo_records WHERE deletedAt IS NULL ORDER BY date DESC")
    fun photos(): Flow<List<PhotoRecord>>
    @Insert suspend fun insertPhoto(p: PhotoRecord): Long
    @Delete suspend fun deletePhoto(p: PhotoRecord)

    @Query("SELECT * FROM crack_records WHERE deletedAt IS NULL ORDER BY date DESC")
    fun cracks(): Flow<List<CrackRecord>>
    @Insert suspend fun insertCrack(c: CrackRecord): Long
    @Update suspend fun updateCrack(c: CrackRecord)
    @Delete suspend fun deleteCrack(c: CrackRecord)

    @Query("SELECT * FROM crack_updates ORDER BY date DESC")
    fun crackUpdates(): Flow<List<CrackUpdate>>
    @Insert suspend fun insertCrackUpdate(u: CrackUpdate): Long
    @Delete suspend fun deleteCrackUpdate(u: CrackUpdate)

    @Query("SELECT * FROM pours WHERE deletedAt IS NULL ORDER BY castingDate DESC")
    fun pours(): Flow<List<Pour>>
    @Insert suspend fun insertPour(p: Pour): Long
    @Update suspend fun updatePour(p: Pour)
    @Delete suspend fun deletePour(p: Pour)

    @Query("SELECT * FROM samples ORDER BY plannedDate")
    fun samples(): Flow<List<Sample>>
    @Insert suspend fun insertSample(s: Sample): Long
    @Delete suspend fun deleteSample(s: Sample)

    @Query("SELECT * FROM specimens ORDER BY sampleId, label")
    fun specimens(): Flow<List<Specimen>>
    @Insert suspend fun insertSpecimen(s: Specimen): Long
    @Update suspend fun updateSpecimen(s: Specimen)
    @Delete suspend fun deleteSpecimen(s: Specimen)

    @Query("SELECT * FROM progress_notes WHERE deletedAt IS NULL ORDER BY date DESC")
    fun progressNotes(): Flow<List<ProgressNote>>
    @Insert suspend fun insertProgressNote(n: ProgressNote): Long
    @Update suspend fun updateProgressNote(n: ProgressNote)
    @Delete suspend fun deleteProgressNote(n: ProgressNote)

    @Query("SELECT * FROM reminders WHERE deletedAt IS NULL ORDER BY date")
    fun reminders(): Flow<List<Reminder>>
    @Insert suspend fun insertReminder(r: Reminder): Long
    @Update suspend fun updateReminder(r: Reminder)
    @Delete suspend fun deleteReminder(r: Reminder)

    @Query("SELECT * FROM report_records WHERE deletedAt IS NULL ORDER BY createdAt DESC")
    fun reports(): Flow<List<ReportRecord>>
    @Insert suspend fun insertReport(r: ReportRecord): Long
    @Update suspend fun updateReport(r: ReportRecord)
    @Delete suspend fun deleteReport(r: ReportRecord)

    // Recycle Bin (soft-deleted rows, purged after 30 days).
    @Query("SELECT * FROM buildings WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun binBuildings(): Flow<List<Building>>
    @Query("SELECT * FROM members WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun binMembers(): Flow<List<Member>>
    @Query("SELECT * FROM photo_records WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun binPhotos(): Flow<List<PhotoRecord>>
    @Query("SELECT * FROM crack_records WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun binCracks(): Flow<List<CrackRecord>>
    @Query("SELECT * FROM pours WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun binPours(): Flow<List<Pour>>
    @Query("SELECT * FROM progress_notes WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun binNotes(): Flow<List<ProgressNote>>
    @Query("SELECT * FROM reminders WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun binReminders(): Flow<List<Reminder>>
    @Query("SELECT * FROM report_records WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun binReports(): Flow<List<ReportRecord>>
    @Update suspend fun updatePhoto(p: PhotoRecord)
    @Query("DELETE FROM buildings WHERE deletedAt IS NOT NULL AND deletedAt < :cut")
    suspend fun purgeBuildings(cut: Long)
    @Query("DELETE FROM members WHERE deletedAt IS NOT NULL AND deletedAt < :cut")
    suspend fun purgeMembers(cut: Long)
    @Query("DELETE FROM photo_records WHERE deletedAt IS NOT NULL AND deletedAt < :cut")
    suspend fun purgePhotos(cut: Long)
    @Query("DELETE FROM crack_records WHERE deletedAt IS NOT NULL AND deletedAt < :cut")
    suspend fun purgeCracks(cut: Long)
    @Query("DELETE FROM pours WHERE deletedAt IS NOT NULL AND deletedAt < :cut")
    suspend fun purgePours(cut: Long)
    @Query("DELETE FROM progress_notes WHERE deletedAt IS NOT NULL AND deletedAt < :cut")
    suspend fun purgeNotes(cut: Long)
    @Query("DELETE FROM reminders WHERE deletedAt IS NOT NULL AND deletedAt < :cut")
    suspend fun purgeReminders(cut: Long)
    @Query("DELETE FROM report_records WHERE deletedAt IS NOT NULL AND deletedAt < :cut")
    suspend fun purgeReports(cut: Long)
    @Query("SELECT * FROM crack_records WHERE deletedAt IS NOT NULL") suspend fun binCracksOnce(): List<CrackRecord>
    @Query("SELECT * FROM photo_records WHERE deletedAt IS NOT NULL") suspend fun binPhotosOnce(): List<PhotoRecord>
    @Query("SELECT * FROM progress_notes WHERE deletedAt IS NOT NULL") suspend fun binNotesOnce(): List<ProgressNote>
    @Query("SELECT * FROM members WHERE deletedAt IS NOT NULL") suspend fun binMembersOnce(): List<Member>
    @Query("SELECT * FROM pours WHERE deletedAt IS NOT NULL") suspend fun binPoursOnce(): List<Pour>
    @Query("SELECT * FROM report_records WHERE deletedAt IS NOT NULL") suspend fun binReportsOnce(): List<ReportRecord>
    @Query("SELECT * FROM report_records") suspend fun allReports(): List<ReportRecord>
    @Query("DELETE FROM buildings WHERE deletedAt IS NOT NULL") suspend fun clearBinBuildings()
    @Query("DELETE FROM members WHERE deletedAt IS NOT NULL") suspend fun clearBinMembers()
    @Query("DELETE FROM photo_records WHERE deletedAt IS NOT NULL") suspend fun clearBinPhotos()
    @Query("DELETE FROM crack_records WHERE deletedAt IS NOT NULL") suspend fun clearBinCracks()
    @Query("DELETE FROM pours WHERE deletedAt IS NOT NULL") suspend fun clearBinPours()
    @Query("DELETE FROM progress_notes WHERE deletedAt IS NOT NULL") suspend fun clearBinNotes()
    @Query("DELETE FROM reminders WHERE deletedAt IS NOT NULL") suspend fun clearBinReminders()
    @Query("DELETE FROM report_records WHERE deletedAt IS NOT NULL") suspend fun clearBinReports()

    // Backup export / import (one-shot reads, replace-all writes).
    @Query("SELECT * FROM buildings") suspend fun allBuildings(): List<Building>
    @Query("SELECT * FROM members") suspend fun allMembers(): List<Member>
    @Query("SELECT * FROM photo_records") suspend fun allPhotos(): List<PhotoRecord>
    @Query("SELECT * FROM crack_records") suspend fun allCracks(): List<CrackRecord>
    @Query("SELECT * FROM crack_updates") suspend fun allCrackUpdates(): List<CrackUpdate>
    @Query("SELECT * FROM pours") suspend fun allPours(): List<Pour>
    @Query("SELECT * FROM samples") suspend fun allSamples(): List<Sample>
    @Query("SELECT * FROM specimens") suspend fun allSpecimens(): List<Specimen>
    @Query("SELECT * FROM reminders") suspend fun allReminders(): List<Reminder>
    @Query("SELECT * FROM progress_notes") suspend fun allProgressNotes(): List<ProgressNote>

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertBuildings(list: List<Building>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertMembers(list: List<Member>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertPhotos(list: List<PhotoRecord>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertCracks(list: List<CrackRecord>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertCrackUpdates(list: List<CrackUpdate>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertPours(list: List<Pour>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertSamples(list: List<Sample>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertSpecimens(list: List<Specimen>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertReminders(list: List<Reminder>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertProgressNotes(list: List<ProgressNote>)

    @Query("DELETE FROM reminders") suspend fun clearReminders()
    @Query("DELETE FROM progress_notes") suspend fun clearProgressNotes()
    @Query("DELETE FROM specimens") suspend fun clearSpecimens()
    @Query("DELETE FROM samples") suspend fun clearSamples()
    @Query("DELETE FROM pours") suspend fun clearPours()
    @Query("DELETE FROM crack_updates") suspend fun clearCrackUpdates()
    @Query("DELETE FROM crack_records") suspend fun clearCracks()
    @Query("DELETE FROM photo_records") suspend fun clearPhotos()
    @Query("DELETE FROM members") suspend fun clearMembers()
    @Query("DELETE FROM buildings") suspend fun clearBuildings()
}

@Database(
    entities = [
        Building::class, Member::class, PhotoRecord::class, CrackRecord::class,
        CrackUpdate::class, Pour::class, Sample::class, Specimen::class, Reminder::class,
        ProgressNote::class, ReportRecord::class
    ],
    version = 9,
    exportSchema = false
)
abstract class InSitErDatabase : RoomDatabase() {
    abstract fun dao(): InSitErDao

    companion object {
        @Volatile private var instance: InSitErDatabase? = null
        fun get(context: Context): InSitErDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    InSitErDatabase::class.java,
                    "insiter.db"
                ).addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6, MIGRATION_6_7, MIGRATION_7_8, MIGRATION_8_9).build().also { instance = it }
            }
    }
}

/** v1 -> v2: adds progress notes and member building/block. Existing site data is untouched. */
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS `progress_notes` (" +
                "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "`buildingId` INTEGER NOT NULL, " +
                "`date` INTEGER NOT NULL, " +
                "`note` TEXT NOT NULL, " +
                "FOREIGN KEY(`buildingId`) REFERENCES `buildings`(`id`) " +
                "ON UPDATE NO ACTION ON DELETE CASCADE)"
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_progress_notes_buildingId` " +
                "ON `progress_notes` (`buildingId`)"
        )
        db.execSQL(
            "ALTER TABLE `members` ADD COLUMN `block` TEXT NOT NULL DEFAULT ''"
        )
    }
}

/** v2 -> v3: optional Google Maps location link per site. */
val MIGRATION_2_3 = object : Migration(2, 3) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE `buildings` ADD COLUMN `mapsUrl` TEXT NOT NULL DEFAULT ''")
    }
}

/** v3 -> v4: optional site photo path. */
val MIGRATION_3_4 = object : Migration(3, 4) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE `buildings` ADD COLUMN `photoPath` TEXT NOT NULL DEFAULT ''")
    }
}

/** v4 -> v5: Notes & Tasks done tick. */
val MIGRATION_4_5 = object : Migration(4, 5) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE `progress_notes` ADD COLUMN `done` INTEGER NOT NULL DEFAULT 0")
    }
}

/** v5 -> v6: Recycle Bin soft-delete column on deletable tables. */
val MIGRATION_5_6 = object : Migration(5, 6) {
    override fun migrate(db: SupportSQLiteDatabase) {
        for (t in listOf("buildings", "members", "photo_records", "crack_records",
            "pours", "progress_notes", "reminders")) {
            db.execSQL("ALTER TABLE `$t` ADD COLUMN `deletedAt` INTEGER")
        }
    }
}

/** v6 -> v7: generated report PDF history list. */
val MIGRATION_6_7 = object : Migration(6, 7) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS `report_records` (" +
                "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "`buildingId` INTEGER NOT NULL, " +
                "`siteName` TEXT NOT NULL, " +
                "`fileName` TEXT NOT NULL, " +
                "`filePath` TEXT NOT NULL, " +
                "`createdAt` INTEGER NOT NULL, " +
                "`deletedAt` INTEGER, " +
                "FOREIGN KEY(`buildingId`) REFERENCES `buildings`(`id`) " +
                "ON UPDATE NO ACTION ON DELETE CASCADE)"
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_report_records_buildingId` " +
                "ON `report_records` (`buildingId`)"
        )
    }
}

/** v7 -> v8: pin a note/task to the site dashboard. */
val MIGRATION_7_8 = object : Migration(7, 8) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE `progress_notes` ADD COLUMN `pinned` INTEGER NOT NULL DEFAULT 0")
    }
}

/** v8 -> v9: pin a site to the top of My Sites (like Feed pin). */
val MIGRATION_8_9 = object : Migration(8, 9) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE `buildings` ADD COLUMN `pinned` INTEGER NOT NULL DEFAULT 0")
    }
}
