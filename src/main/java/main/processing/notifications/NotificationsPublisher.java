package main.processing.notifications;

import java.util.ArrayList;
import java.util.List;

public abstract class NotificationsPublisher implements Publisher {
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber subscriber) {
        this.subscribers.add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        this.subscribers.remove(subscriber);
    }

    public void notifySubscribers(String notification) {
        for (Subscriber subscriber : this.subscribers) {
            subscriber.update(notification);
        }
    }
}
