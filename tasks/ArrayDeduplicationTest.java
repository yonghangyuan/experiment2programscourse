import static org.junit.Assert.assertArrayEquals;
import org.junit.Test;

public class ArrayDeduplicationTest {
    
    @Test
    public void testNormalCase() {
        int[] input = {1, 2, 3, 2, 4, 3, 5};
        int[] expected = {1, 2, 3, 4, 5};
        int[] result = ArrayDeduplication.removeDuplicates(input);
        assertArrayEquals(expected, result);
    }
    
    @Test
    public void testAllDuplicates() {
        int[] input = {5, 5, 5, 5};
        int[] expected = {5};
        int[] result = ArrayDeduplication.removeDuplicates(input);
        assertArrayEquals(expected, result);
    }
    
    @Test
    public void testEmptyArray() {
        int[] input = {};
        int[] expected = {};
        int[] result = ArrayDeduplication.removeDuplicates(input);
        assertArrayEquals(expected, result);
    }
    
    @Test
    public void testNullInput() {
        int[] input = null;
        int[] expected = {};
        int[] result = ArrayDeduplication.removeDuplicates(input);
        assertArrayEquals(expected, result);
    }
    
    @Test
    public void testNoDuplicates() {
        int[] input = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        int[] result = ArrayDeduplication.removeDuplicates(input);
        assertArrayEquals(expected, result);
    }
}