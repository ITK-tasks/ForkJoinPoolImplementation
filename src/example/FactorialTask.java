package example;

import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {

    private int first;
    private int last;

    public FactorialTask(int last) {
        this (1, last);
    }

    private FactorialTask (int first, int last) {
        this.first = first;
        this.last = last;
    }

    @Override
    protected Long compute() {
        if (last - first <= 2) {
            long result = 1;
            for (int i = first; i <= last; i++) {
                result = result * i;
            }
            return result;
        } else {
            int mid = (last + first) / 2;
            FactorialTask leftTask = new FactorialTask(first, mid);
            FactorialTask rightTask = new FactorialTask(mid + 1, last);
            leftTask.fork();
            long rightResult = rightTask.compute();
            long leftResult = leftTask.join();
            return rightResult * leftResult;
        }
    }
}
