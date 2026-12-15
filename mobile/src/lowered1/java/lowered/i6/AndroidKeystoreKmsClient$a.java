package lowered.i6;

/** AndroidKeystoreKmsClient.java (i6.c$a) */
public final class AndroidKeystoreKmsClient$a {
    public String a;
    /** Ljava/security/KeyStore; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.i6.AndroidKeystoreKmsClient$a) self).a = o0;
                    ((api.i6.AndroidKeystoreKmsClient$a) self).b = o0;
                    i1 = api.i6.AndroidKeystoreKmsClient.c();
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    try {
                        o1 = "AndroidKeyStore";
                        o1 = api.java.security.KeyStore.getInstance(o1);
                        ((api.i6.AndroidKeystoreKmsClient$a) self).b = o1;
                        ((api.java.security.KeyStore) o1).load(o0);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                case 5:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o1).$init$2(o0);
                    throw (Throwable) o1;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "need Android Keystore on Android M or newer";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
