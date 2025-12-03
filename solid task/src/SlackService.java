public abstract class SlackService implements ContactService{

    public  void send(String target, String content){


    }
    public String renderContact(String id) {
        return "[SLACK] Notification " + id;
    }

}