package au.edu.anu.g2.myeducationalapp.login.exception;

public class NullFirebaseException extends Exception {
    public NullFirebaseException() {
        super("Firebase API is null.");
    }
}
