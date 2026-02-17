package uberEats;

public class EmailNotification implements Notification {

    public void send(String msg, String user) {
        System.out.println("SMS to " + user + ": " + msg);
    }
}
