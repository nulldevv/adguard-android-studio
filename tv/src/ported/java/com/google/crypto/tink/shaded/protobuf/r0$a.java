package com.google.crypto.tink.shaded.protobuf;

/** UnmodifiableLazyStringList.java */
public class r0$a implements java.util.ListIterator {
    public java.util.ListIterator e;
    public final int i;
    public final com.google.crypto.tink.shaded.protobuf.r0 j;

    public r0$a(com.google.crypto.tink.shaded.protobuf.r0 item, int value) {
        this.j = item;
        this.i = value;
        com.google.crypto.tink.shaded.protobuf.G item2 = com.google.crypto.tink.shaded.protobuf.r0.a(item);
        java.util.ListIterator listIterator = ((java.util.List) item2).listIterator(value);
        this.e = listIterator;
    }

    public void a(String text) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void add(Object object) {
        String text = (String) object;
        this.a(text);
    }

    public String b() {
        java.util.ListIterator listIterator = this.e;
        Object object = listIterator.next();
        return (String) object;
    }

    public String c() {
        java.util.ListIterator listIterator = this.e;
        Object object = listIterator.previous();
        return (String) object;
    }

    public void d(String text) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public boolean hasNext() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.hasNext();
    }

    public boolean hasPrevious() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.hasPrevious();
    }

    public Object next() {
        String text = this.b();
        return text;
    }

    public int nextIndex() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.nextIndex();
    }

    public Object previous() {
        String text = this.c();
        return text;
    }

    public int previousIndex() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.previousIndex();
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void set(Object object) {
        String text = (String) object;
        this.d(text);
    }
}
