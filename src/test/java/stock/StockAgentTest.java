package stock;

import level2.StockAgent;
import level2.StockBrokerAgency;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class StockAgentTest {

    @Test
    public void testStockAgentNotifications() {
        StockAgent agent = new StockAgent();

        StockBrokerAgency alphaBrokers = new StockBrokerAgency("Alpha Brokers");
        StockBrokerAgency zenithInvestments = new StockBrokerAgency("Zenith Investments");

        agent.addObserver(alphaBrokers);
        agent.addObserver(zenithInvestments);

        agent.stockMarketUp(150.75);

        assertEquals("Alpha Brokers received notification: Stock market went UP to 150,75", alphaBrokers.getLastMessage());
        assertEquals("Zenith Investments received notification: Stock market went UP to 150,75", zenithInvestments.getLastMessage());

        agent.stockMarketDown(145.50);

        assertEquals("Alpha Brokers received notification: Stock market went DOWN to 145,50", alphaBrokers.getLastMessage());
        assertEquals("Zenith Investments received notification: Stock market went DOWN to 145,50", zenithInvestments.getLastMessage());
    }

    @Test
    public void testRemoveObserver() {
        StockAgent agent = new StockAgent();

        StockBrokerAgency alphaBrokers = new StockBrokerAgency("Alpha Brokers");
        StockBrokerAgency zenithInvestments = new StockBrokerAgency("Zenith Investments");

        agent.addObserver(alphaBrokers);
        agent.addObserver(zenithInvestments);

        agent.removeObserver(zenithInvestments);
        agent.stockMarketUp(200.0);

        assertEquals("Alpha Brokers received notification: Stock market went UP to 200,00", alphaBrokers.getLastMessage());
        assertNull(zenithInvestments.getLastMessage());
    }

    @Test
    public void testNoObservers() {
        StockAgent agent = new StockAgent();
        agent.stockMarketUp(100.0);
    }
}
