package au.edu.anu.g2.myeducationalapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import au.edu.anu.g2.myeducationalapp.ui.main.ClassFragment;

public class ClassActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_class);
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container, ClassFragment.newInstance())
                    .commitNow();
        }

        TextView className = (TextView)findViewById(R.id.className);
        TextView announcementTitle = (TextView)findViewById(R.id.announcementTitle);
        TextView announcementContent = (TextView)findViewById(R.id.announcementContent);


    }
}