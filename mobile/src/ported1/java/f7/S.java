package f7;

/** ReversedViews.kt */
public final class S extends f7.e {
    public final java.util.List e;

    public S(java.util.List delegate) {
        super();
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        this.e = delegate;
    }

    public static final java.util.List c(f7.S item) {
        return item.e;
    }

    public int a() {
        java.util.List list = this.e;
        return list.size();
    }

    public void add(int value, Object object) {
        java.util.List list = this.e;
        int value2 = f7.y.R((java.util.List) this, value);
        list.add(value2, object);
    }

    public Object b(int value) {
        java.util.List list = this.e;
        int value2 = f7.y.P((java.util.List) this, value);
        return list.remove(value2);
    }

    public void clear() {
        java.util.List list = this.e;
        list.clear();
    }

    public Object get(int value) {
        java.util.List list = this.e;
        int value2 = f7.y.P((java.util.List) this, value);
        return list.get(value2);
    }

    public java.util.Iterator iterator() {
        java.util.ListIterator listIterator = this.listIterator(0);
        return listIterator;
    }

    public java.util.ListIterator listIterator() {
        return this.listIterator(0);
    }

    public java.util.ListIterator listIterator(int value) {
        f7.S$a item = new f7.S$a(this, value);
        return item;
    }

    public Object set(int value, Object object) {
        java.util.List list = this.e;
        int value2 = f7.y.P((java.util.List) this, value);
        return list.set(value2, object);
    }
}
