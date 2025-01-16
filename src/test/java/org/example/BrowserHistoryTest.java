package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BrowserHistoryTest {

    @Test
    public void testOpenPageAndHistory() {
        BrowserHistory browserHistory = new BrowserHistory();
        browserHistory.openPage("Home");
        browserHistory.openPage("About");
        browserHistory.openPage("Contact");
        assertEquals("Contact", browserHistory.getCurrentPage());
        browserHistory.displayHistory();
    }

    @Test
    public void testMoveToPreviousAndNextPage() {
        BrowserHistory browserHistory = new BrowserHistory();
        browserHistory.openPage("Home");
        browserHistory.openPage("About");
        browserHistory.openPage("Contact");

        browserHistory.moveToPreviousPage();
        assertEquals("About", browserHistory.getCurrentPage());

        browserHistory.moveToPreviousPage();
        assertEquals("Home", browserHistory.getCurrentPage());

        browserHistory.moveToNextPage();
        assertEquals("About", browserHistory.getCurrentPage());
    }

    @Test
    public void testOpenPageAfterGoingBack() {
        BrowserHistory browserHistory = new BrowserHistory();
        browserHistory.openPage("Home");
        browserHistory.openPage("About");
        browserHistory.moveToPreviousPage();
        browserHistory.openPage("New Page");
        assertEquals("New Page", browserHistory.getCurrentPage());
        browserHistory.displayHistory();
    }
}
