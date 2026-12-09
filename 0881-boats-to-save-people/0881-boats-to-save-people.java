class Solution {
    public int numRescueBoats(int[] arr, int limit) {
        Arrays.sort(arr);
        int left = 0; int right = arr.length-1;

        int trip = 0;
        while(left <= right){
            if(arr[left] + arr[right] <= limit)
                left++; 
            trip++;
            right--;
        }
        return trip;
    }
}