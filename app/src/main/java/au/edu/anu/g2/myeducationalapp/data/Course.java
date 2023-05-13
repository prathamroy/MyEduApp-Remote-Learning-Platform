package au.edu.anu.g2.myeducationalapp.data;

import static android.content.ContentValues.TAG;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Course implements Comparable<Course>, Serializable {
    private final String name;
    private final Discipline discipline;
    private final String code;
    private final int creditPoints;

    public Course(String name, String discipline, String code, int creditPoints) {
        this.name = name;
        this.discipline = Discipline.toDiscipline(discipline);
        this.code = code;
        this.creditPoints = creditPoints;
    }

    /**
     * Given a course code, return the Course object with corresponding name and discipline data.
     * @param code course code
     * @return Course object corresponding to the course code
     */
    public static Course getCourse(String code, Callback callback) {
        final Course[] rtn = {null};
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference docRef = db.collection("Courses").document(code);
        docRef.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {
                        rtn[0] = new Course(
                                document.getString("name"),
                                document.getString("discipline"),
                                document.getString("code"),
                                Objects.requireNonNull(document.getLong("creditPoints")).intValue()
                        );
                        callback.onSuccess(rtn[0]);
                    } else {
                        Log.d(TAG, "No such document");
                        callback.onFailure(new RuntimeException("Document not found"));
                    }
                } else {
                    Log.d(TAG, "get failed with ", task.getException());
                    callback.onFailure(task.getException());
                }
            }
        });
        return rtn[0];
    }

    /**
     * Retrieve a list of all course codes recorded in the database.
     * @return a list of all course codes
     */
    public static List<String> getAllCourseCodes() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        List<String> rtn = new ArrayList<>();
        db.collection("Courses")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                rtn.add(document.getId());
                            }
                        } else {
                            Log.d(TAG, "Error getting documents: ", task.getException());
                        }
                    }
                });
        return rtn;
    }

    /**
     * Retrieve a list of all courses (as Course instances) recorded in the database.
     * @return a list of Course objects
     */
    public static List<Course> getAllCourses() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        List<Course> rtn = new ArrayList<>();
        db.collection("Courses")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                rtn.add(new Course(
                                        document.getString("name"),
                                        document.getString("discipline"),
                                        document.getString("code"),
                                        Objects.requireNonNull(document.getLong("creditPoints")).intValue()
                                ));
                            }
                        } else {
                            Log.d(TAG, "Error getting documents: ", task.getException());
                        }
                    }
                });
        return rtn;
    }

    public String getName() {
        return name;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public String getCode() {
        return code;
    }

    public int getCreditPoints() {
        return creditPoints;
    }

    public String getFullCode() {
        return getDiscipline() + getCode();
    }

    @Override
    public int compareTo(Course o) {
        return this.getFullCode().compareTo(o.getFullCode());
    }

    public enum Discipline {
        MEDN, POPH, HIND, ECON, SCRN, EMDV, LATN, INFS, MUSI, MUSC, SKRT, WARS, MGMT, BUSN, MKTG,
        SCNC, DEMO, STST, INTR, DESN, MEAS, ITAL, ARAB, POGO, ANTH, PERS, JPNS, EMSC, VCPG, CLAS,
        BURM, INDN, ECHI, LING, ARTS, CRIM, TIBN, POLS, MATH, ANCH, ASTR, TURK, DIPL, HIST, SPAN,
        PPEI, STAT, BAPA, PASI, GERM, NSPO, NEUR, PHYS, HLTH, TOKP, COMP, MEDI, HUMN, CHIN, BUSI,
        ANIP, CRWF, POPM, SCOM, SOCY, LANG, PSYC, ARTV, ACST, BIOL, CHMD, CHST, INDG, KORE, VIET,
        PORT, FREN, ARCH, MNGL, BIAN, THES, ENVS, PHIL, GEND, REGN, CHEM, ENGL, MMIB, ASIA, RUSS,
        EURO, CECS, VCUG, HONS, TETM, CBEA, LAWS, EXTN, BPHB, GREK, THAI, SOCR, FINM, EMET, ENGN,
        IDEC, ARTH;

        public static Discipline toDiscipline(String str) {
            switch (str) {
                case "MEDN": return MEDN;
                case "POPH": return POPH;
                case "HIND": return HIND;
                case "ECON": return ECON;
                case "SCRN": return SCRN;
                case "EMDV": return EMDV;
                case "LATN": return LATN;
                case "INFS": return INFS;
                case "MUSI": return MUSI;
                case "MUSC": return MUSC;
                case "SKRT": return SKRT;
                case "WARS": return WARS;
                case "MGMT": return MGMT;
                case "BUSN": return BUSN;
                case "MKTG": return MKTG;
                case "SCNC": return SCNC;
                case "DEMO": return DEMO;
                case "STST": return STST;
                case "INTR": return INTR;
                case "DESN": return DESN;
                case "MEAS": return MEAS;
                case "ITAL": return ITAL;
                case "ARAB": return ARAB;
                case "POGO": return POGO;
                case "ANTH": return ANTH;
                case "PERS": return PERS;
                case "JPNS": return JPNS;
                case "EMSC": return EMSC;
                case "VCPG": return VCPG;
                case "CLAS": return CLAS;
                case "BURM": return BURM;
                case "INDN": return INDN;
                case "ECHI": return ECHI;
                case "LING": return LING;
                case "ARTS": return ARTS;
                case "CRIM": return CRIM;
                case "TIBN": return TIBN;
                case "POLS": return POLS;
                case "MATH": return MATH;
                case "ANCH": return ANCH;
                case "ASTR": return ASTR;
                case "TURK": return TURK;
                case "DIPL": return DIPL;
                case "HIST": return HIST;
                case "SPAN": return SPAN;
                case "PPEI": return PPEI;
                case "STAT": return STAT;
                case "BAPA": return BAPA;
                case "PASI": return PASI;
                case "GERM": return GERM;
                case "NSPO": return NSPO;
                case "NEUR": return NEUR;
                case "PHYS": return PHYS;
                case "HLTH": return HLTH;
                case "TOKP": return TOKP;
                case "COMP": return COMP;
                case "MEDI": return MEDI;
                case "HUMN": return HUMN;
                case "CHIN": return CHIN;
                case "BUSI": return BUSI;
                case "ANIP": return ANIP;
                case "CRWF": return CRWF;
                case "POPM": return POPM;
                case "SCOM": return SCOM;
                case "SOCY": return SOCY;
                case "LANG": return LANG;
                case "PSYC": return PSYC;
                case "ARTV": return ARTV;
                case "ACST": return ACST;
                case "BIOL": return BIOL;
                case "CHMD": return CHMD;
                case "CHST": return CHST;
                case "INDG": return INDG;
                case "KORE": return KORE;
                case "VIET": return VIET;
                case "PORT": return PORT;
                case "FREN": return FREN;
                case "ARCH": return ARCH;
                case "MNGL": return MNGL;
                case "BIAN": return BIAN;
                case "THES": return THES;
                case "ENVS": return ENVS;
                case "PHIL": return PHIL;
                case "GEND": return GEND;
                case "REGN": return REGN;
                case "CHEM": return CHEM;
                case "ENGL": return ENGL;
                case "MMIB": return MMIB;
                case "ASIA": return ASIA;
                case "RUSS": return RUSS;
                case "EURO": return EURO;
                case "CECS": return CECS;
                case "VCUG": return VCUG;
                case "HONS": return HONS;
                case "TETM": return TETM;
                case "CBEA": return CBEA;
                case "LAWS": return LAWS;
                case "EXTN": return EXTN;
                case "BPHB": return BPHB;
                case "GREK": return GREK;
                case "THAI": return THAI;
                case "SOCR": return SOCR;
                case "FINM": return FINM;
                case "EMET": return EMET;
                case "ENGN": return ENGN;
                case "IDEC": return IDEC;
                case "ARTH": return ARTH;
                default: return null;
            }
        }
    }
}
