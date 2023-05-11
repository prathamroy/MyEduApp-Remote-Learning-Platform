package au.edu.anu.g2.myeducationalapp.ui.transition;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;

import au.edu.anu.g2.myeducationalapp.ui.CourseActivity;
import au.edu.anu.g2.myeducationalapp.R;

public class CourseTransitionActivity extends AppCompatActivity {
    private View courseAnimation;
    private Runnable runnable;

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

    // Do not replay the animation when the screen orientation of the phone changes
    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    // When the user quits the splash screen, do not transit into the feature page anymore
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        courseAnimation.removeCallbacks(runnable);
    }
}
