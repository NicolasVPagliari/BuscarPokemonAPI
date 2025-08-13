package com.github.nicolasvpagliari.buscapokemon.data.api

import com.github.nicolasvpagliari.buscapokemon.domain.model.Pokemon

class PokemonRepository(private val api: PokemonAPI) {
    suspend fun getPokemonData(id: Int): Pokemon {
        val response = api.getPokemon(id)

        val name = response.name
//        val details = "Name: ${response.name}, Weight:${response.weight}, Height: ${response.height}"
        val sprites = listOfNotNull(
            response.sprites.frontDefault,
            response.sprites.backDefault,
            response.sprites.frontShiny,
            response.sprites.backShiny
        )
        return Pokemon(id, name, sprites)
    }
}