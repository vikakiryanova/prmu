package com.example.inflate;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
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
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        int[] colors = new int[2];
        colors[0] = Color.parseColor("#559966CC");
        colors[1] = Color.parseColor("#55336699");
        String[] names = new String[3];
        String[] professions = new String[3];
        int[] salaries = new int[3];
        names[0] = "Kalyakin";
        names[1] = "Loginov";
        names[2] = "Dedovec";
        professions[0] = "Welder";
        professions[1] = "Designer";
        professions[2] = "Gamer";
        salaries[0] = 2000000;
        salaries[1] = 130000;
        salaries[2] = 50000000;


        LayoutInflater ltInflator = getLayoutInflater();
        LinearLayout linLayout = (LinearLayout)findViewById(R.id.linLayout);

        for (int i = 0; i < names.length; i++) {
            View item = ltInflator.inflate(R.layout.item, linLayout, false);
            TextView tvName = item.findViewById(R.id.tvName);
            tvName.setText(names[i]);
            TextView tvPosition = item.findViewById(R.id.tvPosition);
            tvPosition.setText("Должность: " + professions[i]);
            TextView tvSalary = (TextView) item.findViewById(R.id.tvSalary);
            tvSalary.setText("Оклад: " + String.valueOf(salaries[i]));
            item.getLayoutParams().width = LinearLayout.LayoutParams.MATCH_PARENT;
            item.setBackgroundColor(colors[i%2]);
            linLayout.addView(item);
        }
    }
}