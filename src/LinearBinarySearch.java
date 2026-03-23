public class LinearBinarySearch {
    public static void main(String[] args) {
//        int nums[] = {5,7,9,11,13};
        int nums[] = new int [1000000];
        int target = 9;

        // =================== Linear search ============================
        /*
        * Starts at index 0
        * Loops through every element until it finds the target
        * Steps = how many elements you check
        * If target is at the end, you check all 1000 elements (1000 steps)
        * If target isn't there, you check all 1000 elements (1000 steps)
        * */

        int result1 = linerSearch(nums, target);
        int result2 = binarySearch(nums, target, 0, nums.length-1, 0); // Add recursive function

        if(result1 != -1)
            System.out.println("Element found at Index: " + result1);
        else
            System.out.println("Element not found");

    }

    public static int linerSearch(int[] nums, int target) {
        int steps = 0;
        // use simple loop for search
        // Starts from 0 and checks length of array
        for(int i=0; i<nums.length; i++) {
            steps++;
            if (nums[i] == target) { // i = the element
                System.out.println("Steps taken by linear: " + steps);
                return i;          // returns the index
            }
        }
        System.out.println("Steps taken by linear: " + steps);
        return -1;
    }

    // ====================== Binary Search ===================
    /*
    * Finds the middle element
    * If it's the target, return (1 step)
    * If target is bigger, search the right half — pass mid+1 as new left bound
    * If target is smaller, search the left half — pass mid-1 as new right bound
    * Each call eliminates half the remaining elements
    * steps + 1 tracks how many times you split the array
    * */

    public static int binarySearch(int[] nums, int target, int left, int right, int steps) {

//        int steps = 0;
//        int left = 0;
//        int right = nums.length-1;

        // Recursive, no need for loop
        if(left <= right) {
            int mid = (left + right)/2; // Finds the midrange
            if(nums[mid] == target) {
                System.out.println("Steps taken by Binary: " + steps);
                return mid;
            }
            else if(nums[mid] < target)
                return binarySearch(nums,target, mid+1, right, steps +1);
            else
                return binarySearch(nums, target, left, mid-1, steps +1);

        }

//        while(left <= right) {
//            steps++;
//            int mid = (left + right)/2;
//
//            if(nums[mid] == target) {
//                System.out.println("Steps taken by Binary: " + steps);
//                return mid;
//            }
//            else if(nums[mid] < target) {
//                left = mid +1;
//            }
//            else
//                right = mid -1;
//        }

        System.out.println("Steps taken by Binary: " + steps);
        return -1;
    }
}