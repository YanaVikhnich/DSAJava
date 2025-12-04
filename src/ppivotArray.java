public class ppivotArray {
    public static void main(String[] args) {
        int[] array = {3, 4, 5, 6, 7, 0, 1, 2};
        int target = 6;
        int result;
        int pivot = searchPivot(array);

        if(array[0] < target) {
            result = binarySearch(0 , pivot, array, target);
        } else {
            result = binarySearch(pivot, array.length - 1, array, target);
        }
        System.out.println(result);
    }



   public static int searchPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] < arr[mid + 1] || arr[mid] < arr[mid - 1]) {
                return mid;
            } else if (arr[start] > arr[mid]) {
                start = mid +1;
            } else {
                end = mid-1;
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
}
