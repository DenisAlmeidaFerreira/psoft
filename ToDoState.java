public class ToDoState implements State {

    @Override
    public void move(UserStory us, String role) {
        us.setState(new InProgressState());
        System.out.println("US movida para InProgress");
    }

    @Override
    public String getName() {
        return "ToDo";
    }
}
