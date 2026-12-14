package W2;

/** ChartPoints.kt */
public final class d {
    private d() {}

    public static final m5.k a(java.util.HashMap hashMap, long value, long value2) {
        kotlin.jvm.internal.p.g((Object) hashMap, "<this>");
        Long item = Long.valueOf(value);
        Object object = ((java.util.Map) hashMap).get((Object) item);
        if (object != null) {
            m5.k item2 = (m5.k) object;
            Number number = ((m5.a) item2).b();
            long value3 = number.longValue();
            long value4 = (value3 + value2);
            Long item3 = Long.valueOf(value4);
            ((m5.a) item2).d((Number) item3);
            return item2;
        }
        m5.k item4 = new m5.k(value, 0L);
        ((java.util.Map) hashMap).put((Object) item, (Object) item4);
        Number number2 = ((m5.a) item4).b();
        long value5 = number2.longValue();
        long value6 = (value5 + value2);
        Long item5 = Long.valueOf(value6);
        ((m5.a) item4).d((Number) item5);
        return item4;
    }
}
