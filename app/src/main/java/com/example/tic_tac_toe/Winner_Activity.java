package com.example.tic_tac_toe;

import static com.example.tic_tac_toe.MainActivity.strone;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class Winner_Activity extends AppCompatActivity {

    TextView xtext;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.activity_winner );

        xtext=findViewById( R.id.xtext );
        xtext.setText( strone );

    }
}