package com.google.crypto.tink.shaded.protobuf;

/** ByteString.java */
public final class h$h {
    public final com.google.crypto.tink.shaded.protobuf.k a;
    public final byte[] b;

    public h$h(int value) {
        byte[] array = new byte[value];
        this.b = array;
        com.google.crypto.tink.shaded.protobuf.k item = com.google.crypto.tink.shaded.protobuf.k.c0(array);
        this.a = item;
    }

    public h$h(int value, com.google.crypto.tink.shaded.protobuf.h$a item) {
        this(value);
    }

    public com.google.crypto.tink.shaded.protobuf.h a() {
        com.google.crypto.tink.shaded.protobuf.k item = this.a;
        item.c();
        byte[] array = this.b;
        com.google.crypto.tink.shaded.protobuf.h$j item2 = new com.google.crypto.tink.shaded.protobuf.h$j(array);
        return item2;
    }

    public com.google.crypto.tink.shaded.protobuf.k b() {
        return this.a;
    }
}
