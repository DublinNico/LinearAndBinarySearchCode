public class LinearSearch {
    public static void main(String[] args) {

        int[] array = {9,1,8,2,7,3,6,4,5};

        int index = linearSearch(array, 2);

        if(index != -1) { // element found
            System.out.println("Element found at index: " + index);
        }
        else {
            System.out.println("Element not found");

        }
    }

    private static int linearSearch(int[] array, int value) {
        // loop through array one element at a time
        for(int i = 0; i < array.length; i++) {
            if(array[i] == value) {
                return i; // Returns index
            }
        }
        return -1; // Sentinel vale - In case noting found
    }
}
