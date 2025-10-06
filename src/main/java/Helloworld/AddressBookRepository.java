package Helloworld;
import org.springframework.data.repository.CrudRepository;
public interface AddressBookRepository extends CrudRepository<AddressBook, Long> {

    AddressBook findByid(long id);
}
