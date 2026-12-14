package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.o */
public final class o {
    /** Ljava/lang/Class; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.o.c();
        api.com.google.crypto.tink.shaded.protobuf.o.a = o0;
        return;
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/p; */
    public static Object a() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "getEmptyRegistry";
                    o0 = api.com.google.crypto.tink.shaded.protobuf.o.b(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.p.d;
                case 3:
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/p; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.o.a;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    try {
                        arg1 = ((api.java.lang.Class) o0).getDeclaredMethod(arg1, o1);
                        arg1 = ((api.java.lang.reflect.Method) arg1).invoke(o1, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.p.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    return o1;
            }
        }
    }

    /** c()Ljava/lang/Class; */
    public static Object c() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "com.google.crypto.tink.shaded.protobuf.ExtensionRegistry";
                        o0 = api.java.lang.Class.forName(o0);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }
}
