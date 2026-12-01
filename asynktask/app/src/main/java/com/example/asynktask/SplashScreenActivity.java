package com.example.asynktask;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashScreenActivity extends AppCompatActivity implements LoadingTask.LoadingTaskFinishedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progressBar);
        TextView tvProgress = (TextView) findViewById(R.id.tvProgress);
        // Start your loading
        new LoadingTask(progressBar, tvProgress, this).execute("http://developer.alexanderklimov.ru/android");
    }

    @Override
    public void onTaskFinished() {
        completeSplash();
    }

    private void completeSplash() {
        Intent intent = new Intent(SplashScreenActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}