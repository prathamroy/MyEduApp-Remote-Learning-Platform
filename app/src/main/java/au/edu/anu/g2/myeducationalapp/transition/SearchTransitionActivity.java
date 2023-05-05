package au.edu.anu.g2.myeducationalapp.transition;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.SearchActivity;

public class SearchTransitionActivity extends AppCompatActivity {
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_transition);
        final View msgAnimation = findViewById(R.id.searchAnimation);
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SearchTransitionActivity.this, SearchActivity.class);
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
}
