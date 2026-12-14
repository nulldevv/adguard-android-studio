package f7;

/** PrimitiveIterators.kt */
public abstract class o implements java.util.Iterator, u7.a {
    public o() {}

    public final Boolean nextTyped() {
        boolean flag = this.nextBoolean();
        return Boolean.valueOf(flag);
    }

    public Object next() {
        boolean flag = this.nextBoolean();
        Boolean item = Boolean.valueOf(flag);
        return item;
    }

    public abstract boolean nextBoolean();

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
