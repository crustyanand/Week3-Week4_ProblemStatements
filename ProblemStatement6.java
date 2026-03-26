import java.util.*;

public class ProblemStatement6 {

    // ================= LINEAR SEARCH =================
    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                found = true;
                System.out.println("Linear: Found at index " + i);
                break;
            }
        }

        if (!found) {
            System.out.println("Linear: Not found");
        }

        System.out.println("Comparisons: " + comparisons);
    }

    // ================= BINARY SEARCH =================

    // Lower Bound (first >= target)
    public static int lowerBound(int[] arr, int target, int[] comp) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = (low + high) / 2;
            comp[0]++;
            if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid;
        }
        return low;
    }

    // Upper Bound (first > target)
    public static int upperBound(int[] arr, int target, int[] comp) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = (low + high) / 2;
            comp[0]++;
            if (arr[mid] <= target)
                low = mid + 1;
            else
                high = mid;
        }
        return low;
    }

    public static void binaryOperations(int[] arr, int target) {
        int[] comp = {0};

        int lb = lowerBound(arr, target, comp);
        int ub = upperBound(arr, target, comp);

        // Floor: largest ≤ target
        Integer floor = (lb - 1 >= 0) ? arr[lb - 1] : null;

        // Ceiling: smallest ≥ target
        Integer ceiling = (lb < arr.length) ? arr[lb] : null;

        // Insertion point = lower bound
        int insertionPoint = lb;

        System.out.println("\nBinary Search:");
        System.out.println("Insertion Index: " + insertionPoint);
        System.out.println("Floor: " + (floor != null ? floor : "None"));
        System.out.println("Ceiling: " + (ceiling != null ? ceiling : "None"));
        System.out.println("Comparisons: " + comp[0]);
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        int[] risks = {10, 25, 50, 100}; // already sorted

        int target = 30;

        System.out.println("Sorted Risks: " + Arrays.toString(risks));

        linearSearch(risks, target);
        binaryOperations(risks, target);
    }
}