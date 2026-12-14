package k8;

/** UnmodifiableLazyStringList.java */
public class x extends java.util.AbstractList implements java.util.RandomAccess, k8.o {
    public final k8.o e;

    public x(k8.o item) {
        super();
        this.e = item;
    }

    public static k8.o a(k8.x item) {
        return item.e;
    }

    public String b(int value) {
        k8.o item = this.e;
        Object object = ((java.util.List) item).get(value);
        return (String) object;
    }

    public Object get(int value) {
        String text = this.b(value);
        return text;
    }

    public java.util.List i() {
        k8.o item = this.e;
        return item.i();
    }

    public java.util.Iterator iterator() {
        k8.x$b item = new k8.x$b(this);
        return item;
    }

    public void l0(k8.d item) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public java.util.ListIterator listIterator(int value) {
        k8.x$a item = new k8.x$a(this, value);
        return item;
    }

    public k8.o n() {
        return this;
    }

    public k8.d s0(int value) {
        k8.o item = this.e;
        return item.s0(value);
    }

    public int size() {
        k8.o item = this.e;
        return ((java.util.List) item).size();
    }
}
