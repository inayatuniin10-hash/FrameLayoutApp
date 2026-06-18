package com.example.framelayoutapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.framelayoutapp.R;

public class MainActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi view
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvMessage = findViewById(R.id.tvMessage);

        // Event tombol login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                // Validasi
                if (email.isEmpty()) {
                    tvMessage.setText("⚠️ Email tidak boleh kosong!");
                    tvMessage.setTextColor(getColor(android.R.color.holo_red_dark));
                    tvMessage.setVisibility(View.VISIBLE);
                }
                else if (password.isEmpty()) {
                    tvMessage.setText("⚠️ Kata sandi tidak boleh kosong!");
                    tvMessage.setTextColor(getColor(android.R.color.holo_red_dark));
                    tvMessage.setVisibility(View.VISIBLE);
                }
                else if (email.equals("admin@example.com") && password.equals("123456")) {
                    tvMessage.setText("✅ Login berhasil! Selamat datang, " + email);
                    tvMessage.setTextColor(getColor(android.R.color.holo_green_dark));
                    tvMessage.setVisibility(View.VISIBLE);

                    // Optional: reset form
                    // etEmail.setText("");
                    // etPassword.setText("");
                }
                else {
                    tvMessage.setText("❌ Login gagal! Email atau kata sandi salah.");
                    tvMessage.setTextColor(getColor(android.R.color.holo_red_dark));
                    tvMessage.setVisibility(View.VISIBLE);
                }
            }
        });
    }
}