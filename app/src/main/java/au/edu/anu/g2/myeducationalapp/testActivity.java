package au.edu.anu.g2.myeducationalapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import org.json.JSONException;

import java.io.IOException;

import au.edu.anu.g2.myeducationalapp.data.Course;
import au.edu.anu.g2.myeducationalapp.data.DataManager;

public class testActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test2);

        TextView output = findViewById(R.id.testOutput);

        DataManager dataManager = DataManager.getDataManager(getApplicationContext());

        Button testButton = findViewById(R.id.testButton);
        testButton.setOnClickListener(v -> {
            try {
                output.setText(Course.getCourse("COMP2300", getApplicationContext()).getName());
            } catch (IOException | JSONException e) {
                throw new RuntimeException(e);
            }
        });
    }
}