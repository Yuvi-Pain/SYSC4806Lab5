package Helloworld;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class AddressBookThymeleafController {

    private final AddressBookRepository addressBookRepository;

    public AddressBookThymeleafController(AddressBookRepository addressBookRepository) {
        this.addressBookRepository = addressBookRepository;
    }

    @GetMapping("/addressbook/view/{id}")
    public String viewAddressBook(@PathVariable Long id, Model model) {
        AddressBook ab = addressBookRepository.findById(id).orElseThrow();
        model.addAttribute("addressBook", ab);
        return "addressbook";
    }

    @GetMapping("/addressbooks/view/{id}")
    public String viewAddressBookThymeleaf(@PathVariable Long id, Model model) {
        AddressBook ab = addressBookRepository.findById(id).orElseThrow();

        // Add the entire address book to the model
        model.addAttribute("addressBook", ab);

        // Add the list of buddies to the model explicitly
        model.addAttribute("buddies", ab.getBuddies());

        return "addressbook"; // Name of the Thymeleaf template (addressbook.html)
    }
}
