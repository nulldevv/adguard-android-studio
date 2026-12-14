package J;

/** Comparisons.kt */
public final class p$c$a implements java.util.Comparator {
    public p$c$a() {}

    public final int compare(Object object, Object object2) {
        J.a item = (J.a) object;
        int value = ((Enum) item).ordinal();
        Integer integer = Integer.valueOf(value);
        J.a item2 = (J.a) object2;
        int value2 = ((Enum) item2).ordinal();
        Integer integer2 = Integer.valueOf(value2);
        return q6.a.d((Comparable) integer, (Comparable) integer2);
    }
}
