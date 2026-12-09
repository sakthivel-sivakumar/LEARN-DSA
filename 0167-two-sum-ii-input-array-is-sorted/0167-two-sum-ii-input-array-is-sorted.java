class Solution {
    public int[] twoSum(int[] arr, int t) {
        int left = 0;
        int right = arr.length - 1;
        while(left < right)
        {
            if(arr[left] + arr[right] == t)
                return new int[]{left+1,right+1};
            else if(arr[left] + arr[right] < t)
                left++;
            else
                right--;
        }
         return new int[]{-1,-1};
    }
}