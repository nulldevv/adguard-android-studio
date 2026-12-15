package lowered.c6;

/** AesEaxKeyManager.java (c6.h$b) */
public final class AesEaxKeyManager$b {
    /** Lc6/h; */
    public Object b;

    /** <init>(Lc6/h;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.c6.AesEaxKeyManager$b) self).b = arg1;
        ((api.j6.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesEaxKeyFormat.class);
        arg1 = ((api.c6.AesEaxKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.b6.KeyTemplate$b.TINK;
        i2 = 16;
        o3 = api.c6.AesEaxKeyManager.k(i2, i2, o1);
        o4 = "AES128_EAX";
        ((api.java.util.Map) o0).put(o4, o3);
        o3 = api.b6.KeyTemplate$b.RAW;
        o4 = api.c6.AesEaxKeyManager.k(i2, i2, o3);
        o5 = "AES128_EAX_RAW";
        ((api.java.util.Map) o0).put(o5, o4);
        i4 = 32;
        o1 = api.c6.AesEaxKeyManager.k(i4, i2, o1);
        o5 = "AES256_EAX";
        ((api.java.util.Map) o0).put(o5, o1);
        o1 = "AES256_EAX_RAW";
        o2 = api.c6.AesEaxKeyManager.k(i4, i2, o3);
        ((api.java.util.Map) o0).put(o1, o2);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.c6.AesEaxKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesEaxKeyFormat.class);
        ((api.c6.AesEaxKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lo6/m;)Lo6/l; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.o6.AesEaxKey.c0();
        i1 = ((api.o6.AesEaxKeyFormat) arg1).Y();
        o1 = api.q6.Random.c(i1);
        o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(o1);
        o0 = ((api.o6.AesEaxKey$b) o0).y(o1);
        arg1 = ((api.o6.AesEaxKeyFormat) arg1).Z();
        arg1 = ((api.o6.AesEaxKey$b) o0).z(arg1);
        o0 = ((api.c6.AesEaxKeyManager$b) self).b;
        i0 = ((api.c6.AesEaxKeyManager) o0).m();
        arg1 = ((api.o6.AesEaxKey$b) arg1).A(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesEaxKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/m; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesEaxKeyFormat.b0(arg1, o0);
        return arg1;
    }

    /** h(Lo6/m;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.AesEaxKeyFormat) arg1).Y();
                    api.q6.Validators.a(i0);
                    o0 = ((api.o6.AesEaxKeyFormat) arg1).Z();
                    i0 = ((api.o6.AesEaxParams) o0).Y();
                    i1 = 12;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    arg1 = ((api.o6.AesEaxKeyFormat) arg1).Z();
                    iA1 = ((api.o6.AesEaxParams) arg1).Y();
                    i0 = 16;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "invalid IV size; acceptable values have 12 or 16 bytes";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    return;
            }
        }
    }
}
