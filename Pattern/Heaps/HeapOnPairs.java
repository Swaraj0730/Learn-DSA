
package Pattern.Heaps;

import java.util.PriorityQueue;

public class HeapOnPairs {

    static class Pair {
        int first;
        String second;

        Pair(int f, String s) {
            first = f;
            second = s;
        }
    }

    public static void main(String[] args) {

        // Min on first and min on second
        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (a.first != b.first) {
                        return Integer.compare(a.first, b.first);
                    }
                    return a.second.compareTo(b.second);
                });

        // Min on first and max on second
        PriorityQueue<Pair> pq1 = new PriorityQueue<>(
                (a, b) -> {
                    if (a.first != b.first) {
                        return Integer.compare(a.first, b.first);
                    }
                    return b.second.compareTo(a.second);
                });

        // Max on first and min on second
        PriorityQueue<Pair> pq2 = new PriorityQueue<>(
                (a, b) -> {
                    if (a.first != b.first) {
                        return Integer.compare(b.first, a.first);
                    }
                    return a.second.compareTo(b.second);
                });

        // Max on first and max on second
        PriorityQueue<Pair> pq3 = new PriorityQueue<>(
                (a, b) -> {
                    if (a.first != b.first) {
                        return Integer.compare(b.first, a.first);
                    }
                    return b.second.compareTo(a.second);
                });

        pq.add(new Pair(1, "apple"));
        pq.add(new Pair(2, "raspberry"));
        pq.add(new Pair(3, "pineapple"));
        pq.add(new Pair(4, "mango"));

        while (!pq.isEmpty()) {
            Pair p = pq.poll();
            System.out.println(p.first + " " + p.second);
        }
    }
}
