package au.edu.anu.g2.myeducationalapp.login;

public interface LoginState {
    boolean login(String email, String password, String userID);
    boolean logout();
}
