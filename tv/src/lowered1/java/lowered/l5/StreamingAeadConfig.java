package lowered.l5;

/** StreamingAeadConfig.java (l5.d) */
public final class StreamingAeadConfig {
    public static String a;
    public static String b;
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
                    o0 = api.l5.AesCtrHmacStreamingKeyManager.$allocate();
                    ((api.l5.AesCtrHmacStreamingKeyManager) o0).$init();
                    o0 = ((api.l5.AesCtrHmacStreamingKeyManager) o0).d();
                    api.l5.StreamingAeadConfig.a = o0;
                    o0 = api.l5.AesGcmHkdfStreamingKeyManager.$allocate();
                    ((api.l5.AesGcmHkdfStreamingKeyManager) o0).$init();
                    o0 = ((api.l5.AesGcmHkdfStreamingKeyManager) o0).d();
                    api.l5.StreamingAeadConfig.b = o0;
                    o0 = api.k5.RegistryConfig.W();
                    api.l5.StreamingAeadConfig.c = o0;
                    o0 = api.k5.RegistryConfig.W();
                    api.l5.StreamingAeadConfig.d = o0;
                case 1:
                    try {
                        api.l5.StreamingAeadConfig.a();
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
        api.l5.StreamingAeadConfig.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.l5.StreamingAeadWrapper.d();
                    i0 = api.b5.TinkFips.a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    api.l5.AesCtrHmacStreamingKeyManager.p(i0);
                    api.l5.AesGcmHkdfStreamingKeyManager.p(i0);
                    return;
            }
        }
    }
}
