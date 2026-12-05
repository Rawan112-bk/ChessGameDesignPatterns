package observer;

import javax.swing.JLabel;

public class StatusObserver extends Observer {
    private JLabel statusLabel;

    public StatusObserver(Subject subject, JLabel statusLabel) {
        this.subject = subject;
        this.statusLabel = statusLabel;
        this.subject.attach(this);
    }

    @Override
    public void update() {
        String status = subject.getStatus();
        if (status == null) return;
        statusLabel.setText(status);
    }
}
