package level2;

public class StockBrokerAgency implements Observer {

    private final String name;
    private String lastMessage;

    public StockBrokerAgency(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        lastMessage = name + " received notification: " + message;
        System.out.println(lastMessage);
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public String getName() {
        return name;
    }
}
