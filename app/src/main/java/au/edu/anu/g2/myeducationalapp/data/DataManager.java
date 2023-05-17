package au.edu.anu.g2.myeducationalapp.data;

import static android.content.ContentValues.TAG;

import android.content.Context;
import android.util.Log;

import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;

import org.json.JSONArray;
import org.json.JSONException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * @author Frank
 * @feature Basic feature 2 (data persistence), [FB-Persist]
 */
public class DataManager {
    private static DataManager instance;
    private final Context context;

    public static DataManager getDataManager(Context context) {
        if (instance == null) {
            instance = new DataManager(context);
        }
        return instance;
    }

    public DataManager(Context context) {
        this.context = context;
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        init();
        // Add listener to update local course info
        db.collection("Courses")
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(QuerySnapshot snapshots, FirebaseFirestoreException e) {
                        if (e != null)  {
                            Log.w(TAG, "Listen failed.", e);
                            return;
                        }
                        for (DocumentChange dc : snapshots.getDocumentChanges()) {
                            if (dc.getType() == DocumentChange.Type.MODIFIED) {
                                DocumentSnapshot doc = dc.getDocument();
                                updateCourseInfo(new Course(doc.getString("name"),
                                        doc.getString("discipline"),
                                        doc.getId(),
                                        null,
                                        doc.getLong("creditPoints").intValue(),
                                        null,
                                        null,
                                        null));
                            }
                        }
                    }
                });
        // Add listener to update local user info
        db.collection("Users")
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(QuerySnapshot snapshots, FirebaseFirestoreException e) {
                        if (e != null)  {
                            Log.w(TAG, "Listen failed.", e);
                            return;
                        }
                        for (DocumentChange dc : snapshots.getDocumentChanges()) {
                            if (dc.getType() == DocumentChange.Type.MODIFIED) {
                                DocumentSnapshot doc = dc.getDocument();
                                updateUserInfo(null);
                            }
                        }
                    }
                });
    }

    private void init() {
        if (!context.getFileStreamPath("courseData.json").exists()) return;
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(context.getAssets().open("courseData.json")));
            String line;
            StringBuilder stringBuilder = new StringBuilder();
            while ((line = reader.readLine()) != null) stringBuilder.append(line);
            reader.close();
            BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(
                            context.openFileOutput("courseData.json", Context.MODE_PRIVATE)));
            writer.write(stringBuilder.toString());
            writer.close();
            System.out.println("Initialised courseData.json");
        } catch (IOException e) {
            e.printStackTrace();
            Log.d(TAG, "Failed to open courseData.json for reading");
        }
    }

    private void updateCourseInfo(Course course) {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(context.openFileInput("courseData.json")));
            String line;
            StringBuilder stringBuilder = new StringBuilder();
            while ((line = reader.readLine()) != null) stringBuilder.append(line);
            reader.close();
            String jsonString = stringBuilder.toString();
            JSONArray jsonArray = new JSONArray(jsonString);
            for (int i = 0; i < jsonArray.length(); i++) {
                if (jsonArray.getJSONObject(i).getString("code").equals(course.getCode())) {
                    jsonArray.getJSONObject(i).put("title", course.getName());
                    jsonArray.getJSONObject(i).put("units", course.getCreditPoints());
                }
            }
            BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(
                            context.openFileOutput("courseData.json", Context.MODE_PRIVATE)));
            writer.write(jsonArray.toString());
            writer.close();
            System.out.println("Updated course info for " + course.getCode());
        } catch (IOException e) {
            e.printStackTrace();
            Log.d(TAG, "Failed to open courseData.json for writing");
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private void updateUserInfo(User user) {
        // TODO: update user info
    }
}
