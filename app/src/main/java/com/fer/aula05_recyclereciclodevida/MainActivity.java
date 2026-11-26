package com.fer.aula05_recyclereciclodevida;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.fer.aula05_recyclereciclodevida.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    Boolean modoGrade = false;

    PokemonAdapter adapter;

    private static final String TAG = "CicloMainActivity";

    private Pokemon criarPokemonDemonstrativo(){
        return new Pokemon(143, "Snorlax", "normal","","Este Pokémon glutão come constantemente, exceto quando está dormindo. Ele devora quase 400 quilos de comida por dia.", R.drawable.snorlax);
    }

    private void atualizarLayoutManager(){
        if(modoGrade){
            binding.recycler.setLayoutManager(new GridLayoutManager(this,3));
            binding.buttonAlternarLayout.setText(R.string.exibir_grade);
        } else {
            binding.recycler.setLayoutManager(new LinearLayoutManager(this));
            binding.buttonAlternarLayout.setText(R.string.exibir_lista);
        }
    }

    private List<Pokemon> criarPokemons() {

        pokemons.add(new Pokemon(1,
                "Bulbasaur",
                "Planta",
                "Veneno",
                "Durante algum tempo após o nascimento, utiliza os nutrientes contidos na semente em suas costas para crescer.",
                R.drawable.bulbasaur));
        pokemons.add(new Pokemon(4,
                "Charmander",
                "Fogo",
                "",
                "A chama em sua cauda demonstra a força de sua energia vital. Se Charmander estiver fraco, a chama também arderá fracamente.",
                R.drawable.charmander));
        pokemons.add(new Pokemon(7,
                "Squirtle",
                "Água",
                "",
                "Após o nascimento, suas costas incham e endurecem, formando uma carapaça. Ela expele uma espuma potente pela boca.",
                R.drawable.squirtle));

        pokemons.add(new Pokemon(25,
                "Pikachu",
                "Elétrico",
                "",
                "Possui pequenas bolsas elétricas em ambas as bochechas. Quando em apuros, este Pokémon descarrega eletricidade.",
                R.drawable.pikachu));

        pokemons.add(new Pokemon(94,
                "Gengar",
                "Fantasma",
                "Veneno",
                "Ele se esconde nas sombras. Dizem que nos cômodos onde Gengar se esconde, a temperatura cai quase 10 graus Fahrenheit.",
                R.drawable.gengar));

        pokemons.add(new Pokemon(258,
                "Mudkip",
                "Água",
                "",
                "Tem a capacidade de esmagar grandes rochas em pedaços. Para descansar, enterra-se na lama no fundo de um rio.",
                R.drawable.mudkip));

        pokemons.add(new Pokemon(384,
                "Rayquaza",
                "Dragão",
                "Voador",
                "Diz-se que Rayquaza viveu por centenas de milhões de anos. Persistem as lendas de como ele pôs fim ao confronto entre Kyogre e Groudon.",
                R.drawable.rayquaza));

        pokemons.add(new Pokemon(778,
                "Mimikyu",
                "Fantasma",
                "Fada",
                "Este Pokémon vive em lugares escuros, intocados pela luz do sol. Quando aparece diante de humanos, ele se esconde sob um pano que se assemelha a um Pikachu.",
                R.drawable.mimikyu));
        return pokemons;
    }

    List<Pokemon> pokemons = new ArrayList<>();

    private void mostrarPokemonClicado(Pokemon pokemon){
        String tipos = pokemon.getTipo1();
        if(pokemon.getTipo2() != null && !pokemon.getTipo2().trim().isEmpty()){
            tipos += " / " + pokemon.getTipo2();
        }

        Toast.makeText(
                this,
                pokemon.getNome()+" - "+tipos,
                Toast.LENGTH_SHORT
        ).show();
    }

    private PokemonAdapter criarAdapter(){
        return new PokemonAdapter(pokemons,
                new PokemonAdapter.OnPokemonClickListener() {
                    @Override
                    public void onPokemonClick(Pokemon pokemon) {
                        abrirDetalhes(pokemon);
                    }
                    @Override
                    public void onPokemonLongClick(Pokemon pokemon,
                        int position){
                        removerPokemon(position);
                    }
                }
        );
    }

    private void removerPokemon(int position){
        pokemons.remove(position);
        adapter.notifyItemRemoved(position);
    }

    private void abrirDetalhes(Pokemon pokemon){
        Intent i = new Intent(this,DetalhePokemonActivity.class);
        i.putExtra("numero",pokemon.getNumero());
        i.putExtra("nome",pokemon.getNome());
        i.putExtra("tipo1",pokemon.getTipo1());
        i.putExtra("tipo2",pokemon.getTipo2());
        i.putExtra("descricao",pokemon.getDescricao());
        i.putExtra("img",pokemon.getImagemResId());
        startActivity(i);
    }

    private static final String STATE_MODO_GRADE = "modo_grade";

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(STATE_MODO_GRADE, modoGrade);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Log.d(TAG, "onCreate");
        criarPokemons();
        adapter = criarAdapter();

        if(savedInstanceState != null){
            modoGrade = savedInstanceState.getBoolean(
                    STATE_MODO_GRADE, false
            );
        }
        atualizarLayoutManager();

        binding.imageButton.setOnClickListener(view -> {
            Pokemon novoPkm = criarPokemonDemonstrativo();
            pokemons.add(novoPkm);
            adapter.notifyItemInserted(pokemons.size()-1);
            binding.recycler.scrollToPosition(pokemons.size()-1);
        });

        binding.buttonAlternarLayout.setOnClickListener(view -> {
            modoGrade = !modoGrade;
            atualizarLayoutManager();
        });

        binding.recycler.setAdapter(adapter);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "OnStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "OnResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "OnPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "OnStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "OnDestroy");
    }
}