public class InProgressState implements State {

    @Override
    public void move(UserStory us, String role) {
        if (!role.equals("DEV")) {
            System.out.println("Apenas DEV pode mover para ToVerify");
            return;
        }
        us.setState(new ToVerifyState());
        System.out.println("US movida para ToVerify (SM notificado)");
    }

    @Override
    public String getName() {
        return "InProgress";
    }
}
