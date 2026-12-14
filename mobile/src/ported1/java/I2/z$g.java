package I2;

/** Comparisons.kt */
public final class z$g implements java.util.Comparator {
    public z$g() {}

    public final int compare(Object object, Object object2) {
        p1.d item = (p1.d) object;
        p1.b item2 = item.c();
        boolean flag = item2.a();
        boolean flag2 = (flag ^ true);
        Boolean item3 = Boolean.valueOf(flag2);
        p1.d item4 = (p1.d) object2;
        p1.b item5 = item4.c();
        boolean flag3 = item5.a();
        boolean flag4 = (flag3 ^ true);
        Boolean item6 = Boolean.valueOf(flag4);
        return i7.a.d((Comparable) item3, (Comparable) item6);
    }
}
