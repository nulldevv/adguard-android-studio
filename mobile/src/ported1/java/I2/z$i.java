package I2;

/** Comparisons.kt */
public final class z$i implements java.util.Comparator {
    public final java.util.List e;

    public z$i(java.util.List list) {
        this.e = list;
    }

    public final int compare(Object object, Object object2) {
        p1.d item = (p1.d) object;
        java.util.List list = this.e;
        p1.a item2 = item.a();
        int value = item2.e();
        Integer integer = Integer.valueOf(value);
        int value2 = list.indexOf((Object) integer);
        Integer integer2 = Integer.valueOf(value2);
        p1.d item3 = (p1.d) object2;
        java.util.List list2 = this.e;
        p1.a item4 = item3.a();
        int value3 = item4.e();
        Integer integer3 = Integer.valueOf(value3);
        int value4 = list2.indexOf((Object) integer3);
        Integer integer4 = Integer.valueOf(value4);
        return i7.a.d((Comparable) integer2, (Comparable) integer4);
    }
}
