package com.example.dbapp

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WorkoutDao {
    @Query("SELECT * FROM exercises")
    fun getExercises(): LiveData<List<Exercise>>

    @Insert
    fun addExercise(exercise: Exercise)

    @Query("DELETE FROM exercises WHERE id = :id")
    fun deleteExercise(id: Int)

    @Query("SELECT * FROM workouts")
    fun getWorkouts(): LiveData<List<Workout>>

    @Insert
    fun addWorkout(workout: Workout)

    @Query("DELETE FROM workouts WHERE id = :id")
    fun deleteWorkout(id: Int)

    @Query("SELECT * FROM workout_sets")
    fun getWorkoutSets(): LiveData<List<WorkoutSet>>

    @Insert
    fun addWorkoutSet(workoutSet: WorkoutSet)

    @Query("DELETE FROM workout_sets WHERE id = :id")
    fun deleteWorkoutSet(id: Int)
}