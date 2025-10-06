package Helloworld;


import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


// BuddyInfo class to store name and phone number of a buddy
@Entity
class BuddyInfo implements Serializable {
    @GeneratedValue
    @Id
    private Long id; //primary key
    private String name;
    private String phoneNumber;
    @ManyToOne
    private AddressBook addressBook;


    public BuddyInfo(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public BuddyInfo() {

    }

    // Method to return a string representation of BuddyInfo
    @Override
    public String toString() {
        return name + ": " + phoneNumber;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

// AddressBook class to store a list of BuddyInfo objects
@Entity
class   AddressBook {
    @Id
    @GeneratedValue
    private Long id;
    @OneToMany(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
    @JoinColumn(name = "addressbook_id")
    private List<BuddyInfo> buddies;


    public AddressBook() {
        buddies = new ArrayList<>();
    }

    public int getBuddiesCount() {
        return buddies.size();
    }


    public void addBuddy(BuddyInfo buddy) {
        buddies.add(buddy);
    }


    public void displayAllBuddies() {
        for (BuddyInfo buddy : buddies) {
            System.out.println(buddy);
        }
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<BuddyInfo> getBuddies() {
        return buddies;
    }

    public void setBuddies(List<BuddyInfo> buddies) {
        this.buddies = buddies;
    }
    public void removeBuddy(Long buddyId) {
        buddies.removeIf(buddy -> buddy.getId().equals(buddyId));
    }

}

// Main class
@SpringBootApplication
public class AddressBookApplication {

    public static void main(String[] args) {
        SpringApplication.run(AddressBookApplication.class, args);
    }
}