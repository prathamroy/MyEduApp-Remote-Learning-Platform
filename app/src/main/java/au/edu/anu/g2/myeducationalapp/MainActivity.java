package au.edu.anu.g2.myeducationalapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.google.firebase.auth.FirebaseAuth;

import au.edu.anu.g2.myeducationalapp.data.DataManager;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;
import au.edu.anu.g2.myeducationalapp.ui.DashboardActivity;
import au.edu.anu.g2.myeducationalapp.ui.LoginActivity;

public class MainActivity extends AppCompatActivity {
    private TextView user, welcome;
    private Button getStarted;

    // Home page of the app to direct to login activity
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Display the splash screen intro
        SplashScreen.installSplashScreen(MainActivity.this);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        setContentView(R.layout.activity_main);

        // Initialise the data manager
        DataManager.getDataManager(getApplicationContext());

        /* loading screen starts */
        welcome = findViewById(R.id.welcome);
        user = findViewById(R.id.my_educational_app);
        getStarted = findViewById(R.id.get_started);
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
        LoginSystem.init(FirebaseAuth.getInstance(), getApplicationContext());

        // Get straight to the dashboard if the user has already logged in
        if (LoginSystem.getLoginSystem(getApplicationContext()).isLoggedIn()) {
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

    /**
     * Splash screen should not be replayed when the screen orientation is changed.
     * @param newConfig the new device configuration
     */
    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }
}
