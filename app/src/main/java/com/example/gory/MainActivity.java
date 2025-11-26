package com.example.gory;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int n;
    String ustawienia;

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
    }
    public void polubienia(View view)
    {
        Button button1 = findViewById(R.id.polub);
        TextView text1 =findViewById(R.id.ilosc);

        String txt = text1.getText().toString();
        n++;
        text1.setText(n + " polubień");
    }
    public void reset(View view)
    {
        Button button2 = findViewById(R.id.usun);
        TextView text1 =findViewById(R.id.ilosc);
        String txt = text1.getText().toString();
        n--;
        text1.setText(n + " polubień");
    }
    public void zapisanie(View view)
    {
        Toast.makeText(this, "Liczba polubień zapisana!", Toast.LENGTH_LONG).show();
    }
    public void ONasIntencja(View view) {
        Intent intent = new Intent(MainActivity.this, Onas.class);
        startActivity(intent);
    }
    public void umow(View view) {
        Intent intent = new Intent(MainActivity.this, Umow.class);
        startActivity(intent);
    }


}