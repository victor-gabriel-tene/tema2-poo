package main.processing.notifications;

/**
 * Defines the Publisher, which should be able to: subscribe, unsubscribe and notifySubscribers.
 * Used to implement the OBSERVER design pattern.
 */
public interface Publisher {
    /**
     * Adds the subscriber to the list.
     * @param subscriber the subscriber to be added.
     */
    void subscribe(Subscriber subscriber);

    /**
     * Removes a subscriber from the list.
     * @param subscriber the subscriber to be removed.
     */
    void unsubscribe(Subscriber subscriber);

    /**
     * Notifies all subscribers using the given notification.
     * @param notification the message sent to all subscribers.
     */
    void notifySubscribers(String notification);
}
