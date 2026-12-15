package com.google.crypto.tink.shaded.protobuf;

/** NewInstanceSchemas.java */
public final class Z {
    private Z() {}

    public static final X a = c();
    public static final X b = new Y();

    public static X a() {
        return a;
    }

    public static X b() {
        return b;
    }

    public static X c() {
        try {
            return (X)Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception error) {
            return null;
        }
    }
}
