import org.junit.Test;
import static org.junit.Assert.*;

public class MessageTest {

    Message msg = new Message();

    @Test
    public void testMessageLengthSuccess() {
        assertEquals(
                "Message ready to send.",
                msg.checkMessageLength("Hi Mike")
        );
    }

    @Test
    public void testMessageLengthFail() {
        String longText = "A".repeat(260);

        assertTrue(
                msg.checkMessageLength(longText)
                        .contains("Message exceeds")
        );
    }

    @Test
    public void testMessageHash() {
        assertEquals(
                "00:0:HITONIGHT",
                msg.createMessageHash(
                        "0012345678",
                        0,
                        "Hi tonight"
                )
        );
    }

    @Test
    public void testRecipientSuccess() {
        assertEquals(
                "Cell phone number successfully captured.",
                msg.checkRecipientCell("+27718693002")
        );
    }

    @Test
    public void testRecipientFail() {
        assertEquals(
                "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                msg.checkRecipientCell("08575975889")
        );
    }
}
