package com.example.lr_intent;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity implements View.OnClickListener {
    private TextView text;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.second_activity);
        setTitle("Второй экран");
        text = (TextView) findViewById(R.id.text);
        text.append("onCreate()\n");
        SharedPreferences prefs = getSharedPreferences("myLogs", MODE_PRIVATE);
        String savedLog = prefs.getString("log_history", "");
        text.setText(savedLog);
        appendLog("onCreate()\n");
    }

    private void appendLog(String event) {
        text.append(event);
        SharedPreferences prefs = getSharedPreferences("myLogs", MODE_PRIVATE);
        prefs.edit().putString("log_history", text.getText().toString()).apply();
    }
    @Override
    public void onRestart() {
        super.onRestart();
        appendLog("onRestart()\n");
    }

    @Override
    public void onStart() {
        super.onStart();
        appendLog("onStart()\n");
    }

    @Override
    public void onResume() {
        super.onResume();
        appendLog("onResume()\n");
    }

    @Override
    public void onPause() {
        super.onPause();
        appendLog("onPause()\n");
    }

    @Override
    public void onStop() {
        super.onStop();
        appendLog("onStop()\n");
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        appendLog("onDestroy()\n");
    }

    @Override
    public void onClick(View Arg0) {
        Intent intent = new Intent();
        intent.setClass(getApplicationContext(), MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }
}
