package com.example.galvaoinstalacao;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Menu;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.navigation.NavigationView;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;

import com.example.galvaoinstalacao.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar);
        binding.appBarMain.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                 // mostra click no icone email

                Snackbar.make(view, "clicado no email", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();

                enviarEmail();
            }
        });
        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_principal, R.id.nav_servicos, R.id.nav_clientes,
                R.id.nav_sobre, R.id.nav_contato)
                .setOpenableLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    public void enviarEmail(){
        String celular = "tel: +5563 98445-2359";
        String imagem = "https://eletropoll.com.br/paineis-eletricos/";
        String endereco = "https://www.google.com/maps?q=palmas&um=1&ie=UTF-8&sa=X&ved=2ahUKEwi04OqQ0pj1AhXFppUCHQISBo4Q_AUoAXoECAIQAw";

        //Chamar chamadas...
        // Intent intent = new Intent( Intent.ACTION_DIAL, Uri.parse(celular) );
        //Chamar imagem
       // Intent intent = new Intent( Intent.ACTION_VIEW, Uri.parse(imagem) );
        //Chamar mapa
       // Intent intent = new Intent( Intent.ACTION_VIEW, Uri.parse(endereco) );

        //startActivity( intent);

        Intent intent =  new Intent(Intent.ACTION_SEND);

        intent.putExtra( Intent.EXTRA_EMAIL, new String[] {"contatogalvaoinstalacao@gmail.com"});
        intent.putExtra( Intent.EXTRA_SUBJECT, "Contato pelo");
        intent.putExtra( Intent.EXTRA_TEXT, "Mensagem automática");


        //Compartilhar Email
        intent.setType("message/rfc822");


        /*
        //Compartilhar todos App
        intent.setType("text/plain");
        /*

         /*
        //Compartilha com imagen
        intent.setType("image/*");
        */


        startActivity( Intent.createChooser(intent, "Compartilhar"));


    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }
}