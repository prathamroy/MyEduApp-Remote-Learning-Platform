package au.edu.anu.g2.myeducationalapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class SearchActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_dashboard);

        View searchCourseButton = findViewById(R.id.search_course_button);
        View searchUserButton = findViewById(R.id.search_user_button);

        searchCourseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SearchActivity.this, SearchCourseActivity.class);
                startActivity(intent);
                finish();
            }
        });

        searchUserButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SearchActivity.this, SearchUserActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
