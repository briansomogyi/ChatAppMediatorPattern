// ---------------------------------------------------------
// 1. MEDIATOR INTERFACE
// Corespunde cu <<Interface>> Mediator din diagrama ta.
// Definește contractul pentru comunicarea dintre colegi (colleagues).
// ---------------------------------------------------------
interface ChatMediator {
    void sendMessage(String message, User user);

    void addUser(User user);
}
