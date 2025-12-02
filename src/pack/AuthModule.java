package pack;

public class AuthModule{
    public void login(String username){
        System.out.println("AuthModule.login");
        System.out.println("username: " + username);
        System.out.println("___________________________");
        EventManager.getInstance().notify("LOGIN", username+" logged in");
    }
    public void logout(String username){
        System.out.println("AuthModule.logout");
        System.out.println("username: " + username);
        System.out.println("___________________________");
        EventManager.getInstance().notify("LOGOUT", username+" logged out");
    }

    public void accessError(String username){
        System.out.println("AuthModule.AccessError");
        System.out.println("username: " + username);
        System.out.println("___________________________");
        EventManager.getInstance().notify("ERROR", username+" access error");
    }
}
