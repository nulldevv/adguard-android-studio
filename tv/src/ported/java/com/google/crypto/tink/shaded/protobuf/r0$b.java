package com.google.crypto.tink.shaded.protobuf;

/** UnmodifiableLazyStringList.java */
public class r0$b implements java.util.Iterator {
    public java.util.Iterator e;
    public final com.google.crypto.tink.shaded.protobuf.r0 i;

    public r0$b(com.google.crypto.tink.shaded.protobuf.r0 item) {
        this.i = item;
        com.google.crypto.tink.shaded.protobuf.G item2 = com.google.crypto.tink.shaded.protobuf.r0.a(item);
        java.util.Iterator iterator = ((java.util.List) item2).iterator();
        this.e = iterator;
    }

    public String a() {
        java.util.Iterator iterator = this.e;
        Object object = iterator.next();
        return (String) object;
    }

    public boolean hasNext() {
        java.util.Iterator iterator = this.e;
        return iterator.hasNext();
    }

    public Object next() {
        String text = this.a();
        return text;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }
}
