package lowered.ch.qos.logback.core.net.ssl;

/** ch.qos.logback.core.net.ssl.SecureRandomFactoryBean */
public final class SecureRandomFactoryBean {
    public String algorithm;
    public String provider;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createSecureRandom()Ljava/security/SecureRandom; */
    public static Object createSecureRandom(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).getProvider();
                        if (o0 == null) { block = 2; continue; }
                    } catch (caught.api.java.security.NoSuchProviderException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).getAlgorithm();
                        o1 = ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).getProvider();
                        o0 = api.java.security.SecureRandom.getInstance(o0, o1);
                        block = 3; continue;
                    } catch (caught.api.java.security.NoSuchProviderException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).getAlgorithm();
                        o0 = api.java.security.SecureRandom.getInstance(o0);
                    } catch (caught.api.java.security.NoSuchProviderException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.security.NoSuchAlgorithmException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no such secure random algorithm: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).getAlgorithm();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.NoSuchAlgorithmException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.security.NoSuchProviderException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no such secure random provider: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).getProvider();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.NoSuchProviderException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getAlgorithm()Ljava/lang/String; */
    public static Object getAlgorithm(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).algorithm;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "SHA1PRNG";
                case 2:
                    return o0;
            }
        }
    }

    /** getProvider()Ljava/lang/String; */
    public static Object getProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).provider;
        return o0;
    }

    /** setAlgorithm(Ljava/lang/String;)V */
    public static void setAlgorithm(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).algorithm = arg1;
        return;
    }

    /** setProvider(Ljava/lang/String;)V */
    public static void setProvider(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) self).provider = arg1;
        return;
    }
}
