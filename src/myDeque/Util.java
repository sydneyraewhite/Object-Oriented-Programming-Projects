package myDeque;
import java.lang.reflect.Array;

public class Util {
	
	/* Creates a CircularDeque
	 * Adds all characters to the deque
	 * checks for palindrome
	 */
	public static boolean isPalindrome(String s) {
		String newString = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
		CircularDeque<Character> deque = new CircularDeque<>(newString.length());
		
		for(int i = 0; i < newString.length(); i++) {
			deque.addRear(newString.charAt(i));
		}
		
		while (deque.size() > 1) {
			char front = deque.removeFront();
			char rear = deque.removeRear();
			if (front != rear) {
				return false;
			}
		}
		return true;
	}
	
	// returns array containing the max values for each sliding window
	@SuppressWarnings("unchecked")
	public static <T extends Comparable <T>> T[] slidingWindowMax(T[] data, int k) {
		if (data == null || data.length == 0 || k <= 0) {
			throw new IllegalArgumentException("Invalid Argument(s)");
		}
		
		int resultSize = data.length - k + 1;
		
		T[] result = (T[]) Array.newInstance(data.getClass().getComponentType(), resultSize);
		CircularDeque<Integer> deque = new CircularDeque<>(k);
		
		int resultIndex = 0;
		
		for (int i = 0; i < data.length; i++) {
			if (!deque.isEmpty() && deque.peekFront() <= i - k) {
				deque.removeFront();
			}
			
			while (!deque.isEmpty() && data[deque.peekRear()].compareTo(data[i]) <= 0) {
				deque.removeRear();
			}
			
			deque.addRear(i);
			
			if (i >= k - 1) {
				result[resultIndex++] = data[deque.peekFront()];
			}
		}
		return result;
	}

}


