import java.util.ArrayList;
import java.util.List;

public class ContactManager {
    private List<Contacts> myContacts;

    public ContactManager(){
        this.myContacts = new ArrayList<>();
    }

    public void addContact(String name, String number, String email){
        Contacts newContact = new Contacts(name, number, email);
        myContacts.add(newContact);
        System.out.println("Contact added successfully!");
    }

    public void viewAllContacts(){
        if(myContacts.isEmpty())System.out.println("No Contacts Found");
        else{
            System.out.println("----Your Contacts----");
            for(Contacts c : myContacts)System.out.println(c.toString());
        }
    }

    public void searchContact(String findName){
        boolean found = false;

        for(Contacts c : myContacts){
            if(c.getName().equalsIgnoreCase(findName)){
                System.out.println("FOUND: " + c.toString());
                found = true;
            }
        }
        if(!found)System.out.println("Contact not found");
    }
}
