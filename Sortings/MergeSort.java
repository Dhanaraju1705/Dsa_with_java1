package Sortings;

class MergeSort {

    // Method to merge two subarrays
    static void merge(int arr[], int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Temporary arrays
        int L[] = new int[n1];
        int R[] = new int[n2];

        // Copy data to temp arrays
        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        // Merge the temp arrays
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // Method to sort the array
    static void sort(int arr[], int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            sort(arr, left, mid);
            sort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    // Main method
    public static void main(String[] args) {
        int arr[] = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Before Sorting:");
        for (int i = 0; i < arr.length; i++)
            System.out.print(arr[i] + " ");

        sort(arr, 0, arr.length - 1);

        System.out.println("\nAfter Sorting:");
        for (int i = 0; i < arr.length; i++)
            System.out.print(arr[i] + " ");
    }
}


