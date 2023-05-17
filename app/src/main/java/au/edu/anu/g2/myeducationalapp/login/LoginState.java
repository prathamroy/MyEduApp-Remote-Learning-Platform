package au.edu.anu.g2.myeducationalapp.login;

/* State design pattern implementation for the login system */

public interface LoginState {
    boolean login(String email, String password, String userID);
    boolean logout();
}
