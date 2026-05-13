package com.karunada.vanya.ui.wiki

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karunada.vanya.data.model.WildlifeData
import com.karunada.vanya.data.repository.WikiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WikiViewModel(private val repository: WikiRepository) : ViewModel() {

    private val _wildlifeList = MutableStateFlow<List<WildlifeData>>(emptyList())
    val wildlifeList: StateFlow<List<WildlifeData>> = _wildlifeList.asStateFlow()

    private val _selectedAnimal = MutableStateFlow<WildlifeData?>(null)
    val selectedAnimal: StateFlow<WildlifeData?> = _selectedAnimal.asStateFlow()

    init {
        loadWildlife()
    }

    private fun loadWildlife() {
        viewModelScope.launch {
            repository.getAllWildlife().collect { list ->
                if (list.isEmpty()) {
                    // Seed initial data if Room is empty
                    seedInitialData()
                } else {
                    _wildlifeList.value = list
                }
            }
        }
    }

    fun getAnimalById(id: String) {
        viewModelScope.launch {
            _selectedAnimal.value = repository.getWildlifeById(id)
        }
    }

    private suspend fun seedInitialData() {
        val initialData = listOf(
            WildlifeData(
                id = "1", nameEn = "Tiger", nameKn = "ಹುಲಿ", category = "MAMMALS",
                habitat = "Dense forests and grasslands", diet = "Carnivore (Deer, Wild Boar)",
                status = "Endangered", imageUrl = "🐅", soundUrl = "tiger_roar.mp3",
                funFact = "Tigers are the largest cat species in the world."
            ),
            WildlifeData(
                id = "2", nameEn = "Elephant", nameKn = "ಆನೆ", category = "MAMMALS",
                habitat = "Tropical forests and savannas", diet = "Herbivore (Grass, Bark, Fruits)",
                status = "Endangered", imageUrl = "🐘", soundUrl = "elephant.mp3",
                funFact = "Elephants can communicate through sub-sonic rumbles."
            ),
            WildlifeData(
                id = "3", nameEn = "Lion", nameKn = "ಸಿಂಹ", category = "MAMMALS",
                habitat = "Open woodlands and scrub", diet = "Carnivore (Zebras, Antelopes)",
                status = "Vulnerable", imageUrl = "🦁", soundUrl = "lion_sound.mp3",
                funFact = "A lion's roar can be heard from 8 kilometers away."
            )
        )
        // Note: For a real repo, we would call repository.insertInitialData(initialData)
        // For this demo, we'll just update the state directly if the DB is empty
        _wildlifeList.value = initialData
    }
}
