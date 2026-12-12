package com.example.dbapp

import androidx.lifecycle.LiveData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class WorkoutRepository(private val workoutDao: WorkoutDao) {
    private val coroutineScope = CoroutineScope(Dispatchers.Main)

    val exerciseList: LiveData<List<Exercise>> = workoutDao.getExercises()
    val workoutList: LiveData<List<Workout>> = workoutDao.getWorkouts()
    val setList: LiveData<List<WorkoutSet>> = workoutDao.getWorkoutSets()

    fun addExercise(exercise: Exercise) {
        coroutineScope.launch(Dispatchers.IO) {
            workoutDao.addExercise(exercise)
        }
    }

    fun deleteExercise(id: Int) {
        coroutineScope.launch(Dispatchers.IO) {
            workoutDao.deleteExercise(id)
        }
    }

    fun addWorkout(workout: Workout) {
        coroutineScope.launch(Dispatchers.IO) {
            workoutDao.addWorkout(workout)
        }
    }

    fun deleteWorkout(id: Int) {
        coroutineScope.launch(Dispatchers.IO) {
            workoutDao.deleteWorkout(id)
        }
    }

    fun addWorkoutSet(workoutSet: WorkoutSet) {
        coroutineScope.launch(Dispatchers.IO) {
            workoutDao.addWorkoutSet(workoutSet)
        }
    }

    fun deleteWorkoutSet(id: Int) {
        coroutineScope.launch(Dispatchers.IO) {
            workoutDao.deleteWorkoutSet(id)
        }
    }
}