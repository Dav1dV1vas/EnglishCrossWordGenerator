package ec.edu.espoch.englishcrosswordgenerator.structures;

import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import java.util.LinkedList;
import java.util.Queue;

public class WordQueue {

    private Queue<WordItem> queue;

    public WordQueue() {
        this.queue = new LinkedList<>();
    }

    public void enqueue(WordItem word) {
        if (word != null) {
            queue.offer(word);
        }
    }

    public WordItem dequeue() {
        return queue.poll();
    }

    public WordItem peek() {
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    public void clear() {
        queue.clear();
    }
}