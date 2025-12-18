public class Main{
    public static void main(String[] args) {
        User user = new User();


        NotificationService email = new EmailService();
        user.sendNotification(email, "This is e-mail message");


        NotificationService sms = new SmsService();
        user.sendNotification(sms, "This is sms message");






    }
}