package B4;

/** Comparisons.kt */
public final class d$d implements java.util.Comparator {
    public d$d() {}

    public final int compare(Object object, Object object2) {
        E4.g item = (E4.g) object;
        int value = item.c();
        Integer integer = Integer.valueOf(value);
        E4.g item2 = (E4.g) object2;
        int value2 = item2.c();
        Integer integer2 = Integer.valueOf(value2);
        return i7.a.d((Comparable) integer, (Comparable) integer2);
    }
}
