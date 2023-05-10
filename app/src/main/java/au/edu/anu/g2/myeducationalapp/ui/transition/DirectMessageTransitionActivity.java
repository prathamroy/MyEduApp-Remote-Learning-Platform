package au.edu.anu.g2.myeducationalapp.ui.transition;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.p2p.DirectMessageActivity;

public class DirectMessageTransitionActivity extends AppCompatActivity {
    private View msgAnimation;
    private Runnable runnable;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_direct_message_transition);
        msgAnimation = findViewById(R.id.msgAnimation);
        runnable = new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(DirectMessageTransitionActivity.this, DirectMessageActivity.class);
                startActivity(intent);
                finish();
            }
        };
        msgAnimation.postDelayed(runnable, 3000);
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        msgAnimation.removeCallbacks(runnable);
    }
}
