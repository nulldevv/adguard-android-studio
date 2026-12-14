package s7;

/** UnmodifiableLazyStringList.java */
public class x extends java.util.AbstractList implements java.util.RandomAccess, s7.o {
    public final s7.o e;

    public x(s7.o item) {
        super();
        this.e = item;
    }

    public static s7.o a(s7.x item) {
        return item.e;
    }

    public void A0(s7.d item) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public String b(int value) {
        s7.o item = this.e;
        Object object = ((java.util.List) item).get(value);
        return (String) object;
    }

    public Object get(int value) {
        String text = this.b(value);
        return text;
    }

    public java.util.List i() {
        s7.o item = this.e;
        return item.i();
    }

    public java.util.Iterator iterator() {
        s7.x$b item = new s7.x$b(this);
        return item;
    }

    public java.util.ListIterator listIterator(int value) {
        s7.x$a item = new s7.x$a(this, value);
        return item;
    }

    public s7.o m() {
        return this;
    }

    public s7.d s0(int value) {
        s7.o item = this.e;
        return item.s0(value);
    }

    public int size() {
        s7.o item = this.e;
        return ((java.util.List) item).size();
    }
}
