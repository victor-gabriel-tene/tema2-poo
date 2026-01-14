package main.processing.notifications;

/**
 * Defines the Subscriber, that should be able to receive the notification.
 * Used to implement the OBSERVER design pattern.
 */
public interface Subscriber {
    /**
     * Receives the given notification and adds it to a list.
     * @param notification the received notification.
     */
    void update(String notification);
}
