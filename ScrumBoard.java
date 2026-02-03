public class ScrumBoard {

    private static ScrumBoard instance;

    private ScrumBoard() {}

    public static ScrumBoard getInstance() {
        if (instance == null) {
            instance = new ScrumBoard();
        }
        return instance;
    }

    public void showState(UserStory us) {
        System.out.println(us.getTitle() + " -> " + us.getStateName());
    }
}
