import java.util.*;

class PeekingIterator implements Iterator<Integer> {
    private Iterator<Integer> iterator;
    private Integer cached;

    public PeekingIterator(Iterator<Integer> iterator) {
        this.iterator = iterator;
        this.cached = null;
    }

    public Integer peek() {
        if (cached == null) {
            cached = iterator.next();
        }
        return cached;
    }

    @Override
    public Integer next() {
        if (cached != null) {
            Integer result = cached;
            cached = null;
            return result;
        }
        return iterator.next();
    }

    @Override
    public boolean hasNext() {
        return cached != null || iterator.hasNext();
    }
}