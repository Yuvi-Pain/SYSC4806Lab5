package Helloworld;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JPATestApplication {

    private static final Logger log = LoggerFactory.getLogger(JPATestApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(JPATestApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(BuddyInfoRepository buddyInfoRepository, AddressBookRepository addressBookRepository) {
        return (args) -> {
            // Create and save BuddyInfo objects
            BuddyInfo buddy1 = new BuddyInfo("Alice", "123-456-7890");
            BuddyInfo buddy2 = new BuddyInfo("Bob", "987-654-3210");

            buddyInfoRepository.save(buddy1);
            buddyInfoRepository.save(buddy2);

            // Fetch BuddyInfo by ID
            BuddyInfo retrievedBuddy1 = buddyInfoRepository.findById(buddy1.getId()).orElseThrow();
            BuddyInfo retrievedBuddy2 = buddyInfoRepository.findById(buddy2.getId()).orElseThrow();

            // Create and save AddressBook
            AddressBook addressBook = new AddressBook();
            addressBook.addBuddy(retrievedBuddy1);
            addressBook.addBuddy(retrievedBuddy2);
            addressBookRepository.save(addressBook);

            // Fetch and log AddressBook data
            log.info("AddressBook with Buddies:");
            addressBookRepository.findAll().forEach(ab -> {
                log.info("Address Book (id=" + ab.getId() + "):");
                ab.getBuddies().forEach(buddy -> log.info(buddy.toString()));
            });
        };
    }
}
