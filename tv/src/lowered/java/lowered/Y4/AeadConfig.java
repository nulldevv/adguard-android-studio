package lowered.Y4;

/** AeadConfig.java (Y4.a) */
public final class AeadConfig {
    public static String a;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;
    public static String g;
    public static String h;
    /** Lk5/P; */
    public static Object i;
    /** Lk5/P; */
    public static Object j;
    /** Lk5/P; */
    public static Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Y4.AesCtrHmacAeadKeyManager.$allocate();
                    ((api.Y4.AesCtrHmacAeadKeyManager) o0).$init();
                    o0 = ((api.Y4.AesCtrHmacAeadKeyManager) o0).d();
                    api.Y4.AeadConfig.a = o0;
                    o0 = api.Y4.AesGcmKeyManager.$allocate();
                    ((api.Y4.AesGcmKeyManager) o0).$init();
                    o0 = ((api.Y4.AesGcmKeyManager) o0).d();
                    api.Y4.AeadConfig.b = o0;
                    o0 = api.Y4.AesGcmSivKeyManager.$allocate();
                    ((api.Y4.AesGcmSivKeyManager) o0).$init();
                    o0 = ((api.Y4.AesGcmSivKeyManager) o0).d();
                    api.Y4.AeadConfig.c = o0;
                    o0 = api.Y4.AesEaxKeyManager.$allocate();
                    ((api.Y4.AesEaxKeyManager) o0).$init();
                    o0 = ((api.Y4.AesEaxKeyManager) o0).d();
                    api.Y4.AeadConfig.d = o0;
                    o0 = api.Y4.KmsAeadKeyManager.$allocate();
                    ((api.Y4.KmsAeadKeyManager) o0).$init();
                    o0 = ((api.Y4.KmsAeadKeyManager) o0).d();
                    api.Y4.AeadConfig.e = o0;
                    o0 = api.Y4.KmsEnvelopeAeadKeyManager.$allocate();
                    ((api.Y4.KmsEnvelopeAeadKeyManager) o0).$init();
                    o0 = ((api.Y4.KmsEnvelopeAeadKeyManager) o0).d();
                    api.Y4.AeadConfig.f = o0;
                    o0 = api.Y4.ChaCha20Poly1305KeyManager.$allocate();
                    ((api.Y4.ChaCha20Poly1305KeyManager) o0).$init();
                    o0 = ((api.Y4.ChaCha20Poly1305KeyManager) o0).d();
                    api.Y4.AeadConfig.g = o0;
                    o0 = api.Y4.XChaCha20Poly1305KeyManager.$allocate();
                    ((api.Y4.XChaCha20Poly1305KeyManager) o0).$init();
                    o0 = ((api.Y4.XChaCha20Poly1305KeyManager) o0).d();
                    api.Y4.AeadConfig.h = o0;
                    o0 = api.k5.RegistryConfig.W();
                    api.Y4.AeadConfig.i = o0;
                    api.Y4.AeadConfig.j = o0;
                    api.Y4.AeadConfig.k = o0;
                case 1:
                    try {
                        api.Y4.AeadConfig.a();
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
        api.Y4.AeadConfig.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.Y4.AeadWrapper.e();
                    api.g5.MacConfig.b();
                    i0 = 1;
                    api.Y4.AesCtrHmacAeadKeyManager.p(i0);
                    api.Y4.AesGcmKeyManager.o(i0);
                    i1 = api.b5.TinkFips.a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.Y4.AesEaxKeyManager.o(i0);
                    api.Y4.AesGcmSivKeyManager.p(i0);
                    api.Y4.ChaCha20Poly1305KeyManager.m(i0);
                    api.Y4.KmsAeadKeyManager.m(i0);
                    api.Y4.KmsEnvelopeAeadKeyManager.m(i0);
                    api.Y4.XChaCha20Poly1305KeyManager.m(i0);
                    return;
            }
        }
    }
}
