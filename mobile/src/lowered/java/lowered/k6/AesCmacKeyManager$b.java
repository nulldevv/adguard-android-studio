package lowered.k6;

/** AesCmacKeyManager.java (k6.c$b) */
public final class AesCmacKeyManager$b {
    /** Lk6/c; */
    public Object b;

    /** <init>(Lk6/c;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.k6.AesCmacKeyManager$b) self).b = arg1;
        ((api.j6.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCmacKeyFormat.class);
        arg1 = ((api.k6.AesCmacKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i5 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.j6.KeyTypeManager$a$a.$allocate();
        o2 = api.o6.AesCmacKeyFormat.a0();
        i3 = 32;
        o2 = ((api.o6.AesCmacKeyFormat$b) o2).y(i3);
        o4 = api.o6.AesCmacParams.Z();
        i5 = 16;
        o4 = ((api.o6.AesCmacParams$b) o4).y(i5);
        o4 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o4).n();
        o4 = bridge.Runtime.cast(o4, api.o6.AesCmacParams.class);
        o2 = ((api.o6.AesCmacKeyFormat$b) o2).z(o4);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.o6.AesCmacKeyFormat.class);
        o4 = api.b6.KeyTemplate$b.TINK;
        ((api.j6.KeyTypeManager$a$a) o1).$init(o2, o4);
        o2 = "AES_CMAC";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j6.KeyTypeManager$a$a.$allocate();
        o2 = api.o6.AesCmacKeyFormat.a0();
        o2 = ((api.o6.AesCmacKeyFormat$b) o2).y(i3);
        o6 = api.o6.AesCmacParams.Z();
        o6 = ((api.o6.AesCmacParams$b) o6).y(i5);
        o6 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o6).n();
        o6 = bridge.Runtime.cast(o6, api.o6.AesCmacParams.class);
        o2 = ((api.o6.AesCmacKeyFormat$b) o2).z(o6);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.o6.AesCmacKeyFormat.class);
        ((api.j6.KeyTypeManager$a$a) o1).$init(o2, o4);
        o2 = "AES256_CMAC";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j6.KeyTypeManager$a$a.$allocate();
        o2 = api.o6.AesCmacKeyFormat.a0();
        o2 = ((api.o6.AesCmacKeyFormat$b) o2).y(i3);
        o3 = api.o6.AesCmacParams.Z();
        o3 = ((api.o6.AesCmacParams$b) o3).y(i5);
        o3 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o3).n();
        o3 = bridge.Runtime.cast(o3, api.o6.AesCmacParams.class);
        o2 = ((api.o6.AesCmacKeyFormat$b) o2).z(o3);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.o6.AesCmacKeyFormat.class);
        o3 = api.b6.KeyTemplate$b.RAW;
        ((api.j6.KeyTypeManager$a$a) o1).$init(o2, o3);
        o2 = "AES256_CMAC_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.k6.AesCmacKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCmacKeyFormat.class);
        ((api.k6.AesCmacKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lo6/b;)Lo6/a; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o6.AesCmacKey.c0();
        i1 = 0;
        o1 = null;
        o0 = ((api.o6.AesCmacKey$b) o0).A(i1);
        i1 = ((api.o6.AesCmacKeyFormat) arg1).Y();
        o1 = api.q6.Random.c(i1);
        o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(o1);
        o0 = ((api.o6.AesCmacKey$b) o0).y(o1);
        arg1 = ((api.o6.AesCmacKeyFormat) arg1).Z();
        arg1 = ((api.o6.AesCmacKey$b) o0).z(arg1);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCmacKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/b; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesCmacKeyFormat.b0(arg1, o0);
        return arg1;
    }

    /** h(Lo6/b;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.o6.AesCmacKeyFormat) arg1).Z();
        api.k6.AesCmacKeyManager.k(o0);
        iA1 = ((api.o6.AesCmacKeyFormat) arg1).Y();
        api.k6.AesCmacKeyManager.l(iA1);
        return;
    }
}
