package com.google.crypto.tink.shaded.protobuf;

/** ExtensionSchemas.java */
public final class s {
    private s() {}

    public static final q a = new r();
    public static final q b = c();

    public static q a() {
        q value = b;
        if (value != null) {
            return value;
        } else {
            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
        }
    }

    public static q b() {
        return a;
    }

    public static q c() {
        try {
            return (q)Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception error) {
            return null;
        }
    }
}
