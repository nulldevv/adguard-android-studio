package lowered.h6;

/** AesSivKeyManager.java (h6.a$b) */
public final class AesSivKeyManager$b {
    /** Lh6/a; */
    public Object b;

    /** <init>(Lh6/a;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.h6.AesSivKeyManager$b) self).b = arg1;
        ((api.j6.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesSivKeyFormat.class);
        arg1 = ((api.h6.AesSivKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.j6.KeyTypeManager$a$a.$allocate();
        o2 = api.o6.AesSivKeyFormat.Y();
        i3 = 64;
        o2 = ((api.o6.AesSivKeyFormat$b) o2).y(i3);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.o6.AesSivKeyFormat.class);
        o4 = api.b6.KeyTemplate$b.TINK;
        ((api.j6.KeyTypeManager$a$a) o1).$init(o2, o4);
        o2 = "AES256_SIV";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j6.KeyTypeManager$a$a.$allocate();
        o2 = api.o6.AesSivKeyFormat.Y();
        o2 = ((api.o6.AesSivKeyFormat$b) o2).y(i3);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.o6.AesSivKeyFormat.class);
        o3 = api.b6.KeyTemplate$b.RAW;
        ((api.j6.KeyTypeManager$a$a) o1).$init(o2, o3);
        o2 = "AES256_SIV_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.h6.AesSivKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesSivKeyFormat.class);
        ((api.h6.AesSivKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lo6/w;)Lo6/v; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = api.o6.AesSivKey.a0();
        iA1 = ((api.o6.AesSivKeyFormat) arg1).X();
        arg1 = api.q6.Random.c(iA1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(arg1);
        arg1 = ((api.o6.AesSivKey$b) o0).y(arg1);
        o0 = ((api.h6.AesSivKeyManager$b) self).b;
        i0 = ((api.h6.AesSivKeyManager) o0).k();
        arg1 = ((api.o6.AesSivKey$b) arg1).z(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesSivKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/w; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesSivKeyFormat.Z(arg1, o0);
        return arg1;
    }

    /** h(Lo6/w;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.AesSivKeyFormat) arg1).X();
                    i1 = 64;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "invalid key size: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    iA1 = ((api.o6.AesSivKeyFormat) arg1).X();
                    ((api.java.lang.StringBuilder) o2).append(iA1);
                    arg1 = ". Valid keys must have ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    arg1 = " bytes.";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.security.InvalidAlgorithmParameterException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
