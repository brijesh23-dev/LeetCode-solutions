class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int el : nums) {
            if (!map.containsKey(el)) {
                map.put(el, 1);
            } else {
                map.put(el,map.get(el) + 1);
            }
        }

        for (int key : map.keySet()) {
            if (map.get(key) > n / 2) {
                return key;
            }
        }

        return -1;
    }
}
