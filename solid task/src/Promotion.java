import java.time.LocalDate;

public abstract class Promotion extends Notification implements  UserRepository {

    private LocalDate expiryDate;
    public Promotion(String id, String userId, String target,
                 String type, LocalDate expiryDate)
    {
        super(id,userId,target,type);
        this.expiryDate=expiryDate;

    }
    public LocalDate getExpiryDate() { return expiryDate; }

    public void checknull()
    {
        if (this.expiryDate == null) {
            throw new IllegalArgumentException("Promotions require expiry date");
        }

        if (getLocation(this.getUserId()).equals("EU")) {
            System.out.println("Filtered PROMOTION for EU user");
            return;
        }
    }

}
