package f7;

/** ReversedViews.kt */
public class T extends f7.c {
    public final java.util.List i;

    public T(java.util.List delegate) {
        super();
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        this.i = delegate;
    }

    public static final java.util.List b(f7.T item) {
        return item.i;
    }

    public int a() {
        java.util.List list = this.i;
        return list.size();
    }

    public Object get(int value) {
        java.util.List list = this.i;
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
        f7.T$a item = new f7.T$a(this, value);
        return item;
    }
}
