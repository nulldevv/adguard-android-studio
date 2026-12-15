package com.google.crypto.tink.shaded.protobuf;

/** ExtensionRegistryFactory.java */
public final class o {
    private o() {}

    public static final Class a = c();

    public static p a() {
        p value = b("getEmptyRegistry");
        if (value == null) {
            value = p.d;
        }

        return value;
    }

    public static final p b(String text) {
        Class type = a;
        if (type == null) {
            return null;
        } else {
            try {
                return (p)type.getDeclaredMethod(text, null).invoke(null, null);
            } catch (Exception error) {
                return null;
            }
        }
    }

    public static Class c() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException classNotFoundException) {
            return null;
        }
    }
}
