package au.edu.anu.g2.myeducationalapp.p2p;

/* Observer design pattern for peer-to-peer messaging */

public interface Subject {
    void attachReceiver(String receiver);
    void detachReceiver(String receiver);
    void notifyReceivers();
}
