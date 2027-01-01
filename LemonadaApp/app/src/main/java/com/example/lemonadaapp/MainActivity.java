package com.example.lemonadaapp;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int currentStep = 1;
    private int squeezeCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageButton lemonButton = findViewById(R.id.lemon_image_button);
        TextView instructionText = findViewById(R.id.lemon_instruction_text);

        lemonButton.setOnClickListener(v -> {
            switch (currentStep) {
                case 1:
                    // الانتقال لمرحلة عصر الليمون وتحديد عدد عشوائي من 2 إلى 4
                    currentStep = 2;
                    squeezeCount = new Random().nextInt(3) + 2;
                    lemonButton.setImageResource(R.drawable.lemon_squeeze);
                    instructionText.setText("Keep tapping the lemon to squeeze it");
                    break;

                case 2:
                    // تقليل عدد الضغطات المتبقية مع كل ضغطة
                    squeezeCount--;
                    if (squeezeCount == 0) {
                        currentStep = 3;
                        lemonButton.setImageResource(R.drawable.lemon_drink);
                        instructionText.setText("Tap the lemonade to drink it");
                    }
                    break;

                case 3:
                    // الانتقال للكاسة الفاضية
                    currentStep = 4;
                    lemonButton.setImageResource(R.drawable.lemon_restart);
                    instructionText.setText("Tap the empty glass to start again");
                    break;

                case 4:
                    // العودة لشجرة الليمون من البداية
                    currentStep = 1;
                    lemonButton.setImageResource(R.drawable.lemon_tree);
                    instructionText.setText("Tap the lemon tree to select a lemon");
                    break;
            }
        });
    }
}