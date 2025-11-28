import java.util.ArrayList;
import java.util.List;

// ---------------------------------------------------------
// 3. CONCRETE MEDIATOR
// Corespunde clasei ConcreteMediator din diagramă.
// Gestionează lista de utilizatori și logica de difuzare.
// ---------------------------------------------------------
class ChatRoom implements ChatMediator {
    private final List<User> users;

    public ChatRoom() {
        this.users = new ArrayList<>();
    }

    @Override
    public void addUser(User user) {
        this.users.add(user);
        // Putem notifica sistemul că un user nou a intrat (opțional)
        System.out.println(">> [Sistem]: " + user.name + " a intrat în chat.");
    }

    @Override
    public void sendMessage(String message, User sender) {
        // Logica principală a Mediatorului:
        // Iterează prin toți utilizatorii și trimite mesajul
        // DOAR dacă utilizatorul nu este cel care a trimis mesajul.
        for (User u : this.users) {
            // Mesajul nu trebuie trimis înapoi la expeditor
            if (u != sender) {
                u.receive(message);
            }
        }
    }
}
