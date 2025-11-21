package com.example.grafwkoscji;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    Button rzuc, reset;
    ImageView imageView7, imageView8, imageView9, imageView10, imageView11;
    TextView textView, textView2;
    List<Integer> zdjeciaKostek = new ArrayList<>();
    List<ImageView> kosci = new ArrayList<>();
    int wynikGry = 0;
    int liczbaPunktow = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        zdjeciaKostek.add(R.drawable.k1);
        zdjeciaKostek.add(R.drawable.k2);
        zdjeciaKostek.add(R.drawable.k3);
        zdjeciaKostek.add(R.drawable.k4);
        zdjeciaKostek.add(R.drawable.k5);
        zdjeciaKostek.add(R.drawable.k6);

        rzuc = findViewById(R.id.rzuc);
        reset = findViewById(R.id.reset);

        textView = findViewById(R.id.textView);
        textView2 = findViewById(R.id.textView2);

        kosci.add(findViewById(R.id.imageView7));
        kosci.add(findViewById(R.id.imageView8));
        kosci.add(findViewById(R.id.imageView9));
        kosci.add(findViewById(R.id.imageView10));
        kosci.add(findViewById(R.id.imageView11));

        rzuc.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        List<Integer> wylosowaneKosci = Losuj();
                        for (int i = 0; i < kosci.size(); i++) {
                            kosci.get(i).setImageResource(zdjeciaKostek.get(wylosowaneKosci.get(i)-1));
                        }
                            liczbaPunktow = LiczeniePnktow(wylosowaneKosci);
                            wynikGry += liczbaPunktow;

                            textView.setText("Wynik Tego losowania: "+String.valueOf(liczbaPunktow));
                            textView2.setText("Wynik Gry: "+String.valueOf(wynikGry));
                    }
                }
        );
        reset.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for(int i = 0; i < kosci.size(); i++){
                            kosci.get(i).setImageResource(R.drawable.question);
                            wynikGry = 0;
                            liczbaPunktow = 0;
                            textView.setText("Wynik Losowania: 0");
                            textView2.setText("Wynik gry: 0");
                        }
                    }
                }
        );

    }
    private static List<Integer> Losuj(){
        Random random = new Random();
        List<Integer> wylosowaneKosci = new ArrayList<>();

        for (int i = 0; i < 5; i++){
            int liczba = random.nextInt(6)+1;
            wylosowaneKosci.add(liczba);
        }

        return wylosowaneKosci;
    }
    private static int LiczeniePnktow(List<Integer> listaKosci){
        int liczbaPunktow = 0;
        for(int i = 1; i <= 6; i++){
            int liczbaWystapien = 0;
            for(int x : listaKosci){
                if(x == i){
                    liczbaWystapien++;
                }
            }
            if(liczbaWystapien>=2){
                liczbaPunktow += liczbaWystapien * i;
            }
        }
        return liczbaPunktow;
    }
}