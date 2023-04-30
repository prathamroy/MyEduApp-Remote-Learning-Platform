package au.edu.anu.g2.myeducationalapp.p2p;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;

import au.edu.anu.g2.myeducationalapp.R;

public class DirectMessageActivity extends AppCompatActivity {
    private View msgAnimation;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_direct_message);
        msgAnimation = findViewById(R.id.msgAnimation);
        Runnable removeAnimation = new Runnable() {
            public void run() {
                msgAnimation.setVisibility(View.GONE);
            }
        };
        msgAnimation.postDelayed(removeAnimation, 3000);
    }
}