package com.example.bkconnect;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Animasi fade IN saat pertama buka
        View cardWelcome = findViewById(R.id.cardWelcome);
        AlphaAnimation fadeIn = new AlphaAnimation(0f, 1f);
        fadeIn.setDuration(1000);
        cardWelcome.startAnimation(fadeIn);

        // Tombol Mulai Konsultasi
        Button btnMulai = findViewById(R.id.btnMulai);
        btnMulai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Animasi fade OUT saat tombol ditekan
                AlphaAnimation fadeOut = new AlphaAnimation(1f, 0f);
                fadeOut.setDuration(800);
                fadeOut.setFillAfter(true);

                // Setelah fade selesai, pindah ke halaman utama
                fadeOut.setAnimationListener(new android.view.animation.Animation.AnimationListener() {
                    @Override
                    public void onAnimationStart(android.view.animation.Animation a) {}

                    @Override
                    public void onAnimationEnd(android.view.animation.Animation a) {
                        Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onAnimationRepeat(android.view.animation.Animation a) {}
                });

                // Jalankan fade out pada seluruh layar
                findViewById(android.R.id.content).startAnimation(fadeOut);
            }
        });
    }
}
