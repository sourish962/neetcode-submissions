class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Step 1: Count the frequency of each element
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        // Step 2: Convert HashMap entries into ArrayList
        ArrayList<Map.Entry<Integer, Integer>> list =
            new ArrayList<>(map.entrySet());

        // Step 3: Sort entries by descending frequency
        list.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        // Step 4: Retrieve the first k keys
        int[] result = new int[k];

        for(int i = 0; i < k; i++){
            result[i] = list.get(i).getKey();
        }

        return result;
    }
}
