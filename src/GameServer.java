import java.util.ArrayList;
import java.util.List;

public class GameServer implements Subject {
    private List<Observer> players = new ArrayList<>();

    @Override
    public void attach(Observer o) {
        players.add(o);
    }

    @Override
    public void detach(Observer o) {
        players.remove(o);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer player : players) {
            player.update(message);
        }
    }

    public void newEvent(String message) {
        System.out.println("Server: " + message);
        notifyObservers(message);
    }
}