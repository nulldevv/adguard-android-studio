package lowered.g5;

/** MacConfig.java (g5.o) */
public final class MacConfig {
    public static String a;
    /** Lk5/P; */
    public static Object b;
    /** Lk5/P; */
    public static Object c;
    /** Lk5/P; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g5.HmacKeyManager.$allocate();
                    ((api.g5.HmacKeyManager) o0).$init();
                    o0 = ((api.g5.HmacKeyManager) o0).d();
                    api.g5.MacConfig.a = o0;
                    o0 = api.k5.RegistryConfig.W();
                    api.g5.MacConfig.b = o0;
                    api.g5.MacConfig.c = o0;
                    api.g5.MacConfig.d = o0;
                case 1:
                    try {
                        api.g5.MacConfig.a();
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
        api.g5.MacConfig.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.g5.MacWrapper.f();
                    api.g5.ChunkedMacWrapper.d();
                    i0 = 1;
                    api.g5.HmacKeyManager.p(i0);
                    i1 = api.b5.TinkFips.a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.g5.AesCmacKeyManager.o(i0);
                    return;
            }
        }
    }
}
