package com.google.crypto.tink.shaded.protobuf;

/** LazyField.java */
public class D$c implements java.util.Iterator {
    public java.util.Iterator e;

    public D$c(java.util.Iterator iterator) {
        this.e = iterator;
    }

    public java.util.Map.Entry a() {
        java.util.Iterator iterator = this.e;
        Object object = iterator.next();
        java.util.Map.Entry entry = (java.util.Map.Entry) object;
        Object object2 = entry.getValue();
        boolean flag = object2 instanceof com.google.crypto.tink.shaded.protobuf.D;
        if (!flag) {
            return entry;
        }
        com.google.crypto.tink.shaded.protobuf.D$b item = new com.google.crypto.tink.shaded.protobuf.D$b(entry, (com.google.crypto.tink.shaded.protobuf.D$a) null);
        return item;
    }

    public boolean hasNext() {
        java.util.Iterator iterator = this.e;
        return iterator.hasNext();
    }

    public Object next() {
        java.util.Map.Entry entry = this.a();
        return entry;
    }

    public void remove() {
        java.util.Iterator iterator = this.e;
        iterator.remove();
    }
}
