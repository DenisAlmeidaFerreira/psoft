public class Main {
    public static void main(String[] args) {

        ScrumBoard board = ScrumBoard.getInstance();
        CommandManager manager = new CommandManager();

        UserStory us = new UserStory("Login do sistema");

        board.showState(us);

        manager.execute(new MoveUSCommand(us, "DEV"));
        board.showState(us);

        manager.execute(new MoveUSCommand(us, "DEV"));
        board.showState(us);

        manager.execute(new MoveUSCommand(us, "SM"));
        board.showState(us);
    }
}
