class Solution {
    public List<Boolean> kidsWithCandies(int[] arr, int ec) {
        List<Boolean> res = new ArrayList<>();
        int n = arr.length;
        for(int i=0;i<n;i++){
            int cc = arr[i] + ec;
            int xy = 0;
            for(int j= 0 ;j<n;j++){
                if(i!=j && cc < arr[j]){
                    res.add(false);
                    xy++;
                    break;
                }
            }
            if(xy == 0)
            res.add(true);
        }
        return res;
    }
}
