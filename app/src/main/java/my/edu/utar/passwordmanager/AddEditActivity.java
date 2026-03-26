package my.edu.utar.passwordmanager;

import android.content.*;
import android.database.Cursor;
import android.os.Bundle;
import android.text.InputType;
import android.view.MotionEvent;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditActivity extends AppCompatActivity {

    DBHelper db;

    EditText site, username, password;
    EditText pin, securityQuestion, securityAnswer;
    Button saveBtn;

    String id = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        db = new DBHelper(this);

        site = findViewById(R.id.site);
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);

        pin = findViewById(R.id.pin);
        securityQuestion = findViewById(R.id.securityQuestion);
        securityAnswer = findViewById(R.id.securityAnswer);

        saveBtn = findViewById(R.id.saveBtn);

        // Show / Hide password
        password.setOnTouchListener((v, event) -> {
            final int DRAWABLE_END = 2;

            if (event.getAction() == MotionEvent.ACTION_UP) {
                if (event.getRawX() >= (password.getRight()
                        - password.getCompoundDrawables()[DRAWABLE_END].getBounds().width())) {

                    if (password.getInputType() ==
                            (InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD)) {

                        password.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);

                    } else {

                        password.setInputType(InputType.TYPE_CLASS_TEXT |
                                InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    }

                    password.setSelection(password.getText().length());
                    return true;
                }
            }
            return false;
        });

        Intent i = getIntent();

        if (i.hasExtra("id")) {
            id = i.getStringExtra("id");
            loadData(id);
        }

        saveBtn.setOnClickListener(v -> {

            String s = site.getText().toString();
            String u = username.getText().toString();
            String p = password.getText().toString();
            String pinText = pin.getText().toString();
            String question = securityQuestion.getText().toString();
            String answer = securityAnswer.getText().toString();

            if (s.isEmpty() || u.isEmpty() || p.isEmpty() ||
                    pinText.isEmpty() || question.isEmpty() || answer.isEmpty()) {

                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (id == null) {
                db.insert(s, u, p, pinText, question, answer);
            } else {
                db.update(id, s, u, p, pinText, question, answer);
            }

            finish();
        });
    }

    private void loadData(String id) {
        Cursor c = db.getAll();

        while (c.moveToNext()) {
            if (c.getString(0).equals(id)) {

                site.setText(c.getString(1));
                username.setText(c.getString(2));
                password.setText(c.getString(3));
                pin.setText(c.getString(4));
                securityQuestion.setText(c.getString(5));
                securityAnswer.setText(c.getString(6));

                break;
            }
        }

        c.close();
    }
}