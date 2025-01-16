package org.example;

import java.util.LinkedList;

public class PalindromeChecker {
    private LinkedList<Character> list; // The linked list to store elements

    // Constructor to initialize the list
    public PalindromeChecker() {
        list = new LinkedList<>();
    }

    // Method to add elements to the linked list
    public void addElement(char c) {
        list.add(c);
    }

    // Method to check if the linked list is a palindrome
    public boolean isPalindrome() {
        // TODO: Implement the logic to check if the list is a palindrome
        // Hint: Compare elements from the start and end while traversing inward
        return false; // Replace this with the actual implementation
    }

    // Helper method to display the linked list
    public void displayList() {
        System.out.println("Linked List: " + list);
    }
}
