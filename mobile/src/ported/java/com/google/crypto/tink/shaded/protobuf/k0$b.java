package com.google.crypto.tink.shaded.protobuf;

/** SmallSortedMap.java */
public class k0$b implements java.util.Iterator {
    public int e;
    public java.util.Iterator i;
    public final com.google.crypto.tink.shaded.protobuf.k0 j;

    public k0$b(com.google.crypto.tink.shaded.protobuf.k0 item) {
        this.j = item;
        java.util.List list = com.google.crypto.tink.shaded.protobuf.k0.b(item);
        int value = list.size();
        this.e = value;
    }

    public k0$b(com.google.crypto.tink.shaded.protobuf.k0 item, com.google.crypto.tink.shaded.protobuf.k0$a item2) {
        this(item);
    }

    public final java.util.Iterator a() {
        java.util.Iterator iterator = this.i;
        if (iterator != null) {
            return this.i;
        }
        com.google.crypto.tink.shaded.protobuf.k0 item = this.j;
        java.util.Map map = com.google.crypto.tink.shaded.protobuf.k0.e(item);
        java.util.Set set = map.entrySet();
        java.util.Iterator iterator2 = set.iterator();
        this.i = iterator2;
        return this.i;
    }

    public java.util.Map.Entry b() {
        java.util.Iterator iterator = this.a();
        boolean flag = iterator.hasNext();
        if (!flag) {
            com.google.crypto.tink.shaded.protobuf.k0 item = this.j;
            java.util.List list = com.google.crypto.tink.shaded.protobuf.k0.b(item);
            int value = this.e;
            int value2 = (value + -1);
            this.e = value2;
            Object object = list.get(value2);
            return (java.util.Map.Entry) object;
        }
        java.util.Iterator iterator2 = this.a();
        Object object2 = iterator2.next();
        return (java.util.Map.Entry) object2;
    }

    public boolean hasNext() {
        int value = this.e;
        if (value <= 0) {
            java.util.Iterator iterator = this.a();
            boolean flag = iterator.hasNext();
            if (!flag) {
                return false;
            }
            return true;
        }
        com.google.crypto.tink.shaded.protobuf.k0 item = this.j;
        java.util.List list = com.google.crypto.tink.shaded.protobuf.k0.b(item);
        int value2 = list.size();
        if (value <= value2) {
            return true;
        }
        java.util.Iterator iterator2 = this.a();
        boolean flag2 = iterator2.hasNext();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public Object next() {
        java.util.Map.Entry entry = this.b();
        return entry;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }
}
