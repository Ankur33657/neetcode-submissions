class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int num : nums) {
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }

        List<List<Integer>> li = new ArrayList<>();
        for (Integer key : mp.keySet()) {
            li.add(List.of(key, mp.get(key)));
        }

        li.sort((a, b) -> Integer.compare(b.get(1), a.get(1)));

        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = li.get(i).get(0);
        }
        return res;
    }
}