package lowered.ch.qos.logback.core.net.ssl;

/** ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean */
public final class KeyManagerFactoryFactoryBean {
    public String algorithm;
    public String provider;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createKeyManagerFactory()Ljavax/net/ssl/KeyManagerFactory; */
    public static Object createKeyManagerFactory(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) self).getProvider();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) self).getAlgorithm();
                    o1 = ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) self).getProvider();
                    o0 = api.javax.net.ssl.KeyManagerFactory.getInstance(o0, o1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) self).getAlgorithm();
                    o0 = api.javax.net.ssl.KeyManagerFactory.getInstance(o0);
                case 3:
                    return o0;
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
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) self).algorithm;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm();
                case 2:
                    return o0;
            }
        }
    }

    /** getProvider()Ljava/lang/String; */
    public static Object getProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) self).provider;
        return o0;
    }

    /** setAlgorithm(Ljava/lang/String;)V */
    public static void setAlgorithm(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) self).algorithm = arg1;
        return;
    }

    /** setProvider(Ljava/lang/String;)V */
    public static void setProvider(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) self).provider = arg1;
        return;
    }
}
