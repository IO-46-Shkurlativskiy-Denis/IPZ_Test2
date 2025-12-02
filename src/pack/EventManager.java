package pack;

public class EventManager {
    private static EventManager instance;
    private java.util.List<EventListener> listeners;

    private EventManager() {
        listeners = new java.util.ArrayList<>();
    }

    public static EventManager getInstance() {
        if (instance == null) {
            instance=new EventManager();
        }
        return instance;
    }

    public void subscribe(EventListener eventListener) {
        listeners.add(eventListener);
    }

    public void unsubscribe(EventListener eventListener) {
        listeners.remove(eventListener);
    }

    public void notify(String eventType, String message) {
        for (EventListener listener : listeners) {
            listener.update(eventType, message);
        }
    }
}
