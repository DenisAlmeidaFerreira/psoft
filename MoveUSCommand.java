public class MoveUSCommand implements Command {

    private final UserStory us;
    private final String role;
    private final State previousState;

    public MoveUSCommand(UserStory us, String role) {
        this.us = us;
        this.role = role;
        this.previousState = us == null ? null : null;
    }

    @Override
    public void execute() {
        us.move(role);
    }

    @Override
    public void undo() {
        System.out.println("Undo não permitido para mudança de estado no Scrum");
    }
}
