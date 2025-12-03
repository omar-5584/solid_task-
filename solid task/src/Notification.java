import java.time.LocalDate;

public abstract class Notification {
    private String id;
    private String userId;
    private String target;
    private String type;
    private String preferredChannel;

    public Notification(String id, String userId, String target,
                        String type)
    {
        this.id = id;
        this.userId = userId;
        this.target = target;
        this.type = type;

    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getTarget() { return target; }
    public String getType() { return type; }

    public abstract void checknull();


    public String getPreferredChannel() { return preferredChannel; }




}
