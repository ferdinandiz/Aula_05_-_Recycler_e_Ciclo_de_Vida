package com.fer.aula05_recyclereciclodevida;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.fer.aula05_recyclereciclodevida.databinding.ItemPokemonBinding;

import java.util.Locale;

public class PokemonViewHolder extends RecyclerView.ViewHolder {
    private final ItemPokemonBinding binding;

    public PokemonViewHolder(ItemPokemonBinding binding) {
        super(binding.getRoot());
        this.binding = binding;
    }

    public void bind(Pokemon pkm, PokemonAdapter.OnPokemonClickListener listener){
        binding.textNumero.setText(
                String.format(
                        Locale.getDefault(),
                        "#%03d",
                        pkm.getNumero()
                )
        );
        binding.textNome.setText(pkm.getNome());
        binding.tipo1.setText(pkm.getTipo1());
        binding.tipo2.setText(pkm.getTipo2());
        binding.textDesc.setText(pkm.getDescricao());
        binding.imagePokemon.setImageResource(pkm.getImagemResId());

        binding.getRoot().setOnClickListener(
                view -> listener.onPokemonClick(pkm)
        );
        binding.getRoot().setOnLongClickListener(
                view -> {
                    int position = getBindingAdapterPosition();
                    if(position != RecyclerView.NO_POSITION){
                        listener.onPokemonLongClick(pkm, position);
                    }
                    return true;
                }
        );

        configurarTipo1(pkm.getTipo1());
        configurarTipo2(pkm.getTipo2());
    }
    private void configurarTipo1(String tipo) {
        binding.tipo1.setText(tipo);
        binding.tipo1.setVisibility(RecyclerView.VISIBLE);
        aplicarCorTipo(binding.tipo1, tipo);
    }
    private void configurarTipo2(String tipo) {
        if(tipo == null || tipo.trim().isEmpty()){
            binding.tipo2.setText("");
            binding.tipo2.setVisibility(View.GONE);
            return;
        }
        binding.tipo2.setText(tipo);
        binding.tipo2.setVisibility(RecyclerView.VISIBLE);
        aplicarCorTipo(binding.tipo2, tipo);
    }

    private void aplicarCorTipo(View view, String tipo) {
        ColorStateList cor = ContextCompat.getColorStateList(
                view.getContext(),
                obterCorTipo(tipo)
        );
        view.setBackgroundTintList(cor);
    }

    private int obterCorTipo(String tipo) {
        if (tipo == null || tipo.isEmpty()){
            return R.color.white;
        }
        switch (tipo){
            case "Fogo":
                return R.color.tipo_fogo;
            case "Água":
                return R.color.tipo_agua;
            case "Planta":
                return R.color.tipo_planta;
            case "Elétrico":
                return R.color.tipo_eletrico;
            case "Fada":
                return R.color.tipo_fada;
            case "Dragão":
                return R.color.tipo_dragao;
            case "Voador":
                return R.color.tipo_voador;
            case "Fantasma":
                return R.color.tipo_fantasma;
            case "Veneno":
                return R.color.tipo_veneno;
            default:
                return R.color.tipo_neutro;
        }
    }

}
