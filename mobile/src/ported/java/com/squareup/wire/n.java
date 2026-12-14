package com.squareup.wire;

/** MessageSerializedForm.kt */
public final class n implements java.io.Serializable {
    public static final com.squareup.wire.n$a j;
    public final byte[] e;
    public final Class i;

    static {
        com.squareup.wire.n$a item = new com.squareup.wire.n$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public n(byte[] bytes, Class messageClass) {
        kotlin.jvm.internal.p.g((Object) bytes, "bytes");
        kotlin.jvm.internal.p.g((Object) messageClass, "messageClass");
        this.e = bytes;
        this.i = messageClass;
    }
}
