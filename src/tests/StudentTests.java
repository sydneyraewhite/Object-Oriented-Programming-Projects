package tests;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;


import  myDeque.*;

@FixMethodOrder(MethodSorters.NAME_ASCENDING) 
public class StudentTests {
	
	@Test
    public void testSingleElementAddRemoveFront() {
        CircularDeque<Integer> deque = new CircularDeque<>(3);

        deque.addFront(42);
        assertEquals(1, deque.size());
        assertEquals((Integer)42, deque.peekFront());

        Integer removed = deque.removeFront();
        assertEquals((Integer)42, removed);
        assertTrue(deque.isEmpty());
    }

    @Test
    public void testSingleElementAddRemoveRear() {
        CircularDeque<Integer> deque = new CircularDeque<>(3);

        deque.addRear(99);
        assertEquals(1, deque.size());
        assertEquals((Integer)99, deque.peekRear());

        Integer removed = deque.removeRear();
        assertEquals((Integer)99, removed);
        assertTrue(deque.isEmpty());
    }

    @Test
    public void testWrapAroundBehavior() {
        CircularDeque<Integer> deque = new CircularDeque<>(4);

        deque.addRear(1);
        deque.addRear(2);
        deque.addRear(3);
        deque.removeFront(); // force front to move
        deque.removeFront();

        deque.addRear(4);
        deque.addRear(5); // should wrap

        assertEquals(3, deque.size());
        assertEquals((Integer)3, deque.peekFront());
        assertEquals((Integer)5, deque.peekRear());
    }

    @Test(expected = IllegalStateException.class)
    public void testRemoveFrontEmptyThrows() {
        CircularDeque<Integer> deque = new CircularDeque<>(2);
        deque.removeFront();
    }

    @Test(expected = IllegalStateException.class)
    public void testRemoveRearEmptyThrows() {
        CircularDeque<Integer> deque = new CircularDeque<>(2);
        deque.removeRear();
    }

    @Test
    public void testClearResetsDeque() {
        CircularDeque<Integer> deque = new CircularDeque<>(5);

        deque.addRear(1);
        deque.addRear(2);
        deque.clear();

        assertTrue(deque.isEmpty());
        assertEquals(0, deque.size());

        deque.addFront(10);
        assertEquals((Integer)10, deque.peekFront());
    }

    /* =====================================================
       Util.isPalindrome Tests
       ===================================================== */

    @Test
    public void testPalindromeMixedCase() {
        assertTrue(Util.isPalindrome("RaceCar"));
    }

    @Test
    public void testPalindromeWithNumbers() {
        assertTrue(Util.isPalindrome("12321"));
    }

    @Test
    public void testPalindromeFalseCase() {
        assertFalse(Util.isPalindrome("algorithm"));
    }

    @Test
    public void testPalindromeSingleChar() {
        assertTrue(Util.isPalindrome("a"));
    }

    /* =====================================================
       slidingWindowMax Edge Tests
       ===================================================== */

    @Test
    public void testSlidingWindowWindowSizeOne() {
        Integer[] nums = {4, 2, 9};
        Integer[] expected = {4, 2, 9};

        assertArrayEquals(expected, Util.slidingWindowMax(nums, 1));
    }

    @Test
    public void testSlidingWindowWindowEqualsArray() {
        Integer[] nums = {2, 7, 1, 8};
        Integer[] expected = {8};

        assertArrayEquals(expected, Util.slidingWindowMax(nums, 4));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSlidingWindowInvalidK() {
        Integer[] nums = {1, 2, 3};
        Util.slidingWindowMax(nums, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSlidingWindowNullArray() {
        Util.slidingWindowMax(null, 3);
    }
}