package com.google.crypto.tink.shaded.protobuf;

/** GeneratedMessageInfoFactory.java */
public class x implements Q {
    public static final x a = new x();

    public static x c() {
        return a;
    }

    public P a(Class type) {
        if (y.class.isAssignableFrom(type)) {
            try {
                return (P)y.y(type.asSubclass(y.class)).n();
            } catch (Exception error) {
                StringBuilder builder = new StringBuilder();
                builder.append("Unable to get message info for ");
                builder.append(type.getName());
                throw new RuntimeException(builder.toString(), error);
            }
        } else {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("Unsupported message type: ");
            builder2.append(type.getName());
            throw new IllegalArgumentException(builder2.toString());
        }
    }

    public boolean b(Class type) {
        return y.class.isAssignableFrom(type);
    }
}
