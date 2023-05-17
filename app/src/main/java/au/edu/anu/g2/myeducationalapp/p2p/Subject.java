package au.edu.anu.g2.myeducationalapp.p2p;

/* Observer design pattern for peer-to-peer messaging */

/**
 * @author Divyam
 * @feature [P2P-DM]
 */
public interface Subject {
    void attachReceiver(String receiver);
    void detachReceiver(String receiver);
    void notifyReceivers();
}
