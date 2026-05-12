public class Main {

    public static void main(String[] args) {

        // Création du gestionnaire de contacts
        ContactsManager myContactsManager = new ContactsManager();

        Contact contact1 = new Contact();
        contact1.name = "Sarah";
        contact1.phoneNumber = "0142232006";
        myContactsManager.addContact(contact1);

        Contact contact2 = new Contact();
        contact2.name = "Soro";
        contact2.phoneNumber = "0102532726";
        myContactsManager.addContact(contact2);

        Contact contact3 = new Contact();
        contact3.name = "Bouli";
        contact3.phoneNumber = "0504063618";
        myContactsManager.addContact(contact3);

        Contact contact4 = new Contact();
        contact4.name = "Mariam";
        contact4.phoneNumber = "0787267026";
        myContactsManager.addContact(contact4);

        Contact contact5 = new Contact();
        contact5.name = "Assissi";
        contact5.phoneNumber = "0102119773";
        myContactsManager.addContact(contact5);

        // Recherche du contact Bouli
        Contact result = myContactsManager.searchContact("Bouli");

        // Affichage du numéro
        if (result != null) {
            System.out.println("Numéro de Bouli : " + result.phoneNumber);
        } else {
            System.out.println("Contact non trouvé.");
        }
    }
}