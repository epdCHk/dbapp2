package com.example.dbapp

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class WorkoutViewModel(application: Application) : ViewModel() {
    val exerciseList: LiveData<List<Exercise>>
    val workoutList: LiveData<List<Workout>>
    val setList: LiveData<List<WorkoutSet>>
    private val repository: WorkoutRepository

    var exerciseName by mutableStateOf("")
    var muscleGroup by mutableStateOf("")

    var workoutDate by mutableStateOf("")
    var workoutNotes by mutableStateOf("")

    var setWorkoutId by mutableStateOf("")
    var setExerciseId by mutableStateOf("")
    var setWeight by mutableStateOf("")
    var setReps by mutableStateOf("")

    init {
        val db = WorkoutRoomDatabase.getInstance(application)
        val dao = db.workoutDao()
        repository = WorkoutRepository(dao)
        exerciseList = repository.exerciseList
        workoutList = repository.workoutList
        setList = repository.setList
    }

    fun addExercise() {
        if (exerciseName.isNotBlank() && muscleGroup.isNotBlank()) {
            repository.addExercise(Exercise(name = exerciseName, muscleGroup = muscleGroup))
            exerciseName = ""
            muscleGroup = ""
        }
    }

    fun deleteExercise(id: Int) {
        repository.deleteExercise(id)
    }

    fun addWorkout() {
        if (workoutDate.isNotBlank()) {
            val note = if (workoutNotes.isBlank()) null else workoutNotes
            repository.addWorkout(Workout(date = workoutDate, notes = note))
            workoutDate = ""
            workoutNotes = ""
        }
    }

    fun deleteWorkout(id: Int) {
        repository.deleteWorkout(id)
    }

    fun addWorkoutSet() {
        val wId = setWorkoutId.toIntOrNull()
        val eId = setExerciseId.toIntOrNull()
        val weight = setWeight.toDoubleOrNull()
        val reps = setReps.toIntOrNull()
        if (wId != null && eId != null && weight != null && reps != null) {
            repository.addWorkoutSet(
                WorkoutSet(
                    workoutId = wId,
                    exerciseId = eId,
                    weight = weight,
                    reps = reps
                )
            )
            setWeight = ""
            setReps = ""
        }
    }

    fun deleteWorkoutSet(id: Int) {
        repository.deleteWorkoutSet(id)
    }
}

class WorkoutViewModelFactory(val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return WorkoutViewModel(application) as T
    }
}