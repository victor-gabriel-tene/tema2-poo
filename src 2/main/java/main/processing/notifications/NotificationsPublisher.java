package main.processing.notifications;

import java.util.ArrayList;
import java.util.List;

/**
 * Defines the notifications publisher that manages a list of subscribers.
 * Used to implement the OBSERVER design pattern.
 */
public abstract class NotificationsPublisher implements Publisher {
    private final List<Subscriber> subscribers = new ArrayList<>();

    /**
     * Adds the subscriber to the list.
     * @param subscriber the subscriber to be added.
     */
    public void subscribe(final Subscriber subscriber) {
        this.subscribers.add(subscriber);
    }

    /**
     * Removes a subscriber from the list.
     * @param subscriber the subscriber to be removed.
     */
    public void unsubscribe(final Subscriber subscriber) {
        this.subscribers.remove(subscriber);
    }

    /**
     * Notifies all subscribers using the given notification.
     * @param notification the message sent to all subscribers.
     */
    public void notifySubscribers(final String notification) {
        for (Subscriber subscriber : this.subscribers) {
            subscriber.update(notification);
        }
    }
}
