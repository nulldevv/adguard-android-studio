package m5;

/** Comparisons.kt */
public final class l$a implements java.util.Comparator {
    public l$a() {}

    public final int compare(Object object, Object object2) {
        Number number = (Number) object;
        float value = number.floatValue();
        Float item = Float.valueOf(value);
        Number number2 = (Number) object2;
        float value2 = number2.floatValue();
        Float item2 = Float.valueOf(value2);
        return i7.a.d((Comparable) item, (Comparable) item2);
    }
}
