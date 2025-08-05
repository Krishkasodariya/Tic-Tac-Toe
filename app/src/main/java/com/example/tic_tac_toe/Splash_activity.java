package com.example.tic_tac_toe;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;

public class Splash_activity extends AppCompatActivity {
ImageView i1,i2;
Animation animation;
LinearLayout lin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.activity_splash );
        i1=findViewById( R.id.i1 );
        i2=findViewById( R.id.i2 );
        lin=findViewById( R.id.lin );

//        animation= AnimationUtils.loadAnimation( Splash_activity.this,R.anim.anim_vibrate );
//        animation.setDuration( 10 );
//        lin.setAnimation( animation );



        new Handler().postDelayed( new Runnable() {
            @Override
            public void run() {

                Intent intent=new Intent(Splash_activity.this,MainActivity.class);
                startActivity( intent );
                finish();
            }
        },3000 );

    }
}