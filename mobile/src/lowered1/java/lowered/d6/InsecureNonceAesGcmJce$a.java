package lowered.d6;

/** InsecureNonceAesGcmJce.java (d6.b$a) */
public final class InsecureNonceAesGcmJce$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.ThreadLocal) self).$init();
        return;
    }

    /** a()Ljavax/crypto/Cipher; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.q6.EngineFactory.b;
                        o1 = "AES/GCM/NoPadding";
                        o0 = ((api.q6.EngineFactory) o0).a(o1);
                        o0 = bridge.Runtime.cast(o0, api.javax.crypto.Cipher.class);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** initialValue()Ljava/lang/Object; */
    public static Object initialValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d6.InsecureNonceAesGcmJce$a) self).a();
        return o0;
    }
}
