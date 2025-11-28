// ---------------------------------------------------------
// 4. CONCRETE COMPONENT
// Corespunde implementării specifice a componentelor.
// Nu știe de existența altor useri, știe doar de Mediator.
// ---------------------------------------------------------
class ChatUser extends User {

    public ChatUser(ChatMediator mediator, String name) {
        super(mediator, name);
    }

    @Override
    public void send(String message) {
        System.out.println(this.name + " trimite: " + message);
        // Componenta deleagă trimiterea către Mediator
        mediator.sendMessage(message, this);
    }

    @Override
    public void receive(String message) {
        System.out.println(this.name + " a primit: " + message);
    }
}
