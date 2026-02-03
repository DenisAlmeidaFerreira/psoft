public interface State {
    void move(UserStory us, String role);
    String getName();
}
