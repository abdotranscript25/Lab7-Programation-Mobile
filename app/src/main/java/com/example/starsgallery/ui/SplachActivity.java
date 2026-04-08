package com.example.starsgallery.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.starsgallery.R;

public class SplachActivity extends AppCompatActivity {

    private ImageView logo;
    private TextView titre;
    private TextView sousTitre;
    private static final int TEMPS_AFFICHAGE = 5000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        logo = findViewById(R.id.logo);
        titre = findViewById(R.id.titre_splash);
        sousTitre = findViewById(R.id.sous_titre_splash);

        logo.animate().rotation(360f).scaleX(0.5f).scaleY(0.5f).setDuration(2000)
                .withEndAction(() -> logo.animate().translationYBy(-250f).setDuration(1500));
        titre.animate().alpha(1f).setDuration(1000).setStartDelay(2500);
        sousTitre.animate().alpha(1f).setDuration(1000).setStartDelay(3000);
        logo.animate().alpha(0f).setDuration(800).setStartDelay(3800);

        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplachActivity.this, ListActivity.class));
            finish();
        }, TEMPS_AFFICHAGE);
    }
}