public class NotificationManager {

    private UserRepository userRepository;
    private ContactService contactService;

    public NotificationManager(UserRepository userRepository,
                               ContactService contactService) {
        this.userRepository = userRepository;
        this.contactService = contactService;

    }

    public void process(Notification notification) {

    notification.checknull();



            contactService.send(notification.getTarget(), contactService.renderContact(notification.getId()));

    }
}
