class Solution {
    public int[] smallerNumbersThanCurrent(int[] arr) {
        int n = arr.length;
        int res[] = new int[n];
        for(int i=0;i<n;i++){
            int c = 0;
            for(int j=0;j<n;j++){
                if(i != j && arr[j] < arr[i])
                c++;
            }
            // ith element --> count 
            res[ i ] = c;
        }
        return res;

    }
}