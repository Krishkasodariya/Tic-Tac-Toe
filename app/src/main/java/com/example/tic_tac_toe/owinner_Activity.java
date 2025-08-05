package com.example.tic_tac_toe;


import static com.example.tic_tac_toe.MainActivity.strtwo;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;

public class owinner_Activity extends AppCompatActivity {

    TextView otext;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.activity_owinner );


        otext=findViewById( R.id.otext );

        otext.setText(strtwo );

    }
}