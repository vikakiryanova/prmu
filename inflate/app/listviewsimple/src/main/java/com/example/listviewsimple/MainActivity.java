package com.example.listviewsimple;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        String[] names = new String[3];

        names[0] = "Kalyakin";
        names[1] = "Loginov";
        names[2] = "Dedovec";
        final ArrayList<String> names2 = new ArrayList<>();



        ListView lvMain = (ListView) findViewById(R.id.lvMain);
        EditText editText = (EditText) findViewById(R.id.editText);
        final ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_list_item_1, names2);
        lvMain.setAdapter(adapter);
        editText.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (event.getAction() == KeyEvent.ACTION_DOWN)

                    if (keyCode == KeyEvent.KEYCODE_ENTER)
                    {
                        names2.add(0, editText.getText().toString());
                        adapter.notifyDataSetChanged();
                        editText.setText("");
                        return true;
                    }

                return false;
            }
        });


    }
}