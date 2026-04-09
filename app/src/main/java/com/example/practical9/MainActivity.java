package com.example.practical9;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        EditText e = findViewById(R.id.e);
        Spinner s = findViewById(R.id.s);
        TextView t = findViewById(R.id.t);

        s.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                new String[]{"C-F","F-C"}));

        findViewById(R.id.b).setOnClickListener(v -> {
            double x = Double.parseDouble(e.getText().toString());
            t.setText("" + (s.getSelectedItemPosition()==0 ?
                    (x*9/5+32) : (x-32)*5/9));
        });
    }
}