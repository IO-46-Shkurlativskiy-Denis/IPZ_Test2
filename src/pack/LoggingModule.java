package pack;

public class LoggingModule implements EventListener{
    @Override
    public void update(String eventType, String message) {
        System.out.println("LoggingModule.update");
        System.out.println(eventType + ": " + message);
        System.out.println("___________________________");
    }
}
