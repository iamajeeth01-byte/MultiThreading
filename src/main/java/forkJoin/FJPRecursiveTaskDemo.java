package forkJoin;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.atomic.AtomicInteger;

public class FJPRecursiveTaskDemo  {

    public static void main(String[] args) {
        int[] arr = new int[100];

        Random random = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(10) + 1;
        }
        System.out.println("input: "+ Arrays.toString(arr));

        int searchElement = random.nextInt(10) + 1;
        System.out.println("searchElement: "+ searchElement);

        ForkJoinPool forkJoinPool = new ForkJoinPool(Runtime.getRuntime().availableProcessors());
        SearchOccurrence searchOccurrenceTask = new SearchOccurrence(arr, 0, arr.length - 1, searchElement);
        int occurrence = forkJoinPool.invoke(searchOccurrenceTask);

        System.out.printf("%d occurred %d times", searchElement, occurrence);
    }

}


class SearchOccurrence extends RecursiveTask<Integer> {

    int[] arr;
    int start;
    int end;
    int searchElement;


    public SearchOccurrence(int[] arr, int start, int end, int searchElement) {
        this.arr = arr;
        this.start = start;
        this.end = end;
        this.searchElement = searchElement;
    }

    /**
     * @return Integer
     */
    @Override
    protected Integer compute() {
        int size = end - start + 1;
        if (size > 10) {

            int mid = (start + end) / 2;

            SearchOccurrence task1 = new SearchOccurrence(arr, start, mid, searchElement);
            SearchOccurrence task2 = new SearchOccurrence(arr, mid + 1, end, searchElement);
            System.out.println("start: "+ start + " end: "+ end + " mid: "+ mid);
            task1.fork();
            task2.fork();

            return task1.join() + task2.join();

        } else {
            return search();
        }
    }

    private Integer search() {

        AtomicInteger occurrence = new AtomicInteger();

        for (int i = start; i <= end; i++) {

            if (arr[i] == searchElement) {
                occurrence.incrementAndGet();
            }

        }

        return occurrence.get();

    }
}
