package Helloworld;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.ui.Model;

@RestController
public class AddressBookController {
    private final AddressBookRepository addressBookRepository;

    // Constructor Injection
    @Autowired
    public AddressBookController(AddressBookRepository addressBookRepository) {
        this.addressBookRepository = addressBookRepository;
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to the Address Book API";
    }





    @PostMapping("/addressbooks")
    public AddressBook createAddressBook(@RequestBody AddressBook addressBook) {
        return addressBookRepository.save(addressBook);
    }

    @GetMapping("/addressbooks/{id}")
    public AddressBook getAddressBook(@PathVariable Long id) {
        return addressBookRepository.findById(id).orElseThrow();
    }

    @PostMapping("/addressbooks/{id}/buddies")
    public AddressBook addBuddyToAddressBook(@PathVariable Long id, @RequestBody BuddyInfo buddy) {
        AddressBook ab = addressBookRepository.findById(id).orElseThrow();
        ab.addBuddy(buddy);
        return addressBookRepository.save(ab);
    }

    @DeleteMapping("/addressbooks/{id}/buddies/{buddyId}")
    public AddressBook removeBuddy(@PathVariable Long id, @PathVariable Long buddyId) {
        AddressBook ab = addressBookRepository.findById(id).orElseThrow();
        ab.removeBuddy(buddyId); // Implement this in your AddressBook class
        return addressBookRepository.save(ab);
    }
}

