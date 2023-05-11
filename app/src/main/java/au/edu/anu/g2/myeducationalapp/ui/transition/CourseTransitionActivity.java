package au.edu.anu.g2.myeducationalapp.ui.transition;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import au.edu.anu.g2.myeducationalapp.ui.CourseActivity;
import au.edu.anu.g2.myeducationalapp.R;

public class CourseTransitionActivity extends AppCompatActivity {
    private View courseAnimation;
    private Runnable runnable;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_transition);
        courseAnimation = findViewById(R.id.course_animation);
        runnable = new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(CourseTransitionActivity.this, CourseActivity.class);
                startActivity(intent);
                finish();
            }
        };
        courseAnimation.postDelayed(runnable, 3000);
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        courseAnimation.removeCallbacks(runnable);
    }
}
