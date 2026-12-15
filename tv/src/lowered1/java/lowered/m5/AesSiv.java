package lowered.m5;

/** AesSiv.java (m5.f) */
public final class AesSiv {
    /** Lc5/b$b; */
    public static Object c;
    /** Ljava/util/Collection; */
    public static Object d;
    /** [B */
    public static byte[] e;
    /** [B */
    public static byte[] f;
    /** Lm5/q; */
    public Object a;
    /** [B */
    public byte[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.c5.TinkFipsUtil$b.ALGORITHM_NOT_FIPS;
        api.m5.AesSiv.c = o0;
        i0 = 64;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0};
        o0 = api.java.util.Arrays.asList(o0);
        api.m5.AesSiv.d = o0;
        i0 = 16;
        o1 = new byte[i0];
        api.m5.AesSiv.e = o1;
        o0 = new byte[i0];
        ((byte[]) o0)[0] = (byte) 0;
        ((byte[]) o0)[1] = (byte) 0;
        ((byte[]) o0)[2] = (byte) 0;
        ((byte[]) o0)[3] = (byte) 0;
        ((byte[]) o0)[4] = (byte) 0;
        ((byte[]) o0)[5] = (byte) 0;
        ((byte[]) o0)[6] = (byte) 0;
        ((byte[]) o0)[7] = (byte) 0;
        ((byte[]) o0)[8] = (byte) 0;
        ((byte[]) o0)[9] = (byte) 0;
        ((byte[]) o0)[10] = (byte) 0;
        ((byte[]) o0)[11] = (byte) 0;
        ((byte[]) o0)[12] = (byte) 0;
        ((byte[]) o0)[13] = (byte) 0;
        ((byte[]) o0)[14] = (byte) 0;
        ((byte[]) o0)[15] = (byte) 1;
        api.m5.AesSiv.f = o0;
        return;
    }

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.m5.AesSiv.c;
                    i0 = ((api.c5.TinkFipsUtil$b) o0).isCompatible();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.m5.AesSiv.d;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i0 = ((api.java.util.Collection) o0).contains(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 / 2;
                    i1 = 0;
                    o1 = null;
                    o0 = api.java.util.Arrays.copyOfRange(arg1, i1, i0);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 / 2;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOfRange(arg1, i1, i2);
                    ((api.m5.AesSiv) self).b = arg1;
                    arg1 = api.m5.PrfAesCmac.$allocate();
                    ((api.m5.PrfAesCmac) arg1).$init(o0);
                    ((api.m5.AesSiv) self).a = arg1;
                    return;
                case 3:
                    o0 = api.java.security.InvalidKeyException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "invalid key size: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = " bytes; key must have 64 bytes";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.InvalidKeyException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "Can not use AES-SIV in FIPS-mode.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a([B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0x7fffffef;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = api.m5.EngineFactory.b;
                    o1 = "AES/CTR/NoPadding";
                    o0 = ((api.m5.EngineFactory) o0).a(o1);
                    o0 = bridge.Runtime.cast(o0, api.javax.crypto.Cipher.class);
                    arg2 = new byte[][] {(byte[]) arg2, (byte[]) arg1};
                    arg2 = ((api.m5.AesSiv) self).c(arg2);
                    o1 = ((api.arrays.byte$1) arg2).$clone();
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    i2 = 8;
                    i3 = ((byte[]) o1)[i2];
                    i3 = i3 & 127;
                    i3 = (byte) i3;
                    ((byte[]) o1)[i2] = (byte) i3;
                    i2 = 12;
                    i3 = ((byte[]) o1)[i2];
                    i3 = i3 & 127;
                    i3 = (byte) i3;
                    ((byte[]) o1)[i2] = (byte) i3;
                    o2 = api.javax.crypto.spec.SecretKeySpec.$allocate();
                    o3 = ((api.m5.AesSiv) self).b;
                    o4 = "AES";
                    ((api.javax.crypto.spec.SecretKeySpec) o2).$init(o3, o4);
                    o3 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                    ((api.javax.crypto.spec.IvParameterSpec) o3).$init(o1);
                    i1 = 1;
                    ((api.javax.crypto.Cipher) o0).init(i1, o2, o3);
                    arg1 = ((api.javax.crypto.Cipher) o0).doFinal(arg1);
                    arg1 = new byte[][] {(byte[]) arg2, (byte[]) arg1};
                    arg1 = api.m5.Bytes.a(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "plaintext too long";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 16;
                    if (i0 < i1) { block = 8; continue; }
                case 1:
                    o0 = api.m5.EngineFactory.b;
                    o2 = "AES/CTR/NoPadding";
                    o0 = ((api.m5.EngineFactory) o0).a(o2);
                    o0 = bridge.Runtime.cast(o0, api.javax.crypto.Cipher.class);
                    i2 = 0;
                    o2 = null;
                    o3 = api.java.util.Arrays.copyOfRange(arg1, i2, i1);
                    o4 = ((api.arrays.byte$1) o3).$clone();
                    o4 = bridge.Runtime.cast(o4, byte[].class);
                    i5 = 8;
                    i6 = ((byte[]) o4)[i5];
                    i6 = i6 & 127;
                    i6 = (byte) i6;
                    ((byte[]) o4)[i5] = (byte) i6;
                    i5 = 12;
                    i6 = ((byte[]) o4)[i5];
                    i6 = i6 & 127;
                    i6 = (byte) i6;
                    ((byte[]) o4)[i5] = (byte) i6;
                    o5 = api.javax.crypto.spec.SecretKeySpec.$allocate();
                    o6 = ((api.m5.AesSiv) self).b;
                    o7 = "AES";
                    ((api.javax.crypto.spec.SecretKeySpec) o5).$init(o6, o7);
                    o6 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                    ((api.javax.crypto.spec.IvParameterSpec) o6).$init(o4);
                    i4 = 2;
                    ((api.javax.crypto.Cipher) o0).init(i4, o5, o6);
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOfRange(arg1, i1, i4);
                    o0 = ((api.javax.crypto.Cipher) o0).doFinal(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    if (iA1 != 0) { block = 5; continue; }
                case 2:
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    iA1 = api.m5.SubtleUtil.b();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    o0 = new byte[i2];
                case 5:
                    arg1 = new byte[][] {(byte[]) arg2, (byte[]) o0};
                    arg1 = ((api.m5.AesSiv) self).c(arg1);
                    iA1 = api.m5.Bytes.b(o3, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    arg1 = api.javax.crypto.AEADBadTagException.$allocate();
                    arg2 = "Integrity check failed.";
                    ((api.javax.crypto.AEADBadTagException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "Ciphertext too short.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c([[B)[B */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 16;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.m5.AesSiv) self).a;
                    o0 = api.m5.AesSiv.f;
                    arg1 = ((api.m5.PrfAesCmac) arg1).a(o0, i1);
                    return arg1;
                case 2:
                    o0 = ((api.m5.AesSiv) self).a;
                    o2 = api.m5.AesSiv.e;
                    o0 = ((api.m5.PrfAesCmac) o0).a(o2, i1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i4 = i4 + -1;
                    if (i3 >= i4) { block = 7; continue; }
                case 4:
                    o4 = ((Object[]) arg1)[i3];
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    o4 = new byte[i2];
                case 6:
                    o0 = api.h5.AesUtil.b(o0);
                    o5 = ((api.m5.AesSiv) self).a;
                    o4 = ((api.m5.PrfAesCmac) o5).a(o4, i1);
                    o0 = api.m5.Bytes.e(o0, o4);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i2 + -1;
                    arg1 = ((Object[]) arg1)[i2];
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 < i1) { block = 9; continue; }
                case 8:
                    arg1 = api.m5.Bytes.f(arg1, o0);
                    block = 10; continue;
                case 9:
                    arg1 = api.h5.AesUtil.a(arg1);
                    o0 = api.h5.AesUtil.b(o0);
                    arg1 = api.m5.Bytes.e(arg1, o0);
                case 10:
                    o0 = ((api.m5.AesSiv) self).a;
                    arg1 = ((api.m5.PrfAesCmac) o0).a(arg1, i1);
                    return arg1;
            }
        }
    }
}
