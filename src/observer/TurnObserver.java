package observer;

import javax.swing.JLabel;
import java.awt.Color;

public class TurnObserver extends Observer {
    private JLabel turnLabel;

    public TurnObserver(Subject subject, JLabel turnLabel) {
        this.subject = subject;
        this.turnLabel = turnLabel;
        this.subject.attach(this);
    }

    @Override
    public void update() {
        String turn = subject.getTurn();
        if (turn == null) return;
        String displayTurn = turn.substring(0, 1).toUpperCase() + turn.substring(1);
        turnLabel.setText(displayTurn + "'s Turn");

        if (turn.equals("white")) {
            turnLabel.setForeground(Color.BLACK);
        } else {
            turnLabel.setForeground(Color.DARK_GRAY);
        }
    }
}
