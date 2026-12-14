package f7;

/** PrimitiveIterators.kt */
public abstract class J implements java.util.Iterator, u7.a {
    public J() {}

    public final Long nextTyped() {
        long value = this.nextLong();
        return Long.valueOf(value);
    }

    public Object next() {
        long value = this.nextLong();
        Long item = Long.valueOf(value);
        return item;
    }

    public abstract long nextLong();

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
