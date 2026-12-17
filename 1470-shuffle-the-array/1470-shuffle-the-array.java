class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] res = new int[2*n];
        int k = 0;
        int j = n;
        for(int i = 0; i<2*n; i+=2){
            res[i] = nums[k++];
            res[i+1] = nums[j++];
        }
        return res;
    }
}