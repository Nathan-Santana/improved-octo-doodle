package observer;

import java.time.LocalDateTime;

public class Notification {
    private final String type;
    private final PeopleState state;
    private final LocalDateTime createdAt;

    public Notification(String type, PeopleState state) {
        this.type = type;
        this.state = state;
        this.createdAt = LocalDateTime.now();
    }

    public String getType() {
        return type;
    }

    public PeopleState getState() {
        return state;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
