import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0, nums, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int index, int[] nums, List<Integer> current, List<List<Integer>> result) {
        if (index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // 1. Include nums[index]
        current.add(nums[index]);
        backtrack(index + 1, nums, current, result);

        // 2. Exclude nums[index] (backtrack)
        current.remove(current.size() - 1);
        backtrack(index + 1, nums, current, result);
    }
}