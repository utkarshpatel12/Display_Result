package com.example.firstproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.disp_val);

        EditText S1;
        Button submit;
        TextView result;




        S1 = findViewById(R.id.input);

        result = findViewById(R.id.res);
        submit = findViewById(R.id.submitbtn);


        submit.setOnClickListener(v -> {
            String str1 = S1.getText().toString().toLowerCase();
            result.setText(str1);

        });


    }
}