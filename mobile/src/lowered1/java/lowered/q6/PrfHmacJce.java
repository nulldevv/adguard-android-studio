package lowered.q6;

/** PrfHmacJce.java (q6.r) */
public final class PrfHmacJce {
    /** Lg6/b$b; */
    public static Object e;
    /** Ljava/lang/ThreadLocal; */
    public Object a;
    public String b;
    /** Ljava/security/Key; */
    public Object c;
    public int d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g6.TinkFipsUtil$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        api.q6.PrfHmacJce.e = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/security/Key;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.q6.PrfHmacJce$a.$allocate();
                    ((api.q6.PrfHmacJce$a) o0).$init(self);
                    ((api.q6.PrfHmacJce) self).a = o0;
                    o1 = api.q6.PrfHmacJce.e;
                    i1 = ((api.g6.TinkFipsUtil$b) o1).isCompatible();
                    if (i1 == 0) { block = 28; continue; }
                case 1:
                    ((api.q6.PrfHmacJce) self).b = arg1;
                    ((api.q6.PrfHmacJce) self).c = arg2;
                    arg2 = ((api.java.security.Key) arg2).getEncoded();
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 16;
                    if (iA2 < i1) { block = 27; continue; }
                case 2:
                    ((api.java.lang.String) arg1).$hashCode();
                    iA2 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (iA2) {
                        case -1823053428: block = 16; continue;
                        case 392315023: block = 13; continue;
                        case 392315118: block = 10; continue;
                        case 392316170: block = 7; continue;
                        case 392317873: block = 4; continue;
                    }
                case 3:
                    block = 19; continue;
                case 4:
                    arg2 = "HMACSHA512";
                    iA2 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (iA2 != 0) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    i1 = 4;
                    block = 19; continue;
                case 7:
                    arg2 = "HMACSHA384";
                    iA2 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    block = 19; continue;
                case 9:
                    i1 = 3;
                    block = 19; continue;
                case 10:
                    arg2 = "HMACSHA256";
                    iA2 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i1 = 2;
                    block = 19; continue;
                case 13:
                    arg2 = "HMACSHA224";
                    iA2 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (iA2 != 0) { block = 15; continue; }
                case 14:
                    block = 19; continue;
                case 15:
                    i1 = 1;
                    block = 19; continue;
                case 16:
                    arg2 = "HMACSHA1";
                    iA2 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (iA2 != 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i1 = 0;
                    o1 = null;
                case 19:
                    switch (i1) {
                        case 0: block = 25; continue;
                        case 1: block = 24; continue;
                        case 2: block = 23; continue;
                        case 3: block = 22; continue;
                        case 4: block = 21; continue;
                    }
                case 20:
                    arg2 = api.java.security.NoSuchAlgorithmException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "unknown Hmac algorithm: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.security.NoSuchAlgorithmException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 21:
                    iA1 = 64;
                    ((api.q6.PrfHmacJce) self).d = iA1;
                    block = 26; continue;
                case 22:
                    iA1 = 48;
                    ((api.q6.PrfHmacJce) self).d = iA1;
                    block = 26; continue;
                case 23:
                    iA1 = 32;
                    ((api.q6.PrfHmacJce) self).d = iA1;
                    block = 26; continue;
                case 24:
                    iA1 = 28;
                    ((api.q6.PrfHmacJce) self).d = iA1;
                    block = 26; continue;
                case 25:
                    iA1 = 20;
                    ((api.q6.PrfHmacJce) self).d = iA1;
                case 26:
                    ((api.java.lang.ThreadLocal) o0).get();
                    return;
                case 27:
                    arg1 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    arg2 = "key size too small, need at least 16 bytes";
                    ((api.java.security.InvalidAlgorithmParameterException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 28:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lq6/r;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.q6.PrfHmacJce) arg1).b;
        return arg1;
    }

    /** c(Lq6/r;)Ljava/security/Key; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.q6.PrfHmacJce) arg1).c;
        return arg1;
    }

    /** a([BI)[B */
    public static Object a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q6.PrfHmacJce) self).d;
                    if (arg2 > i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.q6.PrfHmacJce) self).a;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.javax.crypto.Mac.class);
                    ((api.javax.crypto.Mac) o0).update(arg1);
                    arg1 = ((api.q6.PrfHmacJce) self).a;
                    arg1 = ((api.java.lang.ThreadLocal) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.javax.crypto.Mac.class);
                    arg1 = ((api.javax.crypto.Mac) arg1).doFinal();
                    arg1 = api.java.util.Arrays.copyOf$4(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    oA2 = "tag size too big";
                    ((api.java.security.InvalidAlgorithmParameterException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }
}
