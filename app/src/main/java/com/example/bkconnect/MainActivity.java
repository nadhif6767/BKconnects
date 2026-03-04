package com.example.bkconnect;

import android.app.AlertDialog;
import android.widget.LinearLayout;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editNama, editKelas, editTopik, editMasalah;
    private Button btnKirim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi input form [cite: 4, 5]
        editNama    = findViewById(R.id.editNama);
        editKelas   = findViewById(R.id.editKelas);
        editTopik   = findViewById(R.id.editTopik);
        editMasalah = findViewById(R.id.editMasalah);
        btnKirim    = findViewById(R.id.btnKirim);
        Button btnChat = findViewById(R.id.btnChat);

        // Inisialisasi tombol kategori [cite: 12, 18, 24, 30]
        LinearLayout btnAkademik = findViewById(R.id.btnAkademik);
        LinearLayout btnKarir = findViewById(R.id.btnKarir);
        LinearLayout btnPribadi = findViewById(R.id.btnPribadi);
        LinearLayout btnDarurat = findViewById(R.id.btnDarurat);

        // Fitur Chat WhatsApp [cite: 6, 7]
        btnChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nomor = "62" + "81225974664";
                String pesan = "Halo, saya ingin konsultasi BK 🙏";
                String url = "https://wa.me/" + nomor + "?text=" + pesan;

                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        // Fitur Kirim Form [cite: 8, 9, 10, 11, 12]
        btnKirim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama    = editNama.getText().toString().trim();
                String kelas   = editKelas.getText().toString().trim();
                String topik   = editTopik.getText().toString().trim();
                String masalah = editMasalah.getText().toString().trim();

                if (nama.isEmpty() || kelas.isEmpty() || topik.isEmpty() || masalah.isEmpty()) {
                    Toast.makeText(MainActivity.this, "⚠️ Harap isi semua kolom!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "✅ Konsultasi terkirim! Terima kasih, " + nama, Toast.LENGTH_LONG).show();
                    editNama.setText("");
                    editKelas.setText("");
                    editTopik.setText("");
                    editMasalah.setText("");
                }
            }
        }); // Tanda ini yang tadi kurang, Sa!

        // Dialog Kategori Akademik [cite: 13, 14, 15, 16]
        btnAkademik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("📚 Academic Consultation")
                        .setMessage("Helping you with study problems, grades, and learning difficulties.\n\nExamples:\n• 'I struggle to focus during online classes'\n• 'My grades are dropping'\n• 'Difficulty understanding math'")
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

        // Dialog Kategori Karir [cite: 19, 20, 21, 22]
        btnKarir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("💼 Career Consultation")
                        .setMessage("Helping you explore career paths and life decisions.\n\nExamples:\n• 'Confused about major'\n• 'Suitability for career'\n• 'Job preparation'")
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

        // Dialog Kategori Pribadi [cite: 25, 26, 27, 28]
        btnPribadi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("🧠 Personal & Social Consultation")
                        .setMessage("Helping you deal with emotions and social relationships.\n\nExamples:\n• 'Anxious/stressed'\n• 'Conflict with friend'\n• 'Feeling lonely'")
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

        // Dialog Kategori Darurat [cite: 31, 32, 33, 34]
        btnDarurat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("🆘 Emergency Help")
                        .setMessage("Immediate support for urgent situations.\n\nExamples:\n• 'Being bullied'\n• 'Unsafe environment'\n• 'Need to talk right now'")
                        .setPositiveButton("OK", null)
                        .show();
            }
        });
    }
}