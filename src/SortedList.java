import java.util.ArrayList;

public class SortedList {

    private ArrayList<String> data;

    public SortedList() {
        data = new ArrayList<>();
    }

    public void add(String value) {
        int index = binarySearch(value);


        data.add(index, value);
    }


    public int binarySearch(String value) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            String midValue = data.get(mid);
            int comparison = value.compareToIgnoreCase(midValue);

            if (comparison == 0) {
                return mid; // found
            } else if (comparison < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public int size() {
        return data.size();
    }

    public String get(int index) {
        return data.get(index);
    }

    @Override
    public String toString() {
        return data.toString();
    }
}

