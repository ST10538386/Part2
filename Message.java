import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;



public class Message {private static int totalMessages = 0;

    public String generateMessageID() {

        Random random = new Random();

        long number =
                1000000000L +
                        (long) (random.nextDouble() * 9000000000L);

        return String.valueOf(number);
    }

    public boolean checkMessageID(String id) {
        return id.length() <= 10;
    }

    public String checkRecipientCell(String number) {

        String regex = "^\\+27\\d{9}$";

        if (number.matches(regex)) {
            return "Cell phone number successfully captured.";
        }

        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    public String checkMessageLength(String message) {

        if (message.length() <= 250) {
            return "Message ready to send.";
        }

        int extra = message.length() - 250;

        return "Message exceeds 250 characters by "
                + extra
                + "; please reduce the size.";
    }

    public String createMessageHash(String id,
                                    int messageNumber,
                                    String message) {

        String[] words = message.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        return id.substring(0, 2)
                + ":"
                + messageNumber
                + ":"
                + (firstWord + lastWord).toUpperCase();
    }

    public String sentMessage(int choice) {

        switch (choice) {

            case 1:
                totalMessages++;
                return "Message successfully sent.";

            case 2:
                return "Press 0 to delete the message.";

            case 3:
                totalMessages++;
                return "Message successfully stored.";

            default:
                return "Invalid option.";
        }
    }

    public String printMessages(String id,
                                String hash,
                                String recipient,
                                String message) {

        return "Message ID: " + id
                + "\nMessage Hash: " + hash
                + "\nRecipient: " + recipient
                + "\nMessage: " + message;
    }

    public int returnTotalMessages() {
        return totalMessages;
    }

    public void storeMessage(String id,
                             String recipient,
                             String message,
                             String hash) {

        try {

            FileWriter file =
                    new FileWriter("messages.json", true);

            file.write(
                    "{\n" +
                            "\"MessageID\":\"" + id + "\",\n" +
                            "\"Recipient\":\"" + recipient + "\",\n" +
                            "\"Message\":\"" + message + "\",\n" +
                            "\"Hash\":\"" + hash + "\"\n" +
                            "}\n"
            );

            file.close();

        } catch (IOException e) {
            System.out.println("Error storing message.");
        }
    }
}
