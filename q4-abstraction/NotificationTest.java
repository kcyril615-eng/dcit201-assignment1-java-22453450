// Name: Cyr Xornam Awayiga | Student ID: 22453450 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Exam registration closes tomorrow. Please confirm your course options."));
        service.add(new EmailNotification("student@ug.edu.gh",
                "The faculty meeting has been rescheduled."));
        service.add(new PushNotification("tok_abcdefghij",
                "Your assignment submission was received."));
        service.add(new SmsNotification("123",
                "This recipient is invalid."));
        service.add(new SmsNotification("0507654321",
                "This is a deliberately long message that contains more than 160 characters. "
                + "It should be split into enough 160-character sections to demonstrate SMS "
                + "cost calculation for a message longer than one block."));

        double total = service.sendAll();
        System.out.printf("Total valid notification cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-30 09:00");
    }
}
