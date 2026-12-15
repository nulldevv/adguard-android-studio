package lowered.q6;

/** PrfAesCmac.java (q6.q) */
public final class PrfAesCmac {
    /** Lg6/b$b; */
    public static Object d;
    /** Ljavax/crypto/SecretKey; */
    public Object a;
    /** [B */
    public byte[] b;
    /** [B */
    public byte[] c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g6.TinkFipsUtil$b.ALGORITHM_NOT_FIPS;
        api.q6.PrfAesCmac.d = o0;
        return;
    }

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = java.lang.reflect.Array.getLength(arg1);
        api.q6.Validators.a(i0);
        o0 = api.javax.crypto.spec.SecretKeySpec.$allocate();
        o1 = "AES";
        ((api.javax.crypto.spec.SecretKeySpec) o0).$init(arg1, o1);
        ((api.q6.PrfAesCmac) self).a = o0;
        ((api.q6.PrfAesCmac) self).b();
        return;
    }

    /** c()Ljavax/crypto/Cipher; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q6.PrfAesCmac.d;
                    i0 = ((api.g6.TinkFipsUtil$b) o0).isCompatible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.q6.EngineFactory.b;
                    o1 = "AES/ECB/NoPadding";
                    o0 = ((api.q6.EngineFactory) o0).a(o1);
                    o0 = bridge.Runtime.cast(o0, api.javax.crypto.Cipher.class);
                    return o0;
                case 2:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Can not use AES-CMAC in FIPS-mode.";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** a([BI)[B */
    public static Object a(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg2 > i0) { block = 8; continue; }
                case 1:
                    o1 = api.q6.PrfAesCmac.c();
                    o2 = ((api.q6.PrfAesCmac) self).a;
                    i3 = 1;
                    ((api.javax.crypto.Cipher) o1).init(i3, o2);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    l4 = Double.doubleToRawLongBits((double) i2);
                    l6 = 4625196817309499392L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l4)));
                    i2 = (int) Double.longBitsToDouble(l4);
                    i2 = api.java.lang.Math.max(i3, i2);
                    i4 = i2 * 16;
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    i6 = 0;
                    o6 = null;
                    if (i4 != i5) { block = 3; continue; }
                case 2:
                    i4 = i2 + -1;
                    i4 = i4 * i0;
                    o5 = ((api.q6.PrfAesCmac) self).b;
                    o4 = api.q6.Bytes.d(arg1, i4, o5, i6, i0);
                    block = 4; continue;
                case 3:
                    i4 = i2 + -1;
                    i4 = i4 * i0;
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    o4 = api.java.util.Arrays.copyOfRange(arg1, i4, i5);
                    o4 = api.l6.AesUtil.a(o4);
                    o5 = ((api.q6.PrfAesCmac) self).c;
                    o4 = api.q6.Bytes.e(o4, o5);
                case 4:
                    o5 = new byte[i0];
                    i7 = i6;
                case 5:
                    i8 = i2 + -1;
                    if (i7 >= i8) { block = 7; continue; }
                case 6:
                    i8 = i7 * 16;
                    o5 = api.q6.Bytes.d(o5, i6, arg1, i8, i0);
                    o5 = ((api.javax.crypto.Cipher) o1).doFinal(o5);
                    i7 = i7 + 1;
                    block = 5; continue;
                case 7:
                    arg1 = api.q6.Bytes.e(o4, o5);
                    arg1 = ((api.javax.crypto.Cipher) o1).doFinal(arg1);
                    arg1 = api.java.util.Arrays.copyOf$4(arg1, arg2);
                    return arg1;
                case 8:
                    arg1 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    oA2 = "outputLength too large, max is 16 bytes";
                    ((api.java.security.InvalidAlgorithmParameterException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.q6.PrfAesCmac.c();
        i1 = 1;
        o2 = ((api.q6.PrfAesCmac) self).a;
        ((api.javax.crypto.Cipher) o0).init(i1, o2);
        i1 = 16;
        o1 = new byte[i1];
        o0 = ((api.javax.crypto.Cipher) o0).doFinal(o1);
        o0 = api.l6.AesUtil.b(o0);
        ((api.q6.PrfAesCmac) self).b = o0;
        o0 = api.l6.AesUtil.b(o0);
        ((api.q6.PrfAesCmac) self).c = o0;
        return;
    }
}
