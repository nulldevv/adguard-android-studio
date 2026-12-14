package lowered.h5;

/** h5.c */
public final class c {
    /** Lc5/b$b; */
    public static Object b;
    /** Lg5/i; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.c5.b$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        api.h5.c.b = o0;
        return;
    }

    /** <init>(Lg5/i;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.h5.c.b;
                    i0 = ((api.c5.b$b) o0).isCompatible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.h5.c) self).a = arg1;
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
