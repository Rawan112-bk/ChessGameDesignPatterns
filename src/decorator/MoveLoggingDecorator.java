package decorator;

public class MoveLoggingDecorator extends MoveDecorator {

    private final String description;

    public MoveLoggingDecorator(
            MoveAction wrappedAction,
            String description) {

        super(wrappedAction);
        this.description = description;
    }

    @Override
    public void execute() {

        System.out.println("[Chess Move] " + description);

        wrappedAction.execute();

        System.out.println(
                "[Chess Move] Completed: " + description);
    }
}