package k8;

/** UnmodifiableLazyStringList.java */
public class x$b implements java.util.Iterator {
    public java.util.Iterator e;
    public final k8.x i;

    public x$b(k8.x item) {
        this.i = item;
        k8.o item2 = k8.x.a(item);
        java.util.Iterator iterator = ((java.util.List) item2).iterator();
        this.e = iterator;
    }

    public String a() {
        java.util.Iterator iterator = this.e;
        Object object = iterator.next();
        return (String) object;
    }

    public boolean hasNext() {
        java.util.Iterator iterator = this.e;
        return iterator.hasNext();
    }

    public Object next() {
        String text = this.a();
        return text;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }
}
