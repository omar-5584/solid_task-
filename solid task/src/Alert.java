import java.time.LocalDate;

public abstract class Alert extends Notification {

    private Integer priority;
  public Alert(String id, String userId, String target,
               String type, Integer priority)
  {
    super(id,userId,target,type);
    this.priority=priority;

  }

    public Integer getPriority() {
        return priority;
    }

    public void checknull() {
      if (this.getPriority() == null)
      {
        throw new IllegalArgumentException("Alerts require priority");
      }
  }
}
