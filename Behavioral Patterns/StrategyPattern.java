/**
 * Strategy Design Pattern
 * Define family of algorithms, make them interchangeable.
 */

interface SortingStrategy {
    void sort(int[] array);
}

class BubbleSort implements SortingStrategy {
    public void sort(int[] array) {
        System.out.println("Sorting using Bubble Sort");
    }
}

class QuickSort implements SortingStrategy {
    public void sort(int[] array) {
        System.out.println("Sorting using Quick Sort");
    }
}

class MergeSort implements SortingStrategy {
    public void sort(int[] array) {
        System.out.println("Sorting using Merge Sort");
    }
}

class Sorter {
    private SortingStrategy strategy;

    public void setStrategy(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public void sort(int[] array) {
        strategy.sort(array);
    }
}

public class StrategyPattern {
    public static void main(String[] args) {
        // Usage
        Sorter sorter = new Sorter();

        sorter.setStrategy(new QuickSort());
        sorter.sort(new int[] { 5, 2, 8, 1 });

        sorter.setStrategy(new BubbleSort());
        sorter.sort(new int[] { 3, 7, 1, 9 });
    }
}