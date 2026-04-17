package observer;

import java.util.ArrayList;
import java.util.List;

public class PeopleStore implements Subject {
    private final List<Subscriber> subscribers = new ArrayList<>();
    private final List<Person> people = new ArrayList<>();

    @Override
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(Notification notification) {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(notification);
        }
    }

    public void addPerson(Person person) {
        people.add(person);
        notifySubscribers(new Notification("person-added", getState()));
    }

    public void publishInitialState() {
        notifySubscribers(new Notification("initial-state", getState()));
    }

    private PeopleState getState() {
        return new PeopleState(people);
    }
}
