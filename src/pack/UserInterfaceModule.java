package pack;

public class UserInterfaceModule implements EventListener{
    @Override
    public void update(String eventType, String message) {
        if(eventType.equals("LOGIN")) {
            System.out.println("UserInterfaceModule.login");
            System.out.println(message+". Welcome!");
            System.out.println("+++++++++++++++++++++++++++");
        }
        else if(eventType.equals("LOGOUT")) {
            System.out.println("UserInterfaceModule.logout");
            System.out.println(message);
            System.out.println("+++++++++++++++++++++++++++");
        }
        else if(eventType.equals("ERROR")){
            System.out.println("UserInterfaceModule.error");
            System.out.println(message);
            System.out.println("+++++++++++++++++++++++++++");
        }
    }
}
