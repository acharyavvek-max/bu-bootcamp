import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void testGetName() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void testGetPhone() {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void testToString() {
        assertEquals("Ada Lovelace | +1 617 555 0101",
                contact.toString());
    }

    @Test
    void testDifferentContact() {
        Contact other = new Contact("Alan Turing", "1234567890");

        assertEquals("Alan Turing", other.getName());
        assertEquals("1234567890", other.getPhone());
    }

    @Test
    void testPhoneWithLeadingZero() {
        Contact other = new Contact("Grace Hopper", "0123456789");

        assertEquals("0123456789", other.getPhone());
    }

    @Test
    void testIndependentContactsWithSameName() {
        Contact first = new Contact("Ada Lovelace", "1111111111");
        Contact second = new Contact("Ada Lovelace", "2222222222");

        assertNotSame(first, second);
        assertEquals(first.getName(), second.getName());
        assertEquals("1111111111", first.getPhone());
        assertEquals("2222222222", second.getPhone());
    }
}