package x5;

/** Comparisons.kt */
public final class m$a implements java.util.Comparator {
    public m$a() {}

    public final int compare(Object object, Object object2) {
        Thread thread = (Thread) object;
        long value = thread.getId();
        Long item = Long.valueOf(value);
        Thread thread2 = (Thread) object2;
        long value2 = thread2.getId();
        Long item2 = Long.valueOf(value2);
        return i7.a.d((Comparable) item, (Comparable) item2);
    }
}
