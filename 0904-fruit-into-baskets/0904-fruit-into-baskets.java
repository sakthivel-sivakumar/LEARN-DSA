class Solution {
    public int totalFruit(int[] arr) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int left = 0;
        int maxFruits = 0;
        for(int right = 0 ; right < arr.length ; right++){
            hm.put(arr[right] , hm.getOrDefault(arr[right] , 0)  + 1);

            while(hm.size() > 2){
                hm.put(arr[left] , hm.get(arr[left]) - 1);
                if(hm.get(arr[left]) == 0)
                    hm.remove(arr[left]);
                left++;
            }

            maxFruits = Math.max(maxFruits , right - left + 1);
        }

        return maxFruits;

    }
}