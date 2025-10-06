package Helloworld;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = AddressBookApplication.class)
class AddressBookTests {

    @Autowired
    private AddressBookRepository books;

    @Autowired
    private BuddyInfoRepository buddies;

    @Test
    void contextLoads() { /* boots app; passes if context starts */ }

    @Test
    void repository_canSaveAddressBook_recordCountIncrements() {
        long before = books.count();

        AddressBook ab = new AddressBook();
        ab.addBuddy(new BuddyInfo("Alice", "123-456-7890")); // fine even if not cascaded
        books.save(ab);

        long after = books.count();
        assertEquals(before + 1, after, "saving an address book should increase repo count by 1");
    }

    @Test
    void repository_basicQueryWorks() {
        // sanity: repository is wired and can be queried
        books.findAll();
        assertTrue(true);
    }
}
