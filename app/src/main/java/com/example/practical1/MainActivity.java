
package com.example.practical1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText name, word1, word2;
    TextView result;
    Button nameButton, compareButton;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name_box);
        word1 = findViewById(R.id.word_one);
        word2 = findViewById(R.id.word_two);

        result = findViewById(R.id.result);

        nameButton = findViewById(R.id.nameButton);
        compareButton = findViewById(R.id.compareButton);

        nameButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                String text = name.getText().toString();
                result.setText(text);
            }
        });

        compareButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                String text1 = word1.getText().toString();
                String text2 = word2.getText().toString();

                if (text1.equals(text2)) {
                    result.setText("Both strings are same");
                } else {
                    result.setText("Both strings are different");
                }
            }
        });
    }
}
