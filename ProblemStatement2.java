import java.util.*;

class Client {
    String name;
    int riskScore;
    double accountBalance;

    Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    public String toString() {
        return name + ":" + riskScore + " (Bal:" + accountBalance + ")";
    }
}

public class ProblemStatement2 {

    // Bubble Sort (ascending by riskScore)
    public static void bubbleSort(Client[] arr) {
        int n = arr.length;
        int swaps = 0;

        System.out.println("Bubble Sort Process:");

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    // swap
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;
                    swapped = true;

                    // visualize swaps
                    printArray(arr);
                }
            }

            if (!swapped) break; // optimization
        }

        System.out.println("Total Swaps: " + swaps);
        System.out.println("Final Bubble Sorted (Ascending):");
        printArray(arr);
    }

    // Insertion Sort (descending by riskScore, then accountBalance)
    public static void insertionSort(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 &&
                    (arr[j].riskScore < key.riskScore ||
                            (arr[j].riskScore == key.riskScore &&
                                    arr[j].accountBalance < key.accountBalance))) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println("\nInsertion Sort Result (DESC risk + balance):");
        printArray(arr);
    }

    // Top N high-risk clients
    public static void printTopRisks(Client[] arr, int topN) {
        System.out.println("\nTop " + topN + " High-Risk Clients:");

        for (int i = 0; i < Math.min(topN, arr.length); i++) {
            System.out.println(arr[i].name + " (" + arr[i].riskScore + ")");
        }
    }

    // Utility
    public static void printArray(Client[] arr) {
        for (Client c : arr) {
            System.out.print(c.name + ":" + c.riskScore + "  ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 2000),
                new Client("clientB", 50, 3000)
        };

        // Bubble Sort (ascending)
        bubbleSort(clients);

        // Insertion Sort (descending)
        insertionSort(clients);

        // Top risks
        printTopRisks(clients, 10);
    }
}