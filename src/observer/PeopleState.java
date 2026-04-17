package observer;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class PeopleState {
    private final List<Person> people;

    public PeopleState(List<Person> people) {
        this.people = List.copyOf(people);
    }

    public List<Person> getPeople() {
        return people;
    }

    public Optional<Person> getYoungestPerson() {
        return people.stream().min(Comparator.comparingInt(Person::getAge));
    }

    public Optional<Person> getOldestPerson() {
        return people.stream().max(Comparator.comparingInt(Person::getAge));
    }
}
