/*you are given an integer array A.
you have to find the second largest element/value in the array or report that no such element exists.*/

class SecondLargest {
    public static void main(String[] args) {

        int[] A = {10, 20, 5, 20, 8};

        if (A.length < 2) {
            System.out.println("No second largest element");
            return;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < A.length; i++) {

            if (A[i] > largest) {
                secondLargest = largest;
                largest = A[i];
            }
            else if (A[i] > secondLargest && A[i] != largest) {
                secondLargest = A[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest element");
        } else {
            System.out.println("Second Largest Element: " + secondLargest);
        }
    }
}
