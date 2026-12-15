package lowered.p6;

/** StreamingAeadConfig.java (p6.d) */
public final class StreamingAeadConfig {
    public static String a;
    public static String b;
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
                    o0 = api.p6.AesCtrHmacStreamingKeyManager.$allocate();
                    ((api.p6.AesCtrHmacStreamingKeyManager) o0).$init();
                    o0 = ((api.p6.AesCtrHmacStreamingKeyManager) o0).d();
                    api.p6.StreamingAeadConfig.a = o0;
                    o0 = api.p6.AesGcmHkdfStreamingKeyManager.$allocate();
                    ((api.p6.AesGcmHkdfStreamingKeyManager) o0).$init();
                    o0 = ((api.p6.AesGcmHkdfStreamingKeyManager) o0).d();
                    api.p6.StreamingAeadConfig.b = o0;
                    o0 = api.o6.RegistryConfig.W();
                    api.p6.StreamingAeadConfig.c = o0;
                    o0 = api.o6.RegistryConfig.W();
                    api.p6.StreamingAeadConfig.d = o0;
                case 1:
                    try {
                        api.p6.StreamingAeadConfig.a();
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
        api.p6.StreamingAeadConfig.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.p6.StreamingAeadWrapper.d();
                    i0 = api.f6.TinkFips.a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    api.p6.AesCtrHmacStreamingKeyManager.p(i0);
                    api.p6.AesGcmHkdfStreamingKeyManager.p(i0);
                    return;
            }
        }
    }
}
