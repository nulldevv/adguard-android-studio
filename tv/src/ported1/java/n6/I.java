package n6;

/** PrimitiveIterators.kt */
public abstract class I implements java.util.Iterator, C6.a {
    public I() {}

    public final Integer nextTyped() {
        int value = this.nextInt();
        return Integer.valueOf(value);
    }

    public Object next() {
        int value = this.nextInt();
        Integer integer = Integer.valueOf(value);
        return integer;
    }

    public abstract int nextInt();

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
