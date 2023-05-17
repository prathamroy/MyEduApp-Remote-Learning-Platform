package au.edu.anu.g2.myeducationalapp.login;

/* State design pattern implementation for the login system */

/**
 * @author Alvin
 * @feature Basic feature 1 (login)
 */
public interface LoginState {
    boolean login(String email, String password, String userID);
    boolean logout();
}
