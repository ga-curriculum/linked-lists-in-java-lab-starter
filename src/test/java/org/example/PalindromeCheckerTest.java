package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PalindromeCheckerTest {

    @Test
    public void testPalindromeTrue() {
        PalindromeChecker checker = new PalindromeChecker();
        checker.addElement('r');
        checker.addElement('a');
        checker.addElement('d');
        checker.addElement('a');
        checker.addElement('r');
        assertTrue(checker.isPalindrome());
    }

    @Test
    public void testPalindromeFalse() {
        PalindromeChecker checker = new PalindromeChecker();
        checker.addElement('h');
        checker.addElement('e');
        checker.addElement('l');
        checker.addElement('l');
        checker.addElement('o');
        assertFalse(checker.isPalindrome());
    }

    @Test
    public void testEmptyList() {
        PalindromeChecker checker = new PalindromeChecker();
        assertTrue(checker.isPalindrome());
    }

    @Test
    public void testSingleElementList() {
        PalindromeChecker checker = new PalindromeChecker();
        checker.addElement('a');
        assertTrue(checker.isPalindrome());
    }

    @Test
    public void testTwoElementListTrue() {
        PalindromeChecker checker = new PalindromeChecker();
        checker.addElement('a');
        checker.addElement('a');
        assertTrue(checker.isPalindrome());
    }

    @Test
    public void testTwoElementListFalse() {
        PalindromeChecker checker = new PalindromeChecker();
        checker.addElement('a');
        checker.addElement('b');
        assertFalse(checker.isPalindrome());
    }
}
