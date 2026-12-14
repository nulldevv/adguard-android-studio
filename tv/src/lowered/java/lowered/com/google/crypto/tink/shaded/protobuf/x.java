package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.x */
public final class x {
    /** Lcom/google/crypto/tink/shaded/protobuf/x; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.x.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.x) o0).$init();
        api.com.google.crypto.tink.shaded.protobuf.x.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** c()Lcom/google/crypto/tink/shaded/protobuf/x; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.x.a;
        return o0;
    }

    /** a(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/P; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.y.class;
                    i1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.java.lang.Class) arg1).asSubclass(o0);
                        o0 = api.com.google.crypto.tink.shaded.protobuf.y.y(o0);
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.y) o0).n();
                        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.P.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Unable to get message info for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unsupported message type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/lang/Class;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.y.class;
        iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
        return iA1;
    }
}
