package lowered.m5;

/** Hkdf.java (m5.n) */
public final class Hkdf {

    /** a(Ljava/lang/String;[B[B[BI)[B */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m5.EngineFactory.c;
                    o0 = ((api.m5.EngineFactory) o0).a(arg1);
                    o0 = bridge.Runtime.cast(o0, api.javax.crypto.Mac.class);
                    i1 = ((api.javax.crypto.Mac) o0).getMacLength();
                    i1 = i1 * 255;
                    if (arg5 > i1) { block = 10; continue; }
                case 1:
                    if (arg3 == null) { block = 5; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = api.javax.crypto.spec.SecretKeySpec.$allocate();
                    ((api.javax.crypto.spec.SecretKeySpec) o1).$init(arg3, arg1);
                    ((api.javax.crypto.Mac) o0).init(o1);
                    block = 6; continue;
                case 5:
                    arg3 = api.javax.crypto.spec.SecretKeySpec.$allocate();
                    i1 = ((api.javax.crypto.Mac) o0).getMacLength();
                    o1 = new byte[i1];
                    ((api.javax.crypto.spec.SecretKeySpec) arg3).$init(o1, arg1);
                    ((api.javax.crypto.Mac) o0).init(arg3);
                case 6:
                    arg2 = ((api.javax.crypto.Mac) o0).doFinal(arg2);
                    arg3 = new byte[arg5];
                    o1 = api.javax.crypto.spec.SecretKeySpec.$allocate();
                    ((api.javax.crypto.spec.SecretKeySpec) o1).$init(arg2, arg1);
                    ((api.javax.crypto.Mac) o0).init(o1);
                    iA0 = 0;
                    arg1 = null;
                    arg2 = new byte[iA0];
                    i1 = 1;
                    i2 = iA0;
                case 7:
                    ((api.javax.crypto.Mac) o0).update(arg2);
                    ((api.javax.crypto.Mac) o0).update(arg4);
                    iA1 = (byte) i1;
                    ((api.javax.crypto.Mac) o0).update(iA1);
                    arg2 = ((api.javax.crypto.Mac) o0).doFinal();
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i3 = i3 + i2;
                    if (i3 >= arg5) { block = 9; continue; }
                case 8:
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    api.java.lang.System.arraycopy(arg2, iA0, arg3, i2, i3);
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    arg5 = arg5 - i2;
                    api.java.lang.System.arraycopy(arg2, iA0, arg3, i2, arg5);
                    return arg3;
                case 10:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "size too large";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
