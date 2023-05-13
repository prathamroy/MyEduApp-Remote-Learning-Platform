package au.edu.anu.g2.myeducationalapp.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class StudentActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student);
        LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());

        TextView firstName = findViewById(R.id.student_first_name);
        TextView lastName = findViewById(R.id.student_last_name);
        TextView phoneNumber = findViewById(R.id.student_tel);
        TextView emailAddress = findViewById(R.id.student_email);

        Query query = FirebaseFirestore.getInstance()
                .collection("RegisteredUsers")
                .whereEqualTo("email", loginSystem.getCurrentUser());
        query.get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful()) {
                    QuerySnapshot querySnapshot = task.getResult();
                    if (querySnapshot != null) {
                        DocumentSnapshot documents = querySnapshot.getDocuments().get(0);

                        firstName.setText(documents.getString("firstName"));
                        lastName.setText(documents.getString("lastName"));
                        phoneNumber.setText(documents.getString("phoneNumber"));
                        emailAddress.setText(loginSystem.getCurrentUser());
                    }
                }
            }
        });
    }
}
