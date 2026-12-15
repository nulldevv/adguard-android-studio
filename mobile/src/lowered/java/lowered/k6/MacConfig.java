package lowered.k6;

/** MacConfig.java (k6.o) */
public final class MacConfig {
    public static String a;
    /** Lo6/P; */
    public static Object b;
    /** Lo6/P; */
    public static Object c;
    /** Lo6/P; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k6.HmacKeyManager.$allocate();
                    ((api.k6.HmacKeyManager) o0).$init();
                    o0 = ((api.k6.HmacKeyManager) o0).d();
                    api.k6.MacConfig.a = o0;
                    o0 = api.o6.RegistryConfig.W();
                    api.k6.MacConfig.b = o0;
                    api.k6.MacConfig.c = o0;
                    api.k6.MacConfig.d = o0;
                case 1:
                    try {
                        api.k6.MacConfig.a();
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.ExceptionInInitializerError.$allocate();
                    ((api.java.lang.ExceptionInInitializerError) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** a()V */
    public static void a() throws Throwable {
        api.k6.MacConfig.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.k6.MacWrapper.f();
                    api.k6.ChunkedMacWrapper.d();
                    i0 = 1;
                    api.k6.HmacKeyManager.p(i0);
                    i1 = api.f6.TinkFips.a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.k6.AesCmacKeyManager.o(i0);
                    return;
            }
        }
    }
}
