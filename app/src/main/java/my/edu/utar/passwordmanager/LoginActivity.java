package my.edu.utar.passwordmanager;

import android.content.*;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText pinInput;
    Button loginBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        pinInput = findViewById(R.id.pinInput);
        loginBtn = findViewById(R.id.loginBtn);

        SharedPreferences prefs = getSharedPreferences("login", MODE_PRIVATE);

        loginBtn.setOnClickListener(v -> {

            String input = pinInput.getText().toString();

            if (input.isEmpty()) {
                Toast.makeText(this, "Enter PIN", Toast.LENGTH_SHORT).show();
                return;
            }

            String savedPin = prefs.getString("pin", "");

            if (savedPin.isEmpty()) {
                prefs.edit().putString("pin", input).apply();
                Toast.makeText(this, "PIN Set", Toast.LENGTH_SHORT).show();
            } else {
                if (input.equals(savedPin)) {
                    startActivity(new Intent(this, MainActivity.class));
                    finish();
                } else {
                    Toast.makeText(this, "Wrong PIN", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}