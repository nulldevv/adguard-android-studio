package W2;

/** Comparisons.kt */
public final class c$d implements java.util.Comparator {
    public final java.util.Comparator e;

    public c$d(java.util.Comparator comparator) {
        this.e = comparator;
    }

    public final int compare(Object object, Object object2) {
        java.util.Comparator comparator = this.e;
        int value = comparator.compare(object, object2);
        if (value == 0) {
            W2.a item = (W2.a) object;
            h.d$d item2 = item.b();
            String text = item2.a();
            W2.a item3 = (W2.a) object2;
            h.d$d item4 = item3.b();
            String text2 = item4.a();
            return i7.a.d((Comparable) text, (Comparable) text2);
        }
        return value;
    }
}
