package au.edu.anu.g2.myeducationalapp.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.User;

public class UserDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_details);

        User user = getIntent().getSerializableExtra("chosen_user", User.class);
        TextView firstNameText = findViewById(R.id.student_first_name);
        TextView lastNameText = findViewById(R.id.student_last_name);
        TextView emailAddress = findViewById(R.id.student_email);
        ImageButton msgButton = findViewById(R.id.p2p_user_button);

        firstNameText.setText(user.getFirstName());
        lastNameText.setText(user.getLastName());
        emailAddress.setText(user.getEmail());
    }
}
