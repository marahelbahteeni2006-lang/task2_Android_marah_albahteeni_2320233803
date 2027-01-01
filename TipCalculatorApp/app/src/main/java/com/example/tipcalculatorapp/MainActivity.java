package com.example.tipcalculatorapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText billEditText;
    private EditText tipPercentEditText;
    private SwitchCompat roundUpSwitch;
    private TextView tipResultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billEditText = findViewById(R.id.bill_amount_edit_text);
        tipPercentEditText = findViewById(R.id.tip_percent_edit_text);
        roundUpSwitch = findViewById(R.id.round_up_switch);
        tipResultText = findViewById(R.id.tip_result_text);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        billEditText.addTextChangedListener(watcher);
        tipPercentEditText.addTextChangedListener(watcher);
        roundUpSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());
    }

    private void calculateTip() {
        String billStr = billEditText.getText().toString();
        String tipStr = tipPercentEditText.getText().toString();

        double bill = billStr.isEmpty() ? 0.0 : Double.parseDouble(billStr);
        double tipPercent = tipStr.isEmpty() ? 0.0 : Double.parseDouble(tipStr);

        double tip = bill * (tipPercent / 100.0);

        if (roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        String formattedTip = NumberFormat.getCurrencyInstance(Locale.US).format(tip);
        tipResultText.setText("Tip Amount: " + formattedTip);
    }
}