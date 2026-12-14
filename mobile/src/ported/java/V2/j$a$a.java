package V2;

/** Comparisons.kt */
public final class j$a$a implements java.util.Comparator {
    public j$a$a() {}

    public final int compare(Object object, Object object2) {
        W2.a item = (W2.a) object2;
        long value = item.c();
        Long item2 = Long.valueOf(value);
        W2.a item3 = (W2.a) object;
        long value2 = item3.c();
        Long item4 = Long.valueOf(value2);
        return i7.a.d((Comparable) item2, (Comparable) item4);
    }
}
