public class BinarySearch {

    /*
    * A binary search finds the position of a target value within a sorted array.
    * Half of the array is eliminated during each step.
    * */

    public static void main(String[] args) {

        int array[] = new int[10000000];
        int target = 42;

        for(int i = 0; i < array.length; i++) {
            array[i] =i;
        }

//        int index = Arrays.binarySearch(array, target);
        int index = binarySearch(array, target); // Create a method/function

        if(index == -1) { // If target not found, returns -1
            System.out.println("Target not found " + target);
        }
        else {
            System.out.println("Element found at " + index);
        }

    }

    private static int binarySearch(int[] array, int target) {

        int low = 0; // Start
        int high = array.length -1; // End

        while(low <= high) {

            int middle = low + (high - low) / 2; // Finds the middle index
            int value = array[middle]; // Value extracts element

            System.out.println("Middle value: " + middle);

            // Check if value is less then, greater than or equal to target
            if(value < target) low = middle + 1;
            else if(value > target) high = middle -1;
            else
                return middle;


        }
        return -1; // target not found
    }
}
