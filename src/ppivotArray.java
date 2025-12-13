public class ppivotArray {
    public static void main(String[] args) {
        int[] array = {3, 4, 5, 6, 7, 0, 1, 2};
        int result = search(array, 6);


        System.out.println(result);
    }

static int search(int[] nums, int target) {
        int pivot = searchPivot(nums);

        if(pivot == -1) {
            //just binary search
          return  binarySearch(0, nums.length - 1, nums, target);
        }
        if(nums[pivot] == target) {
            return pivot;
        }
        if(target >= nums[0]) {
            return binarySearch(0, pivot-1, nums, target);

        }
        else {
            return binarySearch(pivot+1, nums.length-1, nums, target);
        }
    }

    //this won't work for duplicate values
   public static int searchPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (mid < end && arr[mid] > arr[mid + 1] ){
                return mid;
            }
            if(mid > start && arr[mid] < arr[mid - 1]) {
                return mid -1;
            } else if ( arr[start] <= arr[mid]) {
                end  = mid - 1;
            } else {
                start = mid+1;
            }
        }
       return -1;
    }
    static int binarySearch(int start, int end, int[] arr, int target){
        while(start <= end){
            int mid = start + (end-start)/2;
            if(target == arr[mid]){
                return mid;
            }
            if(target > arr[mid]){
                start = mid +1;
            }
            else{
                end = mid -1;
            }
        }
        return -1;
    }
    public static int searchPivotWithDuplicates(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (mid < end && arr[mid] > arr[mid + 1] ){
                return mid;
            }
            if(mid > start && arr[mid] < arr[mid - 1]) {
                return mid -1;
            }
            if(arr[start] == arr[mid] && arr[mid] == arr[end]) {
                if(arr[start] > arr[start+1]) {
                    return start;
                }
                start++;
                if(arr[end] < arr[end -1] ) {
                    return end -1;
                }
                end--;
            }
            else if(arr[start] < arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end])) {
                start = mid +1;
            }
            else {
                end = mid -1;
            }
        }
        return -1;
    }
}
