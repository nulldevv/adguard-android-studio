package I2;

/** Comparisons.kt */
public final class X$e implements java.util.Comparator {
    public X$e() {}

    public final int compare(Object object, Object object2) {
        I2.X$b item = (I2.X$b) object;
        C5.a item2 = item.a();
        Object object3 = item2.a();
        Boolean item3 = (Boolean) object3;
        boolean flag = item3.booleanValue();
        boolean flag2 = (flag ^ true);
        Boolean item4 = Boolean.valueOf(flag2);
        I2.X$b item5 = (I2.X$b) object2;
        C5.a item6 = item5.a();
        Object object4 = item6.a();
        Boolean item7 = (Boolean) object4;
        boolean flag3 = item7.booleanValue();
        boolean flag4 = (flag3 ^ true);
        Boolean item8 = Boolean.valueOf(flag4);
        return i7.a.d((Comparable) item4, (Comparable) item8);
    }
}
