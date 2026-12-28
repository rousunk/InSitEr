package com.insiter.app.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.insiter.app.domain.Logic
import com.insiter.app.util.AppLanguage
import com.insiter.app.util.AppSettings
import com.insiter.app.util.AppThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import androidx.room.withTransaction

class AppViewModel(app: Application) : AndroidViewModel(app) {
    private val db: InSitErDatabase = InSitErDatabase.get(app)
    val dao: InSitErDao = db.dao()

    // Language + theme: persisted in SharedPreferences, applied instantly.
    private val _language = MutableStateFlow(AppSettings.loadLanguage(app))
    val language: StateFlow<AppLanguage> = _language
    private val _themeMode = MutableStateFlow(AppSettings.loadThemeMode(app))
    val themeMode: StateFlow<AppThemeMode> = _themeMode

    fun setLanguage(language: AppLanguage) {
        _language.value = language
        AppSettings.saveLanguage(getApplication<Application>(), language)
    }

    fun setThemeMode(mode: AppThemeMode) {
        _themeMode.value = mode
        AppSettings.saveThemeMode(getApplication<Application>(), mode)
    }

    private fun <T> FlowList(flow: kotlinx.coroutines.flow.Flow<List<T>>): StateFlow<List<T>> =
        flow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val buildings = FlowList(dao.buildings())
    val members = FlowList(dao.members())
    val photos = FlowList(dao.photos())
    val cracks = FlowList(dao.cracks())
    val crackUpdates = FlowList(dao.crackUpdates())
    val pours = FlowList(dao.pours())
    val samples = FlowList(dao.samples())
    val specimens = FlowList(dao.specimens())
    val reminders = FlowList(dao.reminders())
    val progressNotes = FlowList(dao.progressNotes())

    fun saveBuilding(b: Building) = viewModelScope.launch {
        if (b.id == 0L) dao.insertBuilding(b) else dao.updateBuilding(b)
    }
    fun deleteBuilding(b: Building) = viewModelScope.launch { dao.deleteBuilding(b) }

    fun saveMember(m: Member) = viewModelScope.launch {
        if (m.id == 0L) dao.insertMember(m) else dao.updateMember(m)
    }
    fun deleteMember(m: Member) = viewModelScope.launch {
        db.withTransaction {
            dao.clearPhotoMember(m.id); dao.clearCrackMember(m.id)
            dao.clearPourMember(m.id); dao.deleteMember(m)
        }
    }

    fun addPhoto(p: PhotoRecord) = viewModelScope.launch { dao.insertPhoto(p) }
    fun deletePhoto(p: PhotoRecord) = viewModelScope.launch { dao.deletePhoto(p) }

    fun saveCrack(c: CrackRecord) = viewModelScope.launch {
        if (c.id == 0L) dao.insertCrack(c) else dao.updateCrack(c)
    }
    fun deleteCrack(c: CrackRecord) = viewModelScope.launch { dao.deleteCrack(c) }
    fun addCrackUpdate(u: CrackUpdate) = viewModelScope.launch { dao.insertCrackUpdate(u) }
    fun deleteCrackUpdate(u: CrackUpdate) = viewModelScope.launch { dao.deleteCrackUpdate(u) }

    /** Creates a pour plus 7-day and 28-day samples, 3 specimens each. */
    fun addPourWithSamples(pour: Pour) = viewModelScope.launch {
        db.withTransaction {
        val pourId = dao.insertPour(pour)
        for (age in listOf(7, 28)) {
            val sampleId = dao.insertSample(
                Sample(
                    pourId = pourId,
                    label = "$age-day cubes",
                    plannedAgeDays = age,
                    plannedDate = Logic.plannedDate(pour.castingDate, age)
                )
            )
            for (i in 1..3) {
                dao.insertSpecimen(Specimen(sampleId = sampleId, label = "Cube $i"))
            }
        }
        }
    }
    fun savePour(p: Pour) = viewModelScope.launch { dao.updatePour(p) }
    fun deletePour(p: Pour) = viewModelScope.launch { dao.deletePour(p) }
    fun addSpecimen(sampleId: Long, label: String) = viewModelScope.launch {
        dao.insertSpecimen(Specimen(sampleId = sampleId, label = label))
    }
    fun saveSpecimen(s: Specimen) = viewModelScope.launch {
        // Guard: never store zero/negative/implausible MPa.
        if (s.resultMpa == null || Logic.isValidCubeResult(s.resultMpa)) dao.updateSpecimen(s)
    }
    fun deleteSpecimen(s: Specimen) = viewModelScope.launch { dao.deleteSpecimen(s) }

    fun addProgressNote(n: ProgressNote) = viewModelScope.launch { dao.insertProgressNote(n) }
    fun saveProgressNote(n: ProgressNote) = viewModelScope.launch { dao.updateProgressNote(n) }
    fun deleteProgressNote(n: ProgressNote) = viewModelScope.launch { dao.deleteProgressNote(n) }

    fun saveReminder(r: Reminder) = viewModelScope.launch {
        if (r.id == 0L) dao.insertReminder(r) else dao.updateReminder(r)
    }
    fun deleteReminder(r: Reminder) = viewModelScope.launch { dao.deleteReminder(r) }

    /** Clearly-labelled demo data for presentation. Safe to delete afterwards. */
    fun loadDemoData() = viewModelScope.launch {
        val today = Logic.startOfLocalDay(System.currentTimeMillis())
        val buildingId = dao.insertBuilding(
            Building(
                name = "Demo Site (sample data)",
                address = "Demo address",
                type = "School",
                ownerName = "Demo owner",
                notes = "Sample data loaded from Settings. Delete anytime."
            )
        )
        val memberId = dao.insertMember(
            Member(buildingId = buildingId, name = "Room 101", type = "Room", floor = "Ground", block = "Main Building")
        )
        dao.insertMember(
            Member(buildingId = buildingId, name = "Column C1", type = "Column", floor = "Ground", block = "Main Building")
        )
        dao.insertCrack(
            CrackRecord(
                buildingId = buildingId, memberId = memberId,
                title = "Demo crack near window", location = "Room 101, east wall",
                date = Logic.plannedDate(today, -14), widthMm = 0.3,
                seriousSigns = "Crack is growing",
                note = "Demo record.", repeatDate = today
            )
        )
        val casting = Logic.plannedDate(today, -28)
        val pourId = dao.insertPour(
            Pour(
                buildingId = buildingId, title = "Demo slab pour", grade = "M25",
                castingDate = casting, membersText = "Slab S1", memberId = memberId,
                notes = "Demo record."
            )
        )
        for (age in listOf(7, 28)) {
            val sampleId = dao.insertSample(
                Sample(
                    pourId = pourId, label = "$age-day cubes",
                    plannedAgeDays = age, plannedDate = Logic.plannedDate(casting, age)
                )
            )
            val results = if (age == 7) listOf(17.2, 18.0, 16.8) else listOf(27.1, 26.4, null)
            results.forEachIndexed { index, result ->
                dao.insertSpecimen(
                    Specimen(
                        sampleId = sampleId, label = "Cube ${index + 1}",
                        resultMpa = result,
                        testedDate = if (result != null) Logic.plannedDate(casting, age) else null
                    )
                )
            }
        }
        dao.insertProgressNote(
            ProgressNote(
                buildingId = buildingId, date = today,
                note = "Demo progress note: slab curing started."
            )
        )
        dao.insertReminder(
            Reminder(buildingId = buildingId, title = "Demo: check curing", date = today)
        )
    }
}
