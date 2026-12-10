class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int left = 0;
        double curr_sum = 0;
        double max_sum = Integer.MIN_VALUE;
        for(int right = 0; right < arr.length ; right++){
            curr_sum = curr_sum + arr[right];

            if(right - left + 1 > k){
               curr_sum = curr_sum - arr[left]; 
               left++;
            }

             if(right - left + 1 == k)
                max_sum = Math.max(max_sum , curr_sum);
        }

        return max_sum/k;
    }
}