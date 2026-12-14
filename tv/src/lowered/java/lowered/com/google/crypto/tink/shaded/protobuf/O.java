package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.O */
public final class O {
    /** Lcom/google/crypto/tink/shaded/protobuf/M; */
    public static Object a;
    /** Lcom/google/crypto/tink/shaded/protobuf/M; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.O.c();
        api.com.google.crypto.tink.shaded.protobuf.O.a = o0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.N.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.N) o0).$init();
        api.com.google.crypto.tink.shaded.protobuf.O.b = o0;
        return;
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/M; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.O.a;
        return o0;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/M; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.O.b;
        return o0;
    }

    /** c()Lcom/google/crypto/tink/shaded/protobuf/M; */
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
                        o1 = "com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull";
                        o1 = api.java.lang.Class.forName(o1);
                        o1 = ((api.java.lang.Class) o1).getDeclaredConstructor(o0);
                        o1 = ((api.java.lang.reflect.Constructor) o1).newInstance(o0);
                        o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.M.class);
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
