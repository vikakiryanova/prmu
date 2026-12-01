package com.example.lr_intent;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
private TextView text;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        setTitle("Главный экран");
        text = (TextView)findViewById(R.id.text);
        text.append("onCreate()\n");

    }
    @Override
    public void onRestart() {
        super.onRestart();
        text.append("onRestart()\n");
    }
    @Override
    public void onStart() {
        super.onStart();
        text.append("onStart()\n");
    }
    @Override
    public void onResume() {
        super.onResume();
        text.append("onResume()\n");
    }
    @Override
    public void onPause() {
        super.onPause();
        text.append("onPause()\n");
    }
    @Override
    public void onStop() {
        super.onStop();
        text.append("onStop()\n");
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        text.append("onDestroy()\n");
    }
    @Override
    public void onClick(View Arg0) {
        Intent intent = new Intent();
        intent.setClass(getApplicationContext(), SecondActivity.class);
        startActivity(intent);
    }
}