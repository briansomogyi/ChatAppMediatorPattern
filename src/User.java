// ---------------------------------------------------------
// 2. ABSTRACT COMPONENT
// Corespunde claselor ComponentA/B/C din diagramă.
// Păstrează o referință către Mediator.
// ---------------------------------------------------------
abstract class User {
    protected ChatMediator mediator;
    protected String name;

    public User(ChatMediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    public abstract void send(String message);

    public abstract void receive(String message);
}
