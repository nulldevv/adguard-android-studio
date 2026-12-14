package I2;

/** Comparisons.kt */
public final class D$j implements java.util.Comparator {
    public D$j() {}

    public final int compare(Object object, Object object2) {
        I2.D$a item = (I2.D$a) object;
        String text = item.c();
        I2.D$a item2 = (I2.D$a) object2;
        String text2 = item2.c();
        return i7.a.d((Comparable) text, (Comparable) text2);
    }
}
