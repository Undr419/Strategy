import java.util.*;

interface SortStrategy {
    List<Integer> sort(List<Integer> numbers);
}

class BubbleSortStrategy implements SortStrategy {
    @Override
    public List<Integer> sort(List<Integer> numbers) {
        List<Integer> res = new ArrayList<>(numbers);
        int n = res.size();
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (res.get(j) > res.get(j + 1)) {
                    int tmp = res.get(j);
                    res.set(j, res.get(j + 1));
                    res.set(j + 1, tmp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return res;
    }
}

class QuickSortStrategy implements SortStrategy {
    @Override
    public List<Integer> sort(List<Integer> numbers) {
        List<Integer> res = new ArrayList<>(numbers);
        Collections.sort(res);
        return res;
    }
}

class ReverseSortStrategy implements SortStrategy {
    @Override
    public List<Integer> sort(List<Integer> numbers) {
        List<Integer> res = new ArrayList<>(numbers);
        res.sort(Collections.reverseOrder());
        return res;
    }
}

class Sorter {
    private SortStrategy strategy;

    public Sorter(SortStrategy strategy) {
        this.strategy = strategy;
    }
    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }
    public List<Integer> sortNumbers(List<Integer> numbers) {
        if (strategy == null) throw new IllegalStateException("Strategy not set");
        return strategy.sort(numbers);
    }
}

public class Strategy {
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(5, 8, 2, 4, 1, 9, 3);

        Sorter sorter = new Sorter(new BubbleSortStrategy());
        System.out.println("BubbleSort:  " + sorter.sortNumbers(input));

        sorter.setStrategy(new QuickSortStrategy());
        System.out.println("QuickSort:   " + sorter.sortNumbers(input));

        sorter.setStrategy(new ReverseSortStrategy());
        System.out.println("ReverseSort: " + sorter.sortNumbers(input));

        // Проверка неизменяемости:
        System.out.println("Original:    " + input);
    }
}