package au.edu.anu.g2.myeducationalapp.data;

import android.content.Context;

import androidx.annotation.Nullable;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * @author Yiran Mao u7416833
 * @feature Basic feature 2 (data persistence)
 */
public class Course implements Comparable<Course>, Serializable {
    // Class fields containing the information about the course
    private final String name;
    private final Discipline discipline;
    private final String code;
    private final int creditPoints;
    private final String college;
    private final String term;
    private final String url;
    private final String courseConvener;

    public Course(String name, String discipline, String code,
                  String college, int creditPoints, String term,
                  String url, String courseConvener) {
        this.name = name;
        this.discipline = Discipline.toDiscipline(discipline);
        this.code = code;
        this.college = college;
        this.creditPoints = creditPoints;
        this.term = term;
        this.url = url;
        this.courseConvener = courseConvener;
    }

    /**
     * Given a course code, return the Course object with corresponding name and discipline data.
     * @param courseCode course code
     * @return Course object corresponding to the course code
     */
    public static Course getCourse(String courseCode, Context context) throws IOException, JSONException {
        // Read the data from the JSON data source
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.getAssets().open("courseData.json")));
        String line;
        StringBuilder stringBuilder = new StringBuilder();
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line);
        }
        reader.close();

        // Parse each entry in the JSON file
        String jsonString = stringBuilder.toString();
        JSONArray jsonArray = new JSONArray(jsonString);
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject course = jsonArray.getJSONObject(i);
            if (course.getString("code").equals(courseCode)) {
                int units;
                try {
                    units = Integer.parseInt(course.getString("units"));
                } catch (NumberFormatException e) {
                    units = 6; // Default value if parsing fails
                }

                return new Course(
                        course.getString("title"),
                        courseCode.substring(0, 4),
                        courseCode.substring(4),
                        course.getString("offered by"),
                        units,
                        course.getString("terms offered"),
                        course.getString("url"),
                        course.getString("convener")
                );
            }
        }
        return null;
    }

    /**
     * Retrieve a list of all course codes recorded in the database.
     * @return a list of all course codes
     */
    public static List<String> getAllCourseCodes(Context context) throws IOException, JSONException {
        // Read the data from the JSON data source
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.getAssets().open("courseData.json")));
        String line;
        StringBuilder stringBuilder = new StringBuilder();
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line);
        }
        reader.close();
        String jsonString = stringBuilder.toString();
        JSONArray jsonArray = new JSONArray(jsonString);
        LinkedList<String> rtn = new LinkedList<>();

        // Parse each entry in the JSON file
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject course = jsonArray.getJSONObject(i);
            rtn.add(course.getString("code"));
        }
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

    public String getCollege() {
        return college;
    }

    public String getCourseConvener() {
        return courseConvener;
    }

    public String getTerm() {
        return term;
    }

    public String getUrl() {
        return url;
    }

    /**
     * Two Course objects are comparable alphabetically by their full course codes.
     * @param o the object to be compared
     * @return a negative integer, zero, or a positive integer if this course is less than, equal
     *         to, or greater than the specified course
     * @throws NullPointerException if the specified course is null
     */
    @Override
    public int compareTo(Course o) {
        return this.getFullCode().compareTo(o.getFullCode());
    }

    /**
     * Indicates whether some other object is equal to this course. Two courses are considered
     * equal if they have the same full code.
     * @param obj the object to compare this course against
     * @return {@code true} if the specified object is equal to this course,
     *         {@code false} otherwise
     */
    @Override
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Course) {
            return this.getFullCode().equals(((Course) obj).getFullCode());
        }
        else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return this.getFullCode().hashCode();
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

        // A map from the string representations of the discipline into their corresponding enums
        private static final Map<String, Discipline> disciplineMap;

        static {
            disciplineMap = new HashMap<>();
            for (Discipline discipline : Discipline.values()) {
                disciplineMap.put(discipline.name(), discipline);
            }
        }

        /**
         * Given a string representation of a discipline, find the corresponding enum.
         * @param str string representation of the discipline
         * @return Discipline enum corresponding to the string
         */
        public static Discipline toDiscipline(String str) {
            return disciplineMap.get(str);
        }
    }
}
