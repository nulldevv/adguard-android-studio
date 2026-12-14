package W2;

/** Comparisons.kt */
public final class c$e implements java.util.Comparator {
    public final java.util.Comparator e;

    public c$e(java.util.Comparator comparator) {
        this.e = comparator;
    }

    public final int compare(Object object, Object object2) {
        java.util.Comparator comparator = this.e;
        int value = comparator.compare(object, object2);
        if (value == 0) {
            W2.g item = (W2.g) object;
            String text = item.e();
            W2.g item2 = (W2.g) object2;
            String text2 = item2.e();
            return i7.a.d((Comparable) text, (Comparable) text2);
        }
        return value;
    }
}
