package A4;

/** Comparisons.kt */
public final class t$e implements java.util.Comparator {
    public t$e() {}

    public final int compare(Object object, Object object2) {
        D4.c item = (D4.c) object;
        int value = item.c();
        Integer integer = Integer.valueOf(value);
        D4.c item2 = (D4.c) object2;
        int value2 = item2.c();
        Integer integer2 = Integer.valueOf(value2);
        return i7.a.d((Comparable) integer, (Comparable) integer2);
    }
}
