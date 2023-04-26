package au.edu.anu.g2.myeducationalapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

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
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        setContentView(R.layout.activity_main);

        /* loading screen starts */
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
        /* loading screen ends */

        // Instantiate the central login system
        LoginSystem.init(getApplicationContext());
        LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());
        Toast.makeText(MainActivity.this, String.valueOf(loginSystem.isLoggedIn()), Toast.LENGTH_SHORT).show();

        // Get straight to the dashboard if the user has already logged in
        if (loginSystem.isLoggedIn()) {
            Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        }

        getStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}
