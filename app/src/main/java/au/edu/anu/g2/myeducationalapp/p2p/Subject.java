package au.edu.anu.g2.myeducationalapp.p2p;

public interface Subject {
    void attachReceiver(String receiver);
    void detachReceiver(String receiver);
    void notifyReceivers();
}
