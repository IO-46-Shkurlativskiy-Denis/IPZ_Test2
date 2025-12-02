package pack;

public class Main {
    public static void main(String[] args) {
        EventManager manager = EventManager.getInstance();

        LoggingModule logger = new LoggingModule();
        UserInterfaceModule userInterface = new UserInterfaceModule();
        AuthModule auth = new AuthModule();

        manager.subscribe(logger);
        manager.subscribe(userInterface);

        auth.login("ShkurlativskiyDenis4624");

        auth.accessError("Username1");

        auth.logout("VitaliyIPZ");
    }
}