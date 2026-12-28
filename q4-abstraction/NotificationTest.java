// Name: Alberta Abena Dentaa Owusu
// Student ID: 22480142
// Question: 4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {
    
        NotificationService service = new NotificationService();

        String longMessage = "Reminder: all students must submit the programming assignment on Sakai before the deadline. "
                + "Late submissions will not be accepted, so upload your ZIP file early and check it.";

        service.add(new SmsNotification("0240000001", "Lectures begin on Monday."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your assignment results are now available on Sakai."));
        service.add(new PushNotification("tok_abc12345", "Quiz starts at 10am."));
        service.add(new SmsNotification("12345", "This should fail."));
        service.add(new EmailNotification("student.com", "This should fail."));
        service.add(new PushNotification("abc123", "This should fail."));
        service.add(new SmsNotification("0240000002", longMessage));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2027-01-05 09:00");
    }
}