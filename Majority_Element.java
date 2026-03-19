class Solution {
    public int majorityElement(int[] nums) {
         int n = nums.length;
          

        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
            if (countMap.get(num) > n / 2) {
                return num;
            }
        }
            
        //     for (int i = 0; i < n; i++) {
        //     int count = 0;
        //     for (int j = 0; j < n; j++) {
        //         if (nums[i] == nums[j]) {
        //             count++;
        //         }
        //     }

        //     if (count > n / 2) {
        //         return nums[i];
        //     }
        // }
       
        return -1;
        
    }
}
