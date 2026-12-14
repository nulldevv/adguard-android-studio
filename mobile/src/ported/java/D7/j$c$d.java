package D7;

/** Comparisons.kt */
public final class j$c$d implements java.util.Comparator {
    public j$c$d() {}

    public final int compare(Object object, Object object2) {
        A7.j item = (A7.j) object;
        String text = item.getName();
        A7.j item2 = (A7.j) object2;
        String text2 = item2.getName();
        return i7.a.d((Comparable) text, (Comparable) text2);
    }
}
