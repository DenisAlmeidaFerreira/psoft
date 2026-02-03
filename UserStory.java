public class UserStory {
    private State state;
    private final String title;

    public UserStory(String title) {
        this.title = title;
        this.state = new ToDoState();
    }

    public void setState(State state) {
        this.state = state;
    }

    public void move(String role) {
        state.move(this, role);
    }

    public String getStateName() {
        return state.getName();
    }

    public String getTitle() {
        return title;
    }
}
