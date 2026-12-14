package com.google.crypto.tink.shaded.protobuf;

/** UnmodifiableLazyStringList.java */
public class r0 extends java.util.AbstractList implements com.google.crypto.tink.shaded.protobuf.G, java.util.RandomAccess {
    public final com.google.crypto.tink.shaded.protobuf.G e;

    public r0(com.google.crypto.tink.shaded.protobuf.G item) {
        super();
        this.e = item;
    }

    public static com.google.crypto.tink.shaded.protobuf.G a(com.google.crypto.tink.shaded.protobuf.r0 item) {
        return item.e;
    }

    public Object I0(int value) {
        com.google.crypto.tink.shaded.protobuf.G item = this.e;
        return item.I0(value);
    }

    public String b(int value) {
        com.google.crypto.tink.shaded.protobuf.G item = this.e;
        Object object = ((java.util.List) item).get(value);
        return (String) object;
    }

    public Object get(int value) {
        String text = this.b(value);
        return text;
    }

    public java.util.List i() {
        com.google.crypto.tink.shaded.protobuf.G item = this.e;
        return item.i();
    }

    public java.util.Iterator iterator() {
        com.google.crypto.tink.shaded.protobuf.r0$b item = new com.google.crypto.tink.shaded.protobuf.r0$b(this);
        return item;
    }

    public java.util.ListIterator listIterator(int value) {
        com.google.crypto.tink.shaded.protobuf.r0$a item = new com.google.crypto.tink.shaded.protobuf.r0$a(this, value);
        return item;
    }

    public com.google.crypto.tink.shaded.protobuf.G n() {
        return this;
    }

    public int size() {
        com.google.crypto.tink.shaded.protobuf.G item = this.e;
        return ((java.util.List) item).size();
    }

    public void x0(com.google.crypto.tink.shaded.protobuf.h item) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }
}
