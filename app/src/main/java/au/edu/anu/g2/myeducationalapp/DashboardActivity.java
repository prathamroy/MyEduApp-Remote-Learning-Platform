package au.edu.anu.g2.myeducationalapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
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
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        TextView currentUser = findViewById(R.id.current_user);
        if (user != null) {
            currentUser.setText(user.getEmail());
        }
        if (getIntent().getStringExtra("username") != null) {
            currentUser.setText(getIntent().getStringExtra("username"));
        }

        LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());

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
