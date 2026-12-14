package com.google.crypto.tink.shaded.protobuf;

/** ByteString.java */
public final class h$d implements com.google.crypto.tink.shaded.protobuf.h$f {
    public h$d() {}

    public h$d(com.google.crypto.tink.shaded.protobuf.h$a item) {
        this();
    }

    public byte[] a(byte[] array, int value, int value2) {
        int value3 = (value2 + value);
        return java.util.Arrays.copyOfRange(array, value, value3);
    }
}
