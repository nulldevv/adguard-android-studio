package h;
import i7.a;
import h.d$d;

/** Comparisons.kt */
public final class d$i implements java.util.Comparator {
    public d$i() {}

    public final int compare(Object object, Object object2) {
        d$d item = (d$d) object;
        String text = item.a();
        d$d item2 = (d$d) object2;
        String text2 = item2.a();
        return a.d((Comparable) text, (Comparable) text2);
    }
}
