package observer;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private List<Observer> observers = new ArrayList<Observer>();
    private String turn;
    private String status;

    public String getTurn() { return turn; }
    public String getStatus() { return status; }

    public void setTurn(String turn) {
        this.turn = turn;
        notifyAllObservers();
    }

    public void setStatus(String status) {
        this.status = status;
        notifyAllObservers();
    }

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void notifyAllObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }
}
