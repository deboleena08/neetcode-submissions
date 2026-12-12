class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[][] arr = new int[nums.length][2];
        for(int i = 0; i < nums.length; i++){
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        Arrays.sort(arr, (a,b) -> Integer.compare(a[0], b[0]));

        int s = 0, e = nums.length - 1;

        while(s < e){
            int sum = arr[s][0] + arr[e][0];

            if(sum < target) s++;
            else if(sum > target)   e--;
            else return new int[]{Math.min(arr[s][1], arr[e][1]), Math.max(arr[s][1], arr[e][1])};
        }

        return new int[]{-1,-1};
    }
}
