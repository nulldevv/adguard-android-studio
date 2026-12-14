package I2;

/** Comparisons.kt */
public final class D$i implements java.util.Comparator {
    public D$i() {}

    public final int compare(Object object, Object object2) {
        I2.D$c item = (I2.D$c) object;
        String text = item.b();
        I2.D$c item2 = (I2.D$c) object2;
        String text2 = item2.b();
        return i7.a.d((Comparable) text, (Comparable) text2);
    }
}
