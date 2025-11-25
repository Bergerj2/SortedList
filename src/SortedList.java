import java.util.ArrayList;
import java.util.List;

public class SortedList {
    private final List<String> data;

    public SortedList() {
        this.data = new ArrayList<>();
    }

    private int binarySearch(String target) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = target.compareTo(data.get(mid));

            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -(low + 1);
    }

    public void add(String s) {
        if (s == null) {
            throw new IllegalArgumentException("Cannot add null elements.");
        }

        int index = binarySearch(s);

        if (index < 0) {
            index = -(index + 1);
        }
        data.add(index, s);
    }

    public int search(String target) {
        return binarySearch(target);
    }

    @Override
    public String toString() {
        if (data.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Sorted List:\n");
        for (int i = 0; i < data.size(); i++) {
            sb.append(String.format("  [%d]: %s\n", i, data.get(i)));
        }
        return sb.toString();
    }
}