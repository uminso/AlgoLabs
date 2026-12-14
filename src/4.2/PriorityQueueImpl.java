import java.util.ArrayList;
import java.util.HashMap;

public class PriorityQueueImpl implements PriorityQueue<Integer> {

    private static class Entry {
        int value;
        long operation;

        Entry(int value, long operation) {
            this.value = value;
            this.operation = operation;
        }
    }

    private ArrayList<Entry> heap = new ArrayList<>();

    private HashMap<Long, Integer> positions = new HashMap<>();

    private long operationCounter = 0;

    private long lastRemovedOperation;

    @Override
    public void enqueue(Integer value) {

        operationCounter++;
        Entry entry = new Entry(value, operationCounter);

        heap.add(entry);

        int index = heap.size() - 1;

        positions.put(operationCounter, index);

        siftUp(index);
    }

    @Override
    public Integer dequeueMax() {

        if (heap.isEmpty()) {
            return null;
        }

        Entry max = heap.get(0);

        lastRemovedOperation = max.operation;

        positions.remove(max.operation);

        int lastIndex = heap.size() - 1;

        if (lastIndex == 0) {
            heap.remove(0);
            return max.value;
        }

        Entry last = heap.remove(lastIndex);

        heap.set(0, last);

        positions.put(last.operation, 0);

        siftDown(0);

        return max.value;
    }

    @Override
    public void increment(long operation, Integer addition) {

        Integer index = positions.get(operation);

        if (index == null) {
            return;
        }

        Entry entry = heap.get(index);

        int oldValue = entry.value;

        entry.value += addition;

        if (entry.value > oldValue) {
            siftUp(index);
        } else if (entry.value < oldValue) {
            siftDown(index);
        }
    }

    private void siftUp(int index) {

        while (index > 0) {

            int parent = (index - 1) / 2;

            if (heap.get(parent).value >= heap.get(index).value) {
                break;
            }

            swap(index, parent);

            index = parent;
        }
    }

    private void siftDown(int index) {

        int size = heap.size();

        while (true) {

            int left = 2 * index + 1;
            int right = 2 * index + 2;

            int largest = index;

            if (left < size &&
                    heap.get(left).value > heap.get(largest).value) {
                largest = left;
            }

            if (right < size &&
                    heap.get(right).value > heap.get(largest).value) {
                largest = right;
            }

            if (largest == index) {
                break;
            }

            swap(index, largest);

            index = largest;
        }
    }

    private void swap(int first, int second) {

        Entry temp = heap.get(first);

        heap.set(first, heap.get(second));

        heap.set(second, temp);

        positions.put(heap.get(first).operation, first);

        positions.put(heap.get(second).operation, second);
    }

    public long getLastRemovedOperation() {
        return lastRemovedOperation;
    }
}