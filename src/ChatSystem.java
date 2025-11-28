// ---------------------------------------------------------
// 5. CLIENT (Main)
// Simulează utilizarea sistemului
// ---------------------------------------------------------
public class ChatSystem {
    public static void main(String[] args) {
        // Pasul 1: Creăm Mediatorul (Camera de chat)
        ChatMediator chatRoom = new ChatRoom();

        // Pasul 2: Creăm colegii (Userii) și le asociem mediatorul
        User user1 = new ChatUser(chatRoom, "Andrei");
        User user2 = new ChatUser(chatRoom, "Maria");
        User user3 = new ChatUser(chatRoom, "Ionut");
        User user4 = new ChatUser(chatRoom, "Elena");

        // Pasul 3: Înregistrăm userii în Mediator
        chatRoom.addUser(user1);
        chatRoom.addUser(user2);
        chatRoom.addUser(user3);
        chatRoom.addUser(user4);

        System.out.println("\n--- Începe conversația ---\n");

        // Pasul 4: Testăm comunicarea
        // Andrei trimite un mesaj. Mediatorul se asigură că ajunge la Maria, Ionut și Elena, dar nu înapoi la Andrei.
        user1.send("Salutare tuturor! Ce faceți?");

        System.out.println("\n");

        // Ionut răspunde.
        user3.send("Salut Andrei! Eu lucrez la proiectul de Java.");
    }
}