package com.example.s72515_lab3task1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private EditText edtName;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edtName = findViewById(R.id.edtName);
        txtResult = findViewById(R.id.txtResult);
    }

    // Method linked to the XML button for "Say Hello"
    public void sayHello(View view) {
        String name = edtName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
        } else {
            txtResult.setText("Hello, " + name + "!");
        }
    }

    // Method to clear EditText and TextView, and show Toast
    public void clearText(View view) {
        edtName.setText("");  // Clears the EditText
        txtResult.setText("");  // Clears the TextView

        // Show a Toast message after 2 seconds
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(MainActivity.this, "Cleared", Toast.LENGTH_SHORT).show();
            }
        }, 2000);  // 2000 milliseconds = 2 seconds
    }
}
