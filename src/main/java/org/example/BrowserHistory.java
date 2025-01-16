package org.example;

import java.util.LinkedList;

public class BrowserHistory {
    private LinkedList<String> history; // List to store browser history
    private int currentIndex;           // Tracks the current position in history

    public BrowserHistory() {
        history = new LinkedList<>();
        currentIndex = -1; // No pages visited initially
    }

    // Method to open a new page and add it to the history
    public void openPage(String page) {
        // TODO: Implement adding a page to history and updating currentIndex
    }

    // Method to move to the next page in history (if available)
    public void moveToNextPage() {
        // TODO: Implement moving to the next page
    }

    // Method to move to the previous page in history (if available)
    public void moveToPreviousPage() {
        // TODO: Implement moving to the previous page
    }

    // Method to display the full browser history
    public void displayHistory() {
        // TODO: Implement displaying the browser history
    }

    // Method to get the current page
    public String getCurrentPage() {
        // TODO: Return the current page based on currentIndex
        return null;
    }
}
