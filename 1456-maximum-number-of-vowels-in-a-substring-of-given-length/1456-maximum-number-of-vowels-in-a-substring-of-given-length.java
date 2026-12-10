class Solution {
    public int maxVowels(String s, int k) {
        int max_count = 0;
        int curr_count = 0;
        int left = 0;
        char arr[] = s.toCharArray();
        for(int right = 0 ; right < arr.length ; right++){
            // expand 
            if(arr[right] == 'a' || arr[right] == 'e' || arr[right] == 'o' || arr[right] == 'i'
               || arr[right] == 'u')
             curr_count++;
            
            
            //shrink
            if(right - left + 1 > k){
                if(arr[left] == 'a' || arr[left] == 'e' || arr[left] == 'o' || arr[left] == 'i'
               || arr[left] == 'u')
             curr_count--;

                left++;
            }
            
            // validate
            if(right - left + 1 == k)
                max_count = Math.max(curr_count , max_count);
            
        }

        return max_count;
    }
}