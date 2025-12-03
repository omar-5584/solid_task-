public abstract class EmailService implements ContactService {

    public void send(String target, String content)
    {



    }

    public String renderContact(String id) {
        return "[EMAIL] Notification " + id;
    }

}