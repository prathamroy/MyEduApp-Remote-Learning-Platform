package au.edu.anu.g2.myeducationalapp.ui.transition;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.ui.StudentActivity;

public class StudentTransitionActivity extends AppCompatActivity {
    private View studentAnimation;
    private Runnable runnable;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_transition);
        studentAnimation = findViewById(R.id.student_animation);
        runnable = new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(StudentTransitionActivity.this, StudentActivity.class);
                startActivity(intent);
                finish();
            }
        };
        studentAnimation.postDelayed(runnable, 3000);
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        studentAnimation.removeCallbacks(runnable);
    }
}
