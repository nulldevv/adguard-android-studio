package V2;

/** Comparisons.kt */
public final class e$b$a implements java.util.Comparator {
    public e$b$a() {}

    public final int compare(Object object, Object object2) {
        c1.e item = (c1.e) object2;
        long value = item.e();
        Long item2 = Long.valueOf(value);
        c1.e item3 = (c1.e) object;
        long value2 = item3.e();
        Long item4 = Long.valueOf(value2);
        return i7.a.d((Comparable) item2, (Comparable) item4);
    }
}
