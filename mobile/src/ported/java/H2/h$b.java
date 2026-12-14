package H2;

/** Comparisons.kt */
public final class h$b implements java.util.Comparator {
    public final java.util.List e;
    public final java.util.List i;

    public h$b(java.util.List list, java.util.List list2) {
        this.e = list;
        this.i = list2;
    }

    public final int compare(Object object, Object object2) {
        Number number = (Number) object2;
        int value = number.intValue();
        java.util.List list = this.e;
        Object object3 = list.get(value);
        Number number2 = (Number) object3;
        double value2 = number2.doubleValue();
        java.util.List list2 = this.i;
        Object object4 = list2.get(value);
        Number number3 = (Number) object4;
        double value3 = number3.doubleValue();
        double value4 = (value2 - value3);
        Double item = Double.valueOf(value4);
        Number number4 = (Number) object;
        int value5 = number4.intValue();
        java.util.List list3 = this.e;
        Object object5 = list3.get(value5);
        Number number5 = (Number) object5;
        double value6 = number5.doubleValue();
        java.util.List list4 = this.i;
        Object object6 = list4.get(value5);
        Number number6 = (Number) object6;
        double value7 = number6.doubleValue();
        double value8 = (value6 - value7);
        Double item2 = Double.valueOf(value8);
        return i7.a.d((Comparable) item, (Comparable) item2);
    }
}
