package com.example.allexampleapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LinearLayoutActivity extends Activity {

    EditText to, subject, message;
    Button send;
//test github cara 1
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.linear_layout);

        to = findViewById(R.id.edit_text_to);
        subject = findViewById(R.id.edit_text_subject);
        message = findViewById(R.id.edit_text_message);
        send = findViewById(R.id.button_send);

        send.setOnClickListener(v -> {
            String toText = to.getText().toString();
            String subjectText = subject.getText().toString();
            String messageText = message.getText().toString();

            Toast.makeText(this,
                    "To: " + toText + "\nSubject: " + subjectText + "\nMessage: " + messageText,
                    Toast.LENGTH_LONG).show();
        });
    }
}
