package com.example.dbapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun WorkoutScreen(vm: WorkoutViewModel) {
    val exercises by vm.exerciseList.observeAsState(listOf())
    val workouts by vm.workoutList.observeAsState(listOf())
    val sets by vm.setList.observeAsState(listOf())
    var selectedTab by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    ) {
        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Упражнения") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Тренировки") }
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = { Text("Подходы") }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (selectedTab == 0) {
                OutlinedTextField(
                    value = vm.exerciseName,
                    onValueChange = { vm.exerciseName = it },
                    label = { Text("Название упражнения") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = vm.muscleGroup,
                    onValueChange = { vm.muscleGroup = it },
                    label = { Text("Группа мышц") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(onClick = { vm.addExercise() }) {
                    Text("Добавить упражнение")
                }

                LazyColumn(Modifier.fillMaxWidth()) {
                    items(exercises) { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("${item.id}. ${item.name} (${item.muscleGroup})")
                            Text(
                                text = "Удалить",
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.clickable { vm.deleteExercise(item.id) }
                            )
                        }
                    }
                }
            } else if (selectedTab == 1) {
                OutlinedTextField(
                    value = vm.workoutDate,
                    onValueChange = { vm.workoutDate = it },
                    label = { Text("Дата (ГГГГ-ММ-ДД)") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = vm.workoutNotes,
                    onValueChange = { vm.workoutNotes = it },
                    label = { Text("Заметка (необязательно)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(onClick = { vm.addWorkout() }) {
                    Text("Добавить тренировку")
                }

                LazyColumn(Modifier.fillMaxWidth()) {
                    items(workouts) { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("${item.id}. ${item.date} ${item.notes ?: ""}")
                            Text(
                                text = "Удалить",
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.clickable { vm.deleteWorkout(item.id) }
                            )
                        }
                    }
                }
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = vm.setWorkoutId,
                        onValueChange = { vm.setWorkoutId = it },
                        label = { Text("ID трен.") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = vm.setExerciseId,
                        onValueChange = { vm.setExerciseId = it },
                        label = { Text("ID упр.") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = vm.setWeight,
                        onValueChange = { vm.setWeight = it },
                        label = { Text("Вес (кг)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = vm.setReps,
                        onValueChange = { vm.setReps = it },
                        label = { Text("Повторения") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                }
                Button(onClick = { vm.addWorkoutSet() }) {
                    Text("Добавить подход")
                }

                LazyColumn(Modifier.fillMaxWidth()) {
                    items(sets) { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("${item.id}. Трен #${item.workoutId}, Упр #${item.exerciseId}: ${item.weight} кг x ${item.reps}")
                            Text(
                                text = "Удалить",
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.clickable { vm.deleteWorkoutSet(item.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}