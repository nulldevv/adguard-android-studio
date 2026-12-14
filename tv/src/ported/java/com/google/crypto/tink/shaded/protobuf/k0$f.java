package com.google.crypto.tink.shaded.protobuf;

/** SmallSortedMap.java */
public class k0$f implements java.util.Iterator {
    public int e;
    public boolean i;
    public java.util.Iterator j;
    public final com.google.crypto.tink.shaded.protobuf.k0 k;

    public k0$f(com.google.crypto.tink.shaded.protobuf.k0 item) {
        this.k = item;
        this.e = -1;
    }

    public k0$f(com.google.crypto.tink.shaded.protobuf.k0 item, com.google.crypto.tink.shaded.protobuf.k0$a item2) {
        this(item);
    }

    public final java.util.Iterator a() {
        java.util.Iterator iterator = this.j;
        if (iterator != null) {
            return this.j;
        }
        com.google.crypto.tink.shaded.protobuf.k0 item = this.k;
        java.util.Map map = com.google.crypto.tink.shaded.protobuf.k0.c(item);
        java.util.Set set = map.entrySet();
        java.util.Iterator iterator2 = set.iterator();
        this.j = iterator2;
        return this.j;
    }

    public java.util.Map.Entry b() {
        this.i = true;
        int value = this.e;
        int value2 = (value + 1);
        this.e = value2;
        com.google.crypto.tink.shaded.protobuf.k0 item = this.k;
        java.util.List list = com.google.crypto.tink.shaded.protobuf.k0.b(item);
        int value3 = list.size();
        if (value2 >= value3) {
            java.util.Iterator iterator = this.a();
            Object object = iterator.next();
            return (java.util.Map.Entry) object;
        }
        com.google.crypto.tink.shaded.protobuf.k0 item2 = this.k;
        java.util.List list2 = com.google.crypto.tink.shaded.protobuf.k0.b(item2);
        int value4 = this.e;
        Object object2 = list2.get(value4);
        return (java.util.Map.Entry) object2;
    }

    public boolean hasNext() {
        int value = this.e;
        int value2 = (value + 1);
        com.google.crypto.tink.shaded.protobuf.k0 item = this.k;
        java.util.List list = com.google.crypto.tink.shaded.protobuf.k0.b(item);
        int value3 = list.size();
        if (value2 < value3) {
            return true;
        }
        com.google.crypto.tink.shaded.protobuf.k0 item2 = this.k;
        java.util.Map map = com.google.crypto.tink.shaded.protobuf.k0.c(item2);
        boolean flag = map.isEmpty();
        if (flag) {
            return false;
        }
        java.util.Iterator iterator = this.a();
        boolean flag2 = iterator.hasNext();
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
        boolean flag = this.i;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("remove() was called before next()");
            throw illegalStateException;
        }
        this.i = false;
        com.google.crypto.tink.shaded.protobuf.k0 item = this.k;
        com.google.crypto.tink.shaded.protobuf.k0.a(item);
        int value = this.e;
        com.google.crypto.tink.shaded.protobuf.k0 item2 = this.k;
        java.util.List list = com.google.crypto.tink.shaded.protobuf.k0.b(item2);
        int value2 = list.size();
        if (value >= value2) {
            java.util.Iterator iterator = this.a();
            iterator.remove();
            return;
        }
        com.google.crypto.tink.shaded.protobuf.k0 item3 = this.k;
        int value3 = this.e;
        int value4 = (value3 + -1);
        this.e = value4;
        com.google.crypto.tink.shaded.protobuf.k0.d(item3, value3);
    }
}
