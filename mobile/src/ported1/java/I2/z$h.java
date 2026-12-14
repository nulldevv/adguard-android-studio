package I2;

/** Comparisons.kt */
public final class z$h implements java.util.Comparator {
    public final java.util.Comparator e;

    public z$h(java.util.Comparator comparator) {
        this.e = comparator;
    }

    public final int compare(Object object, Object object2) {
        java.util.Comparator comparator = this.e;
        int value = comparator.compare(object, object2);
        if (value == 0) {
            p1.d item = (p1.d) object;
            p1.a item2 = item.a();
            int value2 = item2.b();
            Integer integer = Integer.valueOf(value2);
            p1.d item3 = (p1.d) object2;
            p1.a item4 = item3.a();
            int value3 = item4.b();
            Integer integer2 = Integer.valueOf(value3);
            return i7.a.d((Comparable) integer, (Comparable) integer2);
        }
        return value;
    }
}
