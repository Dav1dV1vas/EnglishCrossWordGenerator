package ec.edu.espoch.englishcrosswordgenerator.structures;

import ec.edu.espoch.englishcrosswordgenerator.model.WordPlacement;
import java.util.Stack;

public class PlacementStack {

    private Stack<WordPlacement> stack;

    public PlacementStack() {
        this.stack = new Stack<>();
    }

    public void push(WordPlacement placement) {
        if (placement != null) {
            stack.push(placement);
        }
    }

    public WordPlacement pop() {
        if (stack.isEmpty()) {
            return null;
        }

        return stack.pop();
    }

    public WordPlacement peek() {
        if (stack.isEmpty()) {
            return null;
        }

        return stack.peek();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public int size() {
        return stack.size();
    }

    public void clear() {
        stack.clear();
    }
}