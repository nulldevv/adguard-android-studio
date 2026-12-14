package com.squareup.wire;

/** Comparisons.kt */
public final class h$b implements java.util.Comparator {
    public h$b() {}

    public final int compare(Object object, Object object2) {
        com.squareup.wire.h$a item = (com.squareup.wire.h$a) object;
        com.squareup.wire.A item2 = item.b();
        int value = item2.schemaIndex();
        Integer integer = Integer.valueOf(value);
        com.squareup.wire.h$a item3 = (com.squareup.wire.h$a) object2;
        com.squareup.wire.A item4 = item3.b();
        int value2 = item4.schemaIndex();
        Integer integer2 = Integer.valueOf(value2);
        return i7.a.d((Comparable) integer, (Comparable) integer2);
    }
}
