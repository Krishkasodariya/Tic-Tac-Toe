package com.example.tic_tac_toe;

import android.content.Intent;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView button;
    EditText playerone, playertwo;
    static String strone, strtwo;
    Animation animation;
    LinearLayout lin2,lin3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.activity_main );
        Vibrator vibrate= (Vibrator) getSystemService( VIBRATOR_SERVICE );

        button = findViewById( R.id.button );
        playerone = findViewById( R.id.playerone );
        playertwo = findViewById( R.id.playertwo );
        lin2=findViewById( R.id.lin2 );
        lin3=findViewById( R.id.lin3 );


        button.setOnClickListener( new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                strone = playerone.getText().toString();
                strtwo = playertwo.getText().toString();

                if (strone.trim().isEmpty()){
                    animation= AnimationUtils.loadAnimation( MainActivity.this,R.anim.anim_vibrate );
                    lin2.startAnimation( animation );
                    animation.setDuration( 10 );
                    //lin2.setBackgroundResource( R.drawable.customize_tic_bk );
                    vibrate.vibrate( 500 );

                }
                else if (strtwo.trim().isEmpty()){
                    animation= AnimationUtils.loadAnimation( MainActivity.this,R.anim.anim_vibrate );
                    lin3.startAnimation( animation );
                    animation.setDuration( 10 );
                    //lin3.setBackgroundResource( R.drawable.customize_tic_bk );
                    vibrate.vibrate( 500 );

                }
                else {

                    Intent intent = new Intent( MainActivity.this, Game_activity.class );
                    intent.putExtra( "textone",strone );
                    intent.putExtra( "texttwo",strtwo );
                    startActivity( intent );

                }


            }
        } );

        playerone.addTextChangedListener( new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                playerone.setBackgroundResource( R.drawable.tic_bk );
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        } );

        playertwo.addTextChangedListener( new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                playertwo.setBackgroundResource( R.drawable.tic_bk );
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        } );


    }
}