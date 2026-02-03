public class DoneState implements State {

    @Override
    public void move(UserStory us, String role) {
        System.out.println("US já está em Done. Nada acontece.");
    }

    @Override
    public String getName() {
        return "Done";
    }
}
