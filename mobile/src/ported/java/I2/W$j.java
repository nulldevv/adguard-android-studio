package I2;

/** Comparisons.kt */
public final class W$j implements java.util.Comparator {
    public W$j() {}

    public final int compare(Object object, Object object2) {
        I2.W$f item = (I2.W$f) object2;
        long value = item.g();
        Long item2 = Long.valueOf(value);
        I2.W$f item3 = (I2.W$f) object;
        long value2 = item3.g();
        Long item4 = Long.valueOf(value2);
        return i7.a.d((Comparable) item2, (Comparable) item4);
    }
}
