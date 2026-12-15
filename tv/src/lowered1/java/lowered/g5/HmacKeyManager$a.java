package lowered.g5;

/** HmacKeyManager.java (g5.k$a) */
public final class HmacKeyManager$a {

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.f5.PrimitiveFactory) self).$init(arg1);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.HmacKey.class);
        arg1 = ((api.g5.HmacKeyManager$a) self).c(arg1);
        return arg1;
    }

    /** c(Lk5/B;)LX4/t; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k5.HmacKey) arg1).b0();
                    o0 = ((api.k5.HmacParams) o0).Z();
                    o1 = ((api.k5.HmacKey) arg1).a0();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o1).w();
                    o2 = api.javax.crypto.spec.SecretKeySpec.$allocate();
                    o3 = "HMAC";
                    ((api.javax.crypto.spec.SecretKeySpec) o2).$init(o1, o3);
                    arg1 = ((api.k5.HmacKey) arg1).b0();
                    iA1 = ((api.k5.HmacParams) arg1).a0();
                    o1 = api.g5.HmacKeyManager$c.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 9; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 8; continue; }
                case 3:
                    i1 = 4;
                    if (i0 == i1) { block = 7; continue; }
                case 4:
                    i1 = 5;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = api.m5.PrfMac.$allocate();
                    o1 = api.m5.PrfHmacJce.$allocate();
                    o3 = "HMACSHA512";
                    ((api.m5.PrfHmacJce) o1).$init(o3, o2);
                    ((api.m5.PrfMac) o0).$init(o1, iA1);
                    return o0;
                case 6:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "unknown hash";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.m5.PrfMac.$allocate();
                    o1 = api.m5.PrfHmacJce.$allocate();
                    o3 = "HMACSHA384";
                    ((api.m5.PrfHmacJce) o1).$init(o3, o2);
                    ((api.m5.PrfMac) o0).$init(o1, iA1);
                    return o0;
                case 8:
                    o0 = api.m5.PrfMac.$allocate();
                    o1 = api.m5.PrfHmacJce.$allocate();
                    o3 = "HMACSHA256";
                    ((api.m5.PrfHmacJce) o1).$init(o3, o2);
                    ((api.m5.PrfMac) o0).$init(o1, iA1);
                    return o0;
                case 9:
                    o0 = api.m5.PrfMac.$allocate();
                    o1 = api.m5.PrfHmacJce.$allocate();
                    o3 = "HMACSHA224";
                    ((api.m5.PrfHmacJce) o1).$init(o3, o2);
                    ((api.m5.PrfMac) o0).$init(o1, iA1);
                    return o0;
                case 10:
                    o0 = api.m5.PrfMac.$allocate();
                    o1 = api.m5.PrfHmacJce.$allocate();
                    o3 = "HMACSHA1";
                    ((api.m5.PrfHmacJce) o1).$init(o3, o2);
                    ((api.m5.PrfMac) o0).$init(o1, iA1);
                    return o0;
            }
        }
    }
}
