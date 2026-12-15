package lowered.c6;

/** AeadConfig.java (c6.a) */
public final class AeadConfig {
    public static String a;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;
    public static String g;
    public static String h;
    /** Lo6/P; */
    public static Object i;
    /** Lo6/P; */
    public static Object j;
    /** Lo6/P; */
    public static Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c6.AesCtrHmacAeadKeyManager.$allocate();
                    ((api.c6.AesCtrHmacAeadKeyManager) o0).$init();
                    o0 = ((api.c6.AesCtrHmacAeadKeyManager) o0).d();
                    api.c6.AeadConfig.a = o0;
                    o0 = api.c6.AesGcmKeyManager.$allocate();
                    ((api.c6.AesGcmKeyManager) o0).$init();
                    o0 = ((api.c6.AesGcmKeyManager) o0).d();
                    api.c6.AeadConfig.b = o0;
                    o0 = api.c6.AesGcmSivKeyManager.$allocate();
                    ((api.c6.AesGcmSivKeyManager) o0).$init();
                    o0 = ((api.c6.AesGcmSivKeyManager) o0).d();
                    api.c6.AeadConfig.c = o0;
                    o0 = api.c6.AesEaxKeyManager.$allocate();
                    ((api.c6.AesEaxKeyManager) o0).$init();
                    o0 = ((api.c6.AesEaxKeyManager) o0).d();
                    api.c6.AeadConfig.d = o0;
                    o0 = api.c6.KmsAeadKeyManager.$allocate();
                    ((api.c6.KmsAeadKeyManager) o0).$init();
                    o0 = ((api.c6.KmsAeadKeyManager) o0).d();
                    api.c6.AeadConfig.e = o0;
                    o0 = api.c6.KmsEnvelopeAeadKeyManager.$allocate();
                    ((api.c6.KmsEnvelopeAeadKeyManager) o0).$init();
                    o0 = ((api.c6.KmsEnvelopeAeadKeyManager) o0).d();
                    api.c6.AeadConfig.f = o0;
                    o0 = api.c6.ChaCha20Poly1305KeyManager.$allocate();
                    ((api.c6.ChaCha20Poly1305KeyManager) o0).$init();
                    o0 = ((api.c6.ChaCha20Poly1305KeyManager) o0).d();
                    api.c6.AeadConfig.g = o0;
                    o0 = api.c6.XChaCha20Poly1305KeyManager.$allocate();
                    ((api.c6.XChaCha20Poly1305KeyManager) o0).$init();
                    o0 = ((api.c6.XChaCha20Poly1305KeyManager) o0).d();
                    api.c6.AeadConfig.h = o0;
                    o0 = api.o6.RegistryConfig.W();
                    api.c6.AeadConfig.i = o0;
                    api.c6.AeadConfig.j = o0;
                    api.c6.AeadConfig.k = o0;
                case 1:
                    try {
                        api.c6.AeadConfig.a();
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
        api.c6.AeadConfig.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.c6.AeadWrapper.e();
                    api.k6.MacConfig.b();
                    i0 = 1;
                    api.c6.AesCtrHmacAeadKeyManager.p(i0);
                    api.c6.AesGcmKeyManager.o(i0);
                    i1 = api.f6.TinkFips.a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.c6.AesEaxKeyManager.o(i0);
                    api.c6.AesGcmSivKeyManager.p(i0);
                    api.c6.ChaCha20Poly1305KeyManager.m(i0);
                    api.c6.KmsAeadKeyManager.m(i0);
                    api.c6.KmsEnvelopeAeadKeyManager.m(i0);
                    api.c6.XChaCha20Poly1305KeyManager.m(i0);
                    return;
            }
        }
    }
}
