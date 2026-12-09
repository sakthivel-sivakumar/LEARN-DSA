class Solution {
    public int maxArea(int[] arr) {
       int left = 0; int right = arr.length - 1;
       int maxWater = 0;

       while(left < right){
         int h = Math.min(arr[left] , arr[right]);
         int l = right - left;
         int water = h * l;
         maxWater = Math.max(water , maxWater);
         if(arr[left] < arr[right])
             left++;
         else
            right--;
       } 
       return maxWater;
    }
}