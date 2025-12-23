import java.util.ArrayList;
import java.util.List;

public class ArrayDeduplication {
    public static int[] removeDuplicates(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        
        List<Integer> resultList = new ArrayList<>();
        int i = 0;
        
        while (i < arr.length) {
            int current = arr[i];
            boolean isDuplicate = false;
            int j = 0;
            
            while (j < resultList.size()) {
                if (resultList.get(j) == current) {
                    isDuplicate = true;
                    break;
                }
                j++;
            }
            
            if (!isDuplicate) {
                resultList.add(current);
            }
            i++;
        }
        
        int[] result = new int[resultList.size()];
        for (int k = 0; k < resultList.size(); k++) {
            result[k] = resultList.get(k);
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        // Test case 1
        int[] arr1 = {1, 2, 3, 2, 4, 3, 5};
        int[] result1 = removeDuplicates(arr1);
        printArray(result1);
        
        // Test case 2
        int[] arr2 = {5, 5, 5, 5};
        int[] result2 = removeDuplicates(arr2);
        printArray(result2);
        
        // Test case 3
        int[] arr3 = {};
        int[] result3 = removeDuplicates(arr3);
        printArray(result3);
    }
    
    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}