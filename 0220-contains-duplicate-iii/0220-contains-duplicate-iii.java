import java.util.*;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        Map<Long, Long> buckets = new HashMap<>();
        long bucketSize = (long) valueDiff + 1;

        for (int i = 0; i < nums.length; i++) {
            long num = nums[i];
            long bucketId = getBucketId(num, bucketSize);

            if (buckets.containsKey(bucketId)) {
                return true;
            }

            if (buckets.containsKey(bucketId - 1) && Math.abs(num - buckets.get(bucketId - 1)) <= valueDiff) {
                return true;
            }

            if (buckets.containsKey(bucketId + 1) && Math.abs(num - buckets.get(bucketId + 1)) <= valueDiff) {
                return true;
            }

            buckets.put(bucketId, num);

            if (i >= indexDiff) {
                long oldBucketId = getBucketId(nums[i - indexDiff], bucketSize);
                buckets.remove(oldBucketId);
            }
        }

        return false;
    }

    private long getBucketId(long num, long bucketSize) {
        return (num >= 0) ? num / bucketSize : (num + 1) / bucketSize - 1;
    }
}