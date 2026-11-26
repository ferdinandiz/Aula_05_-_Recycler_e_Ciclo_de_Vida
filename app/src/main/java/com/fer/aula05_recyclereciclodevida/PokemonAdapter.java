package com.fer.aula05_recyclereciclodevida;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fer.aula05_recyclereciclodevida.databinding.ItemPokemonBinding;

import java.util.List;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonViewHolder> {

    private final List<Pokemon> pokemons;
    private final OnPokemonClickListener listener;

    public PokemonAdapter(List<Pokemon> pkm, OnPokemonClickListener listener){
        this.pokemons = pkm;
        this.listener = listener;
    }

    public interface OnPokemonClickListener{
        void onPokemonClick(Pokemon pokemon);
        void onPokemonLongClick(Pokemon pokemon, int position);
    }


    @NonNull
    @Override
    public PokemonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPokemonBinding binding = ItemPokemonBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new PokemonViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PokemonViewHolder holder, int position) {
        Pokemon pokemon = pokemons.get(position);
        holder.bind(pokemon, listener);
    }

    @Override
    public int getItemCount() {
        return pokemons.size();
    }
}
