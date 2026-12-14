package lowered.l6;

/** l6.b */
public final class b {
    /** Lg6/b$b; */
    public static Object b;
    /** Lk6/a; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g6.b$b.ALGORITHM_NOT_FIPS;
        api.l6.b.b = o0;
        return;
    }

    /** <init>(Lk6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.l6.b.b;
                    i0 = ((api.g6.b$b) o0).isCompatible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.l6.b) self).a = arg1;
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "Can not use AES-CMAC in FIPS-mode.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
