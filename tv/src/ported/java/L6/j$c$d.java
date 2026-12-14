package L6;

/** Comparisons.kt */
public final class j$c$d implements java.util.Comparator {
    public j$c$d() {}

    public final int compare(Object object, Object object2) {
        I6.j item = (I6.j) object;
        String text = item.getName();
        I6.j item2 = (I6.j) object2;
        String text2 = item2.getName();
        return q6.a.d((Comparable) text, (Comparable) text2);
    }
}
