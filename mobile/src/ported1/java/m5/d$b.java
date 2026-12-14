package m5;

/** Comparisons.kt */
public final class d$b implements java.util.Comparator {
    public d$b() {}

    public final int compare(Object object, Object object2) {
        m5.a item = (m5.a) object;
        Number number = item.a();
        double value = number.doubleValue();
        Double item2 = Double.valueOf(value);
        m5.a item3 = (m5.a) object2;
        Number number2 = item3.a();
        double value2 = number2.doubleValue();
        Double item4 = Double.valueOf(value2);
        return i7.a.d((Comparable) item2, (Comparable) item4);
    }
}
