package com.example.produktylistview;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;

    private EditText editTextNazwa;
    private EditText editTextCena;

    private Button buttonDod;

    private ArrayList<Produkt> listaProd;

    private ArrayAdapter<Produkt> arrayAdapter;

    private TextView textViewIle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        editTextNazwa = findViewById(R.id.editTextTextPersonName);
        editTextCena = findViewById(R.id.editTextNumberDecimal);

        textViewIle = findViewById(R.id.textView);

        buttonDod = findViewById(R.id.button);

        listaProd = new ArrayList<>();

        listaProd.add(new Produkt("Mleko", 14.99));
        listaProd.add(new Produkt("Płatki owsiane", 7.85));
        listaProd.add(new Produkt("Woda", 1.99));

        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, listaProd);

        ileDostepnych();

        listView.setAdapter(arrayAdapter);

        buttonDod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nazwa = editTextNazwa.getText().toString();
                double cena = Double.parseDouble(editTextCena.getText().toString());

                editTextNazwa.setText("");
                editTextCena.setText("");

                listaProd.add(new Produkt(nazwa, cena));

                ileDostepnych();

                arrayAdapter.notifyDataSetChanged();
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                /*
                Wersja funkcji: 1.0.2

                Funkcja ta jest obsługiwana przez naciśnięcie elementu w ListView.
                Jest on połączony z odpowiadającym mu obiektem klasy Produkt.
                Naciśnięcie elementu zmienia jego atrybut odpowiadający jego dostępności
                z wartości true na false lub odwrotnie.
                ArrayAdapter jest powiadamiany o zmienionym zbiorze danych.

                UPDATE: Wizualne przedstawienie braku dostępności produktu przez
                przekreślenie tekstu
                
                */
                

                if(listaProd.get(i).isCzyDostepny()){
                    listaProd.get(i).setCzyDostepny(false);

                    ((TextView) view).setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                }
                else{
                    listaProd.get(i).setCzyDostepny(true);

                    ((TextView) view).setPaintFlags(0);
                }

                ileDostepnych();

                arrayAdapter.notifyDataSetChanged();
            }
        });

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {

                listaProd.remove(i);

                arrayAdapter.notifyDataSetChanged();

                ileDostepnych();

                return false;
            }
        });

    }


    public void ileDostepnych(){
        int wynik = 0;

        for (Produkt produkt:
             listaProd) {
            if(produkt.isCzyDostepny()){
                wynik++;
            }
        }

        textViewIle.setText("Liczba dostępnych produktów: " + wynik);
    }
}
