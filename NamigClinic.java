
import java.util.*;

public class NamingClinic {

    public static void main(String[] args) {

        int elapsedDays = 5;

        boolean isUserPaid = true;

        List<String> overdueInvoices = new ArrayList<>();

        Map<String, Integer> studentMarks = new HashMap<>();

        sendReminderEmail();

        System.out.println(elapsedDays);
        System.out.println(isUserPaid);
        System.out.println(overdueInvoices);
        System.out.println(studentMarks);
    }

    static void sendReminderEmail() {
        System.out.println("Reminder email sent.");
    }
}

