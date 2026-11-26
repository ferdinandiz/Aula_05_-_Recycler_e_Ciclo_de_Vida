package com.fer.aula05_recyclereciclodevida;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.fer.aula05_recyclereciclodevida.databinding.ActivityDetalhePokemonBinding;

public class DetalhePokemonActivity extends AppCompatActivity {
    int numero, imagemResId;
    String nome, tipo1, tipo2, descricao;
    private ActivityDetalhePokemonBinding binding;
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetalhePokemonBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Intent intentMainActivity = getIntent();
        numero = intentMainActivity.getIntExtra("numero",-1);
        imagemResId = intentMainActivity.getIntExtra("img",R.drawable.bulbasaur);
        nome = intentMainActivity.getStringExtra("nome");
        tipo1 = intentMainActivity.getStringExtra("tipo1");
        tipo2 = intentMainActivity.getStringExtra("tipo2");
        descricao = intentMainActivity.getStringExtra("descricao");
        if (nome == null || tipo1 == null){
            Toast.makeText(this, "ERRO: Nome ou Tipo inválidos", Toast.LENGTH_SHORT).show();
            finish();
        }
        binding.textNome.setText(nome);
        aplicarCorTexto(binding.TextViewTipo1, tipo1);
        if(tipo2 == null || tipo2.trim().isEmpty()){
            binding.TextViewTipo2.setVisibility(View.GONE);
        } else{
            aplicarCorTexto(binding.TextViewTipo2,tipo2);
        }

        binding.TextViewDescricao.setText(descricao);
        binding.imageView.setImageResource(imagemResId);
        binding.buttonVoltar.setOnClickListener(view -> {
            finish();
        });

    }

    private void aplicarCorTexto(TextView textView, String tipo) {
        textView.setText(tipo);
        textView.setTextColor(getResources().getColor(corTexto(tipo)));
    }

    private int corTexto(String tipo) {
        if (tipo == null || tipo.isEmpty()){
            return R.color.white;
        }
        Toast.makeText(this, tipo, Toast.LENGTH_SHORT).show();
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
