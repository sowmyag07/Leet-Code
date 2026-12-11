class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;

        int[] count = new int[n + 1];

        for (int i = 0; i < n; i++) {
            count[nums[i]]++;
        }

        ArrayList<Integer> num = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (count[i] == 0) {
                num.add(i);
            }
        }

        return num;
    }
}