package I2;

/** Comparisons.kt */
public final class X$f implements java.util.Comparator {
    public final java.util.Comparator e;

    public X$f(java.util.Comparator comparator) {
        this.e = comparator;
    }

    public final int compare(Object object, Object object2) {
        java.util.Comparator comparator = this.e;
        int value = comparator.compare(object, object2);
        if (value == 0) {
            I2.X$b item = (I2.X$b) object;
            String text = item.c();
            I2.X$b item2 = (I2.X$b) object2;
            String text2 = item2.c();
            return i7.a.d((Comparable) text, (Comparable) text2);
        }
        return value;
    }
}
