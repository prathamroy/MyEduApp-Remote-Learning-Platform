package au.edu.anu.g2.myeducationalapp;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.splashscreen.SplashScreen;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;

import java.util.HashMap;
import java.util.logging.Handler;

public class MainActivity extends AppCompatActivity {
    private TextView user, welcome;
    private Button getStarted;

    // Home page of the app to direct to login activity
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SplashScreen.installSplashScreen(MainActivity.this);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        setContentView(R.layout.activity_main);

        //----- loading screen start -----
        welcome = findViewById(R.id.welcome);
        user = findViewById(R.id.user);
        getStarted = findViewById(R.id.getStarted);
        Runnable displayTexts = new Runnable() {
            public void run() {
                welcome.setVisibility(View.VISIBLE);
                user.setVisibility(View.VISIBLE);
                getStarted.setVisibility(View.VISIBLE);
            }
        };
        welcome.postDelayed(displayTexts, 8400);
        //----- loading screen end -------

        SharedPreferences prefs = getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        String email = prefs.getString("email", null);
        String password = prefs.getString("password", null);
        String user = prefs.getString("username", null);

        // Get straight to the dashboard if the user has already logged in
        if (email != null && password != null && user != null) {
            Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            intent.putExtra("user", email);
            startActivity(intent);
        }

        getStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }
        });
    }
}
