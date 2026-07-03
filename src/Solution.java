import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> m = new HashMap<>();
        int cnt = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == nums[i + 1]) {
                cnt++;
            }
            m.put(nums[i], cnt);
        }
        for (int i = 0; i < m.size(); i++) {
            if (m.get(i) > (nums.length / 2)) {
                return 0;
            }
        }
        return 0;
    }
}
