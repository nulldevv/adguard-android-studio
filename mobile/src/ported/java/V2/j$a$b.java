package V2;

/** Comparisons.kt */
public final class j$a$b implements java.util.Comparator {
    public j$a$b() {}

    public final int compare(Object object, Object object2) {
        c1.g item = (c1.g) object2;
        long value = item.d();
        Long item2 = Long.valueOf(value);
        c1.g item3 = (c1.g) object;
        long value2 = item3.d();
        Long item4 = Long.valueOf(value2);
        return i7.a.d((Comparable) item2, (Comparable) item4);
    }
}
