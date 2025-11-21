package com.example.rzutkoscmi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView[] obrazkiKosci;
    private TextView tekstRzut, tekstGra;
    private Button przyciskRzut, przyciskReset;

    private int wynikCalkowity = 0;
    private Random losuj = new Random();

    private int[] obrazkiDoLosowania = {
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        obrazkiKosci = new ImageView[]{
                findViewById(R.id.k1),
                findViewById(R.id.k2),
                findViewById(R.id.k3),
                findViewById(R.id.k4),
                findViewById(R.id.k5)
        };

        tekstRzut = findViewById(R.id.wynik);
        tekstGra = findViewById(R.id.wynikGry);
        przyciskRzut = findViewById(R.id.przyciskRzut);
        przyciskReset = findViewById(R.id.przyciskReset);

        przyciskRzut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rzutKosci();
            }
        });

        przyciskReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetGry();
            }
        });
    }

    private void rzutKosci() {
        int[] wartosciKosci = new int[5];
        int wynikRzutu = 0;
        int[] ileWartosci = new int[7];

        for (int i = 0; i < 5; i++) {
            wartosciKosci[i] = losuj.nextInt(6) + 1;
            ileWartosci[wartosciKosci[i]]++;
            obrazkiKosci[i].setImageResource(obrazkiDoLosowania[wartosciKosci[i] - 1]);
        }

        for (int i = 1; i <= 6; i++) {
            if (ileWartosci[i] >= 2) {
                wynikRzutu += i * ileWartosci[i];
            }
        }

        wynikCalkowity += wynikRzutu;
        aktualizujTekst(wynikRzutu);
    }

    private void resetGry() {
        wynikCalkowity = 0;

        for (ImageView img : obrazkiKosci) {
            img.setImageResource(R.drawable.question);
        }

        tekstRzut.setText("Wynik tego rzutu: 0");
        tekstGra.setText("Wynik gry: 0");
    }

    private void aktualizujTekst(int wynikRzutu) {
        tekstRzut.setText("Wynik tego rzutu: " + wynikRzutu);
        tekstGra.setText("Wynik gry: " + wynikCalkowity);
    }
}
