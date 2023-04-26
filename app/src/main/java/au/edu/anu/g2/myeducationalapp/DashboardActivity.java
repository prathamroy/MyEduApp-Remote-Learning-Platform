package au.edu.anu.g2.myeducationalapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import com.google.firebase.auth.FirebaseUser;

import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class DashboardActivity extends AppCompatActivity {
    // Home page of the app to direct to login activity
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // load the logged-in user
        String user = getIntent().getStringExtra("user");
        LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());

        TextView currentUser = findViewById(R.id.current_user);
        currentUser.setText(user);

        // get back to the main activity after logout
        Button logout = findViewById(R.id.logout_button);
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                if (loginSystem != null) {
                    loginSystem.logout(getApplicationContext());
                }
                Toast.makeText(DashboardActivity.this, "Logout successful!", Toast.LENGTH_SHORT).show();
                startActivity(intent);
                finish();
            }
        });
    }
}
