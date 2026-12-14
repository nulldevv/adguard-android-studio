package L;

/** Comparisons.kt */
public final class r$e$a implements java.util.Comparator {
    public r$e$a() {}

    public final int compare(Object object, Object object2) {
        L.a item = (L.a) object;
        int value = ((Enum) item).ordinal();
        Integer integer = Integer.valueOf(value);
        L.a item2 = (L.a) object2;
        int value2 = ((Enum) item2).ordinal();
        Integer integer2 = Integer.valueOf(value2);
        return i7.a.d((Comparable) integer, (Comparable) integer2);
    }
}
