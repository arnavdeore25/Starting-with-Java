/* You are given an integer array nums and an integer target.
Return the number of subarrays of nums in which target is the majority element. */


public class MajoritySubarray {

        public static long count(int[] nums, int target) {
        int n = nums.length;
        int size = 2 * n + 3;
        long[] freq = new long[size];
        long[] less = new long[size];

        int cur = n + 1;
        freq[cur] = 1;
        for (int v = cur + 1; v < size; v++)
        {
            less[v] = 1;
        }

        long ans = 0;
        for (int x : nums) {
            int nxt;
            if (x == target) {
                nxt = cur + 1;
                less[nxt] = less[cur] + freq[cur];
            } else {
                nxt = cur - 1;
                less[nxt] = less[cur] - freq[nxt];
            }

            cur = nxt;
            ans += less[cur];
            freq[cur]++;
        }
        return ans;
        }

      public static void main(String[] args) {
        int[] nums1 = {1,3,4,5,6,9};
        int target1 = 2;
        System.out.println(count(nums1,target1));

        int[] nums2 = {1,1,1,4};
        int target2 =1;
        System.out.println(count(nums2,target2));

        int[] nums3 = {9,8,7};
        int target3 = 16;
        System.out.println(count(nums3, target3));
    }
}
