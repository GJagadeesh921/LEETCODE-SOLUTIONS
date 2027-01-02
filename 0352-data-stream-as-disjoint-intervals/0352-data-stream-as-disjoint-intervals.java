import java.util.*;

class SummaryRanges {
    private TreeMap<Integer, Integer> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int value) {
        Map.Entry<Integer, Integer> floorEntry = map.floorEntry(value);

        if (floorEntry != null && floorEntry.getValue() >= value) {
            return;
        }

        boolean mergeWithLeft = floorEntry != null && floorEntry.getValue() == value - 1;
        Integer ceilingKey = map.ceilingKey(value);
        boolean mergeWithRight = ceilingKey != null && ceilingKey == value + 1;

        if (mergeWithLeft && mergeWithRight) {
            map.put(floorEntry.getKey(), map.get(ceilingKey));
            map.remove(ceilingKey);
        } else if (mergeWithLeft) {
            map.put(floorEntry.getKey(), value);
        } else if (mergeWithRight) {
            int end = map.get(ceilingKey);
            map.remove(ceilingKey);
            map.put(value, end);
        } else {
            map.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] result = new int[map.size()][2];
        int idx = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            result[idx][0] = entry.getKey();
            result[idx][1] = entry.getValue();
            idx++;
        }

        return result;
    }
}