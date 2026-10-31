package decorator;

public abstract class MoveDecorator implements MoveAction {

    protected MoveAction wrappedAction;

    public MoveDecorator(MoveAction wrappedAction) {
        this.wrappedAction = wrappedAction;
    }
}