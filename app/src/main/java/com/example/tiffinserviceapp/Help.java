package com.example.tiffinserviceapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Help extends AppCompatActivity {

    private EditText nameEditText;
    private EditText emailEditText;
    private EditText messageEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        nameEditText = findViewById(R.id.contact_name);
        emailEditText = findViewById(R.id.contact_email);
        messageEditText = findViewById(R.id.contact_message);
        Button sendButton = findViewById(R.id.contact_send_button);

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendEmail();
            }
        });
    }

    private void sendEmail() {
        String name = nameEditText.getText().toString();
        String email = emailEditText.getText().toString();
        String message = messageEditText.getText().toString();

        String subject = "Support Request from " + name;
        String body = "Name: " + name + "\nEmail: " + email + "\nMessage: " + message;

        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("message/rfc822"); // For email
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"vibhutii2704@gmail.com"}); // Replace with your email
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
        emailIntent.putExtra(Intent.EXTRA_TEXT, body);

        // Check if there's an email app available
        if (emailIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(Intent.createChooser(emailIntent, "Send Email")); // Use chooser for better UX
            // Show success toast message
            Toast.makeText(this, "Email sent successfully!", Toast.LENGTH_SHORT).show();
        } else {
            // Show error toast message if no email app is found
            Toast.makeText(this, "No email client installed.", Toast.LENGTH_SHORT).show();
        }
    }
}
