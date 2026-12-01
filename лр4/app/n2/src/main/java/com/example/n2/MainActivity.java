package com.example.n2;

import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
// Инициализируем компонент
        TextView textView = findViewById(R.id.txtView);
        TextView textView2 = findViewById(R.id.txtView2);

// задаём текст
        textView.setText("Изучаем Android Studio");
// установка фонового цвета
        textView.setBackgroundColor(0xffe8eaf6);
// установка цвета текста
        textView.setTextColor(0xff5c6bc0);
// делаем все буквы заглавными
        textView.setAllCaps(true);
// установка шрифта
        textView.setTypeface(Typeface.create("casual", Typeface.NORMAL));
// устанавливаем высоту текста
        textView.setTextSize(26);
        textView.setBackgroundColor(getResources().getColor(R.color.tvBackground));
        textView2.setText(getResources().getString(R.string.about_text));
        textView2.setBackgroundColor(getResources().getColor(R.color.tvBackground));
        textView2.setTextSize(26);

    }
}