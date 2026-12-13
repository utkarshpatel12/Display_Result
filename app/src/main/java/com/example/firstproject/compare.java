package com.example.firstproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class compare extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.str_comp);

        EditText S1;
        EditText S2;
        Button submit;
        TextView res1;


        S1 = findViewById(R.id.s1);
        S2 = findViewById(R.id.s2);
        res1 = findViewById(R.id.res1);
        submit = findViewById(R.id.submit);


        submit.setOnClickListener(v -> {
            String str1 = S1.getText().toString().toLowerCase();
            String str2 = S2.getText().toString().toLowerCase();


            if(str1.equals(str2)){
                res1.setText("SAME");
            }
            else{
                res1.setText("Not Same");
            }

        });


    }
}