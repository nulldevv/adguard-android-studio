package v0;

/** Comparisons.kt */
public final class a$c implements java.util.Comparator {
    public a$c() {}

    public final int compare(Object object, Object object2) {
        v0.a$b item = (v0.a$b) object;
        long value = item.b();
        Long item2 = Long.valueOf(value);
        v0.a$b item3 = (v0.a$b) object2;
        long value2 = item3.b();
        Long item4 = Long.valueOf(value2);
        return q6.a.d((Comparable) item2, (Comparable) item4);
    }
}
