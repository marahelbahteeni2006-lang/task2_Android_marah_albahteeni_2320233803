package com.example.dicerollerapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView diceImage = findViewById(R.id.dice_image);
        Button rollButton = findViewById(R.id.roll_button);

        rollButton.setOnClickListener(v -> {
            int randomNumber = new Random().nextInt(6) + 1;

            int drawableResource;
            switch (randomNumber) {
                case 1:
                    drawableResource = R.drawable.dice_1;
                    break;
                case 2:
                    drawableResource = R.drawable.dice_2;
                    break;
                case 3:
                    drawableResource = R.drawable.dice_3;
                    break;
                case 4:
                    drawableResource = R.drawable.dice_4;
                    break;
                case 5:
                    drawableResource = R.drawable.dice_5;
                    break;
                default:
                    drawableResource = R.drawable.dice_6;
                    break;
            }

            diceImage.setImageResource(drawableResource);
        });
    }
}