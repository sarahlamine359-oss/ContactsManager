public class ContactsManager {

    Contact[] myFriends;
    int friendsCount;

    // Constructeur
    ContactsManager() {
        friendsCount = 0;
        myFriends = new Contact[500];
    }

    // Ajouter un contact
    void addContact(Contact contact) {
        myFriends[friendsCount] = contact;
        friendsCount++;
    }

    // Rechercher un contact
    Contact searchContact(String searchName) {

        for (int i = 0; i < friendsCount; i++) {

            // Vérification sécurisée
            if (myFriends[i] != null &&
                    myFriends[i].name.equalsIgnoreCase(searchName)) {

                return myFriends[i];
            }
        }

        return null;
    }
}