package au.edu.anu.g2.myeducationalapp.transition;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.StudentActivity;

public class StudentTransitionActivity extends AppCompatActivity {
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_transition);
        final View msgAnimation = findViewById(R.id.studentAnimation);
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(StudentTransitionActivity.this, StudentActivity.class);
                startActivity(intent);
                finish();
            }
        };
        msgAnimation.postDelayed(runnable, 3000);
    }
}
