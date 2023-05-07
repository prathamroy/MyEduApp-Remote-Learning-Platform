package au.edu.anu.g2.myeducationalapp.data;

public class Notification {
    private Class aClass;
    private String title;
    private String content;

    public Notification(Class aClass, String title, String content) {
        this.aClass = aClass;
        this.title = title;
        this.content = content;
    }

    public static void postAnnouncement(User user, Class aClass, String title, String content) {

    }
}
