package m5;

/** Comparisons.kt */
public final class h$c implements java.util.Comparator {
    public h$c() {}

    public final int compare(Object object, Object object2) {
        m5.e item = (m5.e) object;
        Number number = ((m5.a) item).a();
        Float item2 = (Float) number;
        m5.e item3 = (m5.e) object2;
        Number number2 = ((m5.a) item3).a();
        Float item4 = (Float) number2;
        return i7.a.d((Comparable) item2, (Comparable) item4);
    }
}
