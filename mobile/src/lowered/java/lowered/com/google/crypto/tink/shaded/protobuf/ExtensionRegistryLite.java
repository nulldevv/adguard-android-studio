package lowered.com.google.crypto.tink.shaded.protobuf;

/** ExtensionRegistryLite.java (com.google.crypto.tink.shaded.protobuf.p) */
public final class ExtensionRegistryLite {
    public static boolean b;
    /** Lcom/google/crypto/tink/shaded/protobuf/p; */
    public static volatile Object c;
    /** Lcom/google/crypto/tink/shaded/protobuf/p; */
    public static Object d;
    /** Ljava/util/Map; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.$allocate();
        i1 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) o0).$init(i1);
        api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) self).a = o0;
        return;
    }

    /** <init>(Z)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        oA1 = api.java.util.Collections.emptyMap();
        ((api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) self).a = oA1;
        return;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/p; */
    public static Object b() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.c;
                    if (o0 != null) { block = 11; continue; }
                case 1:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.class;
                    bridge.Runtime.lock(o1);
                case 2:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.c;
                        if (o0 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryFactory.a();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.d;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.c = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o1);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    throw (Throwable) o0;
                case 11:
                    return o0;
            }
        }
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;I)Lcom/google/crypto/tink/shaded/protobuf/y$e; */
    public static Object a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) self).a;
        o1 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite$a.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite$a) o1).$init(arg1, arg2);
        arg1 = ((api.java.util.Map) o0).get(o1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e.class);
        return arg1;
    }
}
