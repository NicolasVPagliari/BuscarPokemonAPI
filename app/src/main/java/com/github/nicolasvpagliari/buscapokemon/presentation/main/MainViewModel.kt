package com.github.nicolasvpagliari.buscapokemon.presentation.main

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.nicolasvpagliari.buscapokemon.data.api.PokemonRepository
import com.github.nicolasvpagliari.buscapokemon.data.api.RetrofitClient
import com.github.nicolasvpagliari.buscapokemon.domain.model.Pokemon
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel : ViewModel() {
    private val repository = PokemonRepository(RetrofitClient.pokemonApi)

    val pokemonResponse = MutableLiveData<Pokemon>()

    fun fetchPokemon(id: Int) {
        viewModelScope.launch {
            val pokemon = repository.getPokemonData(id)
            pokemonResponse.value = pokemon
        }
    }
}