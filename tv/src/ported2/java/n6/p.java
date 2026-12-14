package n6;

/** PrimitiveIterators.kt */
public abstract class p implements java.util.Iterator, C6.a {
    public p() {}

    public abstract char a();

    public Object next() {
        char value = this.a();
        Character character = Character.valueOf(value);
        return character;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
