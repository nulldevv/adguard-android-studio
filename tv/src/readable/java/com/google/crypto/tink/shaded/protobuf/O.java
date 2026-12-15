package com.google.crypto.tink.shaded.protobuf;

/** MapFieldSchemas.java */
public final class O {
    private O() {}

    public static final M a = c();
    public static final M b = new N();

    public static M a() {
        return a;
    }

    public static M b() {
        return b;
    }

    public static M c() {
        try {
            return (M)Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception error) {
            return null;
        }
    }
}
