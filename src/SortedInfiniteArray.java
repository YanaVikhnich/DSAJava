public class SortedInfiniteArray {
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170};
        int ans = searchNumber(arr, 10);
        System.out.println(ans);
    }

    static int searchNumber(int[] arr, int target)
    {
        int start = 0;
        int end =1;
        while(arr[end] < target){
            start = end + 1;
            end = start *2 + 1;
        }
        return binarySearch(start, end, arr,target );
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
