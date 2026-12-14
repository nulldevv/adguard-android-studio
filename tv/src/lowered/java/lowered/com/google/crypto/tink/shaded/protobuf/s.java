package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.s */
public final class s {
    /** Lcom/google/crypto/tink/shaded/protobuf/q; */
    public static Object a;
    /** Lcom/google/crypto/tink/shaded/protobuf/q; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.r.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.r) o0).$init();
        api.com.google.crypto.tink.shaded.protobuf.s.a = o0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.s.c();
        api.com.google.crypto.tink.shaded.protobuf.s.b = o0;
        return;
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/q; */
    public static Object a() throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.s.b;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Protobuf runtime is not correctly loaded.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/q; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.s.a;
        return o0;
    }

    /** c()Lcom/google/crypto/tink/shaded/protobuf/q; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull";
                        o1 = api.java.lang.Class.forName(o1);
                        o1 = ((api.java.lang.Class) o1).getDeclaredConstructor(o0);
                        o1 = ((api.java.lang.reflect.Constructor) o1).newInstance(o0);
                        o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.q.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    return o0;
            }
        }
    }
}
