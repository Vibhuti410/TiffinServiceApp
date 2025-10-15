    package com.example.tiffinserviceapp;

    import androidx.appcompat.app.AppCompatActivity;
    import android.content.Intent;
    import android.os.Bundle;
    import android.view.View;
    import android.widget.Button;
    import android.widget.EditText;
    import android.widget.Toast;

    public class MainActivity extends AppCompatActivity {
        private EditText etUsername, etPassword;
        private Button btnLogin, btnRegister;
        private DatabaseHelper dbHelper;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            etUsername = findViewById(R.id.etUsername);
            etPassword = findViewById(R.id.etPassword);
            btnLogin = findViewById(R.id.btnLogin);
            btnRegister = findViewById(R.id.btnRegister);

            dbHelper = new DatabaseHelper(this);

            btnLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String username = etUsername.getText().toString().trim();
                    String password = etPassword.getText().toString().trim();

                    if (username.isEmpty() || password.isEmpty()) {
                        Toast.makeText(MainActivity.this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
                    } else if (dbHelper.checkUser(username, password)) {
                        String role = dbHelper.getUserRole(username);
                        if (role != null) {
                            if (role.equals("VENDOR")) {
                                startActivity(new Intent(MainActivity.this, VendorHomeActivity.class));
                            } else if (role.equals("CUSTOMER")) {
                                startActivity(new Intent(MainActivity.this, CustomerHomeActivity.class));
                            }
                        } else {
                            Intent intent = new Intent(MainActivity.this, RoleSelectionActivity.class);
                            intent.putExtra("USERNAME", username);
                            startActivity(intent);
                        }
                        finish();
                    } else {
                        Toast.makeText(MainActivity.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            btnRegister.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String username = etUsername.getText().toString().trim();
                    String password = etPassword.getText().toString().trim();

                    if (username.isEmpty() || password.isEmpty()) {
                        Toast.makeText(MainActivity.this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
                    } else {
                        long result = dbHelper.addUser(username, password);
                        if (result != -1) {
                            Toast.makeText(MainActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(MainActivity.this, RoleSelectionActivity.class);
                            intent.putExtra("USERNAME", username);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(MainActivity.this, "Registration Failed", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });
        }
    }