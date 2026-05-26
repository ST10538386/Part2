import javax.swing.JOptionPane;

public class Main {public static void main(String[] args) {

    Login login = new Login();
    Message msg = new Message();

    String firstName =
            JOptionPane.showInputDialog("Enter first name:");

    String lastName =
            JOptionPane.showInputDialog("Enter last name:");

    String username =
            JOptionPane.showInputDialog("Create username:");

    String password =
            JOptionPane.showInputDialog("Create password:");

    String cell =
            JOptionPane.showInputDialog("Enter cellphone number:");

    String registration =
            login.registerUser(
                    username,
                    password,
                    cell,
                    firstName,
                    lastName
            );

    JOptionPane.showMessageDialog(null, registration);

    if (!registration.equals("User successfully registered.")) {
        return;
    }

    String loginUser =
            JOptionPane.showInputDialog("Login username:");

    String loginPass =
            JOptionPane.showInputDialog("Login password:");

    boolean loginStatus =
            login.loginUser(loginUser, loginPass);

    JOptionPane.showMessageDialog(
            null,
            login.returnLoginStatus(loginStatus)
    );

    if (!loginStatus) {
        return;
    }

    JOptionPane.showMessageDialog(
            null,
            "Welcome to QuickChat."
    );

    int numberOfMessages =
            Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "How many messages would you like to send?"
                    )
            );

    int sent = 0;

    while (sent < numberOfMessages) {

        String menu = """
                    1. Send Messages
                    2. Show recently sent messages
                    3. Quit
                    """;

        int option =
                Integer.parseInt(
                        JOptionPane.showInputDialog(menu)
                );

        switch (option) {

            case 1:

                String recipient =
                        JOptionPane.showInputDialog(
                                "Enter recipient number:"
                        );

                JOptionPane.showMessageDialog(
                        null,
                        msg.checkRecipientCell(recipient)
                );

                String message =
                        JOptionPane.showInputDialog(
                                "Enter message:"
                        );

                String messageStatus =
                        msg.checkMessageLength(message);

                JOptionPane.showMessageDialog(
                        null,
                        messageStatus
                );

                if (!messageStatus.equals("Message ready to send.")) {
                    break;
                }

                String messageID =
                        msg.generateMessageID();

                String hash =
                        msg.createMessageHash(
                                messageID,
                                sent,
                                message
                        );

                int sendOption =
                        Integer.parseInt(
                                JOptionPane.showInputDialog(
                                        """
                                        1. Send Message
                                        2. Disregard Message
                                        3. Store Message
                                        """
                                )
                        );

                String result =
                        msg.sentMessage(sendOption);

                JOptionPane.showMessageDialog(
                        null,
                        result
                );

                if (sendOption == 1 || sendOption == 3) {

                    msg.storeMessage(
                            messageID,
                            recipient,
                            message,
                            hash
                    );

                    JOptionPane.showMessageDialog(
                            null,
                            msg.printMessages(
                                    messageID,
                                    hash,
                                    recipient,
                                    message
                            )
                    );

                    sent++;
                }

                break;

            case 2:
                JOptionPane.showMessageDialog(
                        null,
                        "Coming Soon."
                );
                break;

            case 3:
                JOptionPane.showMessageDialog(
                        null,
                        "Total messages sent: "
                                + msg.returnTotalMessages()
                );
                System.exit(0);

            default:
                JOptionPane.showMessageDialog(
                        null,
                        "Invalid option."
                );
        }
    }

    JOptionPane.showMessageDialog(
            null,
            "Total messages sent: "
                    + msg.returnTotalMessages()
    );
}
}
