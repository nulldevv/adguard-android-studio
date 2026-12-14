package lowered.l6;

/** l6.c */
public final class c {
    /** Lg6/b$b; */
    public static Object b;
    /** Lk6/i; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g6.b$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        api.l6.c.b = o0;
        return;
    }

    /** <init>(Lk6/i;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.l6.c.b;
                    i0 = ((api.g6.b$b) o0).isCompatible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.l6.c) self).a = arg1;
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
