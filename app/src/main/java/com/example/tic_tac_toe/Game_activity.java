package com.example.tic_tac_toe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Game_activity extends AppCompatActivity implements View.OnClickListener {

    int player_x = 0;
    int player_o = 1;
    int active_player = player_x;
    String strone, strtwo;
    ImageView img1, img2, img3, img4, img5, img6, img7, img8, img9, reset;
    TextView headertext, otext, xtext;
    LinearLayout obk, xbk;
    int[] position = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    boolean gameactive = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.activity_game );

        img1 = findViewById( R.id.img1 );
        img2 = findViewById( R.id.img2 );
        img3 = findViewById( R.id.img3 );
        img4 = findViewById( R.id.img4 );
        img5 = findViewById( R.id.img5 );
        img6 = findViewById( R.id.img6 );
        img7 = findViewById( R.id.img7 );
        img8 = findViewById( R.id.img8 );
        img9 = findViewById( R.id.img9 );
        headertext = findViewById( R.id.headertext );
        otext = findViewById( R.id.otext );
        xtext = findViewById( R.id.xtext );
        obk = findViewById( R.id.obk );
        xbk = findViewById( R.id.xbk );
        reset = findViewById( R.id.reset );


        img1.setOnClickListener( this );
        img2.setOnClickListener( this );
        img3.setOnClickListener( this );
        img4.setOnClickListener( this );
        img5.setOnClickListener( this );
        img6.setOnClickListener( this );
        img7.setOnClickListener( this );
        img8.setOnClickListener( this );
        img9.setOnClickListener( this );


    }

    @Override
    public void onClick(View v) {

        Intent intent = getIntent();
        strone = intent.getStringExtra( "textone" );
        strtwo = intent.getStringExtra( "texttwo" );
        xtext.setText( strone );
        otext.setText( strtwo );

        ImageView btnclick = findViewById( v.getId() );
        int tag = Integer.parseInt( v.getTag().toString() );

        if (!gameactive) {
            return;
        }

        if (position[tag] != -1) {
            return;
        }

        position[tag] = active_player;

        if (active_player == player_x) {
            btnclick.setImageResource( R.drawable.x_24 );
            active_player = player_o;
            headertext.setText( "Trun O" );


        } else {
            btnclick.setImageResource( R.drawable.o_24 );
            active_player = player_x;
            headertext.setText( "Turn X" );

        }

//        if (player_x==){
//            xbk.setBackgroundResource( R.drawable.customize_tic_bk );
//            xbk.setBackgroundResource( R.drawable.tic_bk );
//        }
//        else {
//            obk.setBackgroundResource( R.drawable.customize_tic_bk );
//            obk.setBackgroundResource( R.drawable.tic_bk );
//        }


        checkforwin();


        reset.setOnClickListener( new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                active_player = player_x;
                position = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
                img1.setImageResource( R.drawable.xo_bk );
                img2.setImageResource( R.drawable.xo_bk );
                img3.setImageResource( R.drawable.xo_bk );
                img4.setImageResource( R.drawable.xo_bk );
                img5.setImageResource( R.drawable.xo_bk );
                img6.setImageResource( R.drawable.xo_bk );
                img7.setImageResource( R.drawable.xo_bk );
                img8.setImageResource( R.drawable.xo_bk );
                img9.setImageResource( R.drawable.xo_bk );






                gameactive = true;
            }
        } );

    }

    public void checkforwin() {

        int[][] winningposition = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}, {1, 5, 9}, {3, 5, 7}, {1, 4, 7}, {2, 5, 8}, {3, 6, 9}};

        for (int i = 0; i < 8; i++) {
            int value0 = winningposition[i][0];
            int value1 = winningposition[i][1];
            int value2 = winningposition[i][2];

            if (position[value0] == position[value1] && position[value1] == position[value2]) {
                if (position[value0] != -1) {

                    gameactive = false;

                    if (position[value0] == player_x) {
                        headertext.setText( "X is Winner" );

                        Intent xintent = new Intent( Game_activity.this, Winner_Activity.class );
                        startActivity( xintent );
                    } else {
                        headertext.setText( "O is Winner" );
                        Intent ointent = new Intent( Game_activity.this, owinner_Activity.class );
                        startActivity( ointent );
                    }
                }

            }
        }

    }


}