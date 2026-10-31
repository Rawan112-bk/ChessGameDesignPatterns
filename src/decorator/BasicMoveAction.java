package decorator;

public class BasicMoveAction implements MoveAction {

    private final Runnable action;

    public BasicMoveAction(Runnable action) {
        this.action = action;
    }

    @Override
    public void execute() {
        action.run();
    }
}