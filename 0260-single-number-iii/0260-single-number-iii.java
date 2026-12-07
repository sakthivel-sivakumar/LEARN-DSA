class Solution {
    public int[] singleNumber(int[] arr) {
        int n = arr.length; int index = 0;
        int res[] = new int[2];
       for(int i=0;i<n;i++){
        int c = 1;
        for(int j= 0 ;j<n;j++){
            if(i!=j && arr[i] == arr[j])
            c++;
        }
        if(c == 1)
            res[ index++ ] = arr[i];
       } 
       return res;
    }
}