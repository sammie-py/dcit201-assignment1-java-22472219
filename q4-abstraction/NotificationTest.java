// Samuel Opoku Acheampong | 22472219 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String reminder = "Guys, please don't forget we have our DCIT 201 tutorial tomorrow at NNB3. "
                + "Come along with your laptops and make sure your Java programs are working "
                + "because TA Joe might ask us to explain our code.";
        service.add(new SmsNotification("0241160958", "DCIT 201 tutorials are on Mondays and start at 7:30 am."));
        service.add(new SmsNotification("0204567890", reminder));
        service.add(new EmailNotification("preciousbaah05@st.ug.edu.gh", "Check Sakai for the lab sheet."));
        service.add(new PushNotification("tok_DCIT201UG", "The class is at NNB3."));
        service.add(new SmsNotification("24023", "Tutorials reminder"));
        service.add(new EmailNotification("collins.mensah@ug", "Bring my notebook along, please."));
        service.add(new PushNotification("tok_ug", "Study group"));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("Monday at 7:30 am");
    }
}
