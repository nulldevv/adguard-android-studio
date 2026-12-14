package com.google.crypto.tink.shaded.protobuf;

/** ByteString.java */
public final class h$e extends com.google.crypto.tink.shaded.protobuf.h$j {
    public final int m;
    public final int n;

    public h$e(byte[] array, int value, int value2) {
        super(array);
        int value3 = (value + value2);
        int length = array.length;
        com.google.crypto.tink.shaded.protobuf.h.d(value, value3, length);
        this.m = value;
        this.n = value2;
    }

    public int H() {
        return this.m;
    }

    public byte b(int value) {
        int value2 = this.size();
        com.google.crypto.tink.shaded.protobuf.h.c(value, value2);
        byte[] array = this.l;
        int value3 = this.m;
        int value4 = (value3 + value);
        return array[value4];
    }

    public void j(byte[] array, int value, int value2, int value3) {
        byte[] array2 = this.l;
        int value4 = this.H();
        int value5 = (value4 + value);
        System.arraycopy((Object) array2, value5, (Object) array, value2, value3);
    }

    public byte k(int value) {
        byte[] array = this.l;
        int value2 = this.m;
        int value3 = (value2 + value);
        return array[value3];
    }

    public int size() {
        return this.n;
    }
}
