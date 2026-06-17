import java.util.*;

class HeapNode {
    long timestamp;
    int chunkNo;
    int index;

    HeapNode(long timestamp, int chunkNo, int index) {
        this.timestamp = timestamp;
        this.chunkNo = chunkNo;
        this.index = index;
    }
}

public class IPLAdImpressionArchive {

    public static List<Long> kWayMerge(List<List<Long>> chunks) {

        PriorityQueue<HeapNode> minHeap =
                new PriorityQueue<>(Comparator.comparingLong(a -> a.timestamp));

        List<Long> result = new ArrayList<>();

        for (int i = 0; i < chunks.size(); i++) {
            if (!chunks.get(i).isEmpty()) {
                minHeap.add(new HeapNode(chunks.get(i).get(0), i, 0));
            }
        }

        while (!minHeap.isEmpty()) {

            HeapNode current = minHeap.poll();
            result.add(current.timestamp);

            int chunk = current.chunkNo;
            int nextIndex = current.index + 1;

            if (nextIndex < chunks.get(chunk).size()) {
                minHeap.add(
                    new HeapNode(
                        chunks.get(chunk).get(nextIndex),
                        chunk,
                        nextIndex
                    )
                );
            }
        }

        return result;
    }

    public static void main(String[] args) {

        List<List<Long>> chunks = new ArrayList<>();

        chunks.add(Arrays.asList(1001L, 1005L, 1010L));
        chunks.add(Arrays.asList(1002L, 1006L, 1011L));
        chunks.add(Arrays.asList(1003L, 1007L, 1012L));
        chunks.add(Arrays.asList(1004L, 1008L, 1013L));

        System.out.println("Merged Timestamp-Sorted Logs:");

        List<Long> sortedLogs = kWayMerge(chunks);

        for (Long timestamp : sortedLogs) {
            System.out.print(timestamp + " ");
        }
    }
}
