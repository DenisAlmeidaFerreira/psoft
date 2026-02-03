public class ToVerifyState implements State {

    @Override
    public void move(UserStory us, String role) {
        if (!role.equals("SM")) {
            System.out.println("Apenas SM pode aprovar");
            return;
        }
        us.setState(new DoneState());
        System.out.println("US aprovada e movida para Done (DEVs notificados)");
    }

    @Override
    public String getName() {
        return "ToVerify";
    }
}
