package lowered.d5;

/** DeterministicAeadConfig.java (d5.b) */
public final class DeterministicAeadConfig {
    public static String a;
    /** Lk5/P; */
    public static Object b;
    /** Lk5/P; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d5.AesSivKeyManager.$allocate();
                    ((api.d5.AesSivKeyManager) o0).$init();
                    o0 = ((api.d5.AesSivKeyManager) o0).d();
                    api.d5.DeterministicAeadConfig.a = o0;
                    o0 = api.k5.RegistryConfig.W();
                    api.d5.DeterministicAeadConfig.b = o0;
                    o0 = api.k5.RegistryConfig.W();
                    api.d5.DeterministicAeadConfig.c = o0;
                case 1:
                    try {
                        api.d5.DeterministicAeadConfig.a();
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
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.d5.DeterministicAeadWrapper.e();
                    i0 = api.b5.TinkFips.a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    api.d5.AesSivKeyManager.m(i0);
                    return;
            }
        }
    }
}
