package au.edu.anu.g2.myeducationalapp.login.exception;

/**
 * @author Alvin
 * @feature Basic feature 1 (login)
 */
public class NullFirebaseException extends Exception {
    public NullFirebaseException() {
        super("Firebase API is null.");
    }
}
