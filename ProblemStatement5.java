import java.util.*;

public class ProblemStatement5 {

    // ================= LINEAR SEARCH =================
    public static void linearSearch(String[] arr, String target) {
        int first = -1, last = -1;
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                if (first == -1) first = i;
                last = i;
            }
        }

        System.out.println("Linear Search:");
        System.out.println("First Occurrence: " + first);
        System.out.println("Last Occurrence: " + last);
        System.out.println("Comparisons: " + comparisons);
    }

    // ================= BINARY SEARCH =================

    // Find first occurrence
    public static int firstOccurrence(String[] arr, String target, int[] comp) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            comp[0]++;

            if (arr[mid].equals(target)) {
                result = mid;
                high = mid - 1; // go left
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }

    // Find last occurrence
    public static int lastOccurrence(String[] arr, String target, int[] comp) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            comp[0]++;

            if (arr[mid].equals(target)) {
                result = mid;
                low = mid + 1; // go right
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }

    public static void binarySearch(String[] arr, String target) {
        int[] comparisons = {0};

        int first = firstOccurrence(arr, target, comparisons);
        int last = lastOccurrence(arr, target, comparisons);

        int count = (first == -1) ? 0 : (last - first + 1);

        System.out.println("\nBinary Search:");
        System.out.println("Any Occurrence Index: " + first);
        System.out.println("Count: " + count);
        System.out.println("Comparisons: " + comparisons[0]);
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        String[] logs = {"accA", "accB", "accB", "accC"};

        // IMPORTANT: Binary search requires sorted array
        Arrays.sort(logs);

        System.out.println("Sorted Logs: " + Arrays.toString(logs));

        String target = "accB";

        linearSearch(logs, target);
        binarySearch(logs, target);
    }
}