package au.edu.anu.g2.myeducationalapp.data;

public interface Callback {
    void onSuccess(Object obj);
    void onFailure(Exception e);
}
