class Solution {
    public void moveZeroes(int[] arr) {
        int left = 0;
        int right = 0;
        for(   ; right < arr.length; right++){
            if(arr[right] != 0){
                int t = arr[left];
                arr[left] = arr[right];
                arr[right] = t;
                left++;
            }
        }
    }
}