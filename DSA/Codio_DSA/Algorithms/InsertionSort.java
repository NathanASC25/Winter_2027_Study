import java.util.Arrays;

class InsertionSort {

  public static void main(String[] args) {

    int arr[] = {6, 5, 3, 1, 8, 7, 2, 4};

    int sortedArr[] = insertionSort(arr);

    int sortedArr1[] = insertionSort1(arr);

    System.out.printf("\nSorted Array: %s\n", Arrays.toString(sortedArr));

    System.out.printf("\nSorted Array: %s\n", Arrays.toString(sortedArr1));

    System.out.printf("\nOriginal Array: %s\n", Arrays.toString(arr));

  }

  private static int[] insertionSort1(int[] arr) {

    arr = arr.clone();

    if (arr.length == 0) {

      System.out.print("\nThere are no elements to sort in the array\n");

      return null;

    }

    boolean isAlreadySorted = true;

    for (int idx = 0; idx < arr.length - 1; idx += 1) {

      if (arr[idx] > arr[idx + 1]) {

        isAlreadySorted = false;

        break;

      }

    }

    if (isAlreadySorted) {

      System.out.print("\nThe array is already sorted.\n");

      return arr;

    }

    for (int i = 1; i < arr.length; i += 1) {

      int num = arr[i];

      int j = i - 1;

      while (j >= 0 && arr[j] > num) {

        arr[j + 1] = arr[j];

        //arr[j] = num;

        j -= 1;

      }

      arr[j + 1] = num;

    }

    return arr;

  }

  private static int[] insertionSort(int[] arr) {

    arr = arr.clone();

    if (arr.length == 0) {

      System.out.print("\nThere are no elements to sort in the array\n");

      return null;

    }

    boolean isAlreadySorted = true;

    for (int idx = 0; idx < arr.length - 1; idx += 1) {

      if (arr[idx] > arr[idx + 1]) {

        isAlreadySorted = false;

        break;

      }

    }

    if (isAlreadySorted) {

      System.out.print("\nThe array is already sorted.\n");

      return arr;

    }

    for (int i = 1; i < arr.length; i += 1) {

      int j = 0;

      while (j < i) {

        if (arr[j] > arr[i]) {

          int temp = arr[j];

          arr[j] = arr[i];

          arr[i] = temp;

        }

        j += 1;

      }

    }

    return arr;

  }

}
