package lowered.ch.qos.logback.core.net.ssl;

/** ch.qos.logback.core.net.ssl.SSLContextFactoryBean */
public final class SSLContextFactoryBean {
    public static final String JSSE_KEY_STORE_PROPERTY = "javax.net.ssl.keyStore";
    public static final String JSSE_TRUST_STORE_PROPERTY = "javax.net.ssl.trustStore";
    /** Lch/qos/logback/core/net/ssl/KeyManagerFactoryFactoryBean; */
    public Object keyManagerFactory;
    /** Lch/qos/logback/core/net/ssl/KeyStoreFactoryBean; */
    public Object keyStore;
    public String protocol;
    public String provider;
    /** Lch/qos/logback/core/net/ssl/SecureRandomFactoryBean; */
    public Object secureRandom;
    /** Lch/qos/logback/core/net/ssl/TrustManagerFactoryFactoryBean; */
    public Object trustManagerFactory;
    /** Lch/qos/logback/core/net/ssl/KeyStoreFactoryBean; */
    public Object trustStore;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createKeyManagers(Lch/qos/logback/core/spi/ContextAware;)[Ljavax/net/ssl/KeyManager; */
    public static Object createKeyManagers(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getKeyStore();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getKeyStore();
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) o0).createKeyStore();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "key store of type \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.security.KeyStore) o0).getType();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "\' provider \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o3 = ((api.java.security.KeyStore) o0).getProvider();
                    ((api.java.lang.StringBuilder) o1).append$2(o3);
                    o3 = "\': ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getKeyStore();
                    o3 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) o3).getLocation();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAware) arg1).addInfo(o1);
                    o1 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getKeyManagerFactory();
                    o1 = ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) o1).createKeyManagerFactory();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "key manager algorithm \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.javax.net.ssl.KeyManagerFactory) o1).getAlgorithm();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.javax.net.ssl.KeyManagerFactory) o1).getProvider();
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAware) arg1).addInfo(o2);
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getKeyStore();
                    arg1 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) arg1).getPassword();
                    arg1 = ((api.java.lang.String) arg1).toCharArray();
                    ((api.javax.net.ssl.KeyManagerFactory) o1).init(o0, arg1);
                    arg1 = ((api.javax.net.ssl.KeyManagerFactory) o1).getKeyManagers();
                    return arg1;
            }
        }
    }

    /** createSecureRandom(Lch/qos/logback/core/spi/ContextAware;)Ljava/security/SecureRandom; */
    public static Object createSecureRandom(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getSecureRandom();
        o0 = ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) o0).createSecureRandom();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "secure random algorithm \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.security.SecureRandom) o0).getAlgorithm();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "\' provider \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.security.SecureRandom) o0).getProvider();
        ((api.java.lang.StringBuilder) o1).append$2(o2);
        o2 = "\'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.ch.qos.logback.core.spi.ContextAware) arg1).addInfo(o1);
        return o0;
    }

    /** createTrustManagers(Lch/qos/logback/core/spi/ContextAware;)[Ljavax/net/ssl/TrustManager; */
    public static Object createTrustManagers(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getTrustStore();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getTrustStore();
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) o0).createKeyStore();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "trust store of type \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.security.KeyStore) o0).getType();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "\' provider \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o3 = ((api.java.security.KeyStore) o0).getProvider();
                    ((api.java.lang.StringBuilder) o1).append$2(o3);
                    o3 = "\': ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getTrustStore();
                    o3 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) o3).getLocation();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAware) arg1).addInfo(o1);
                    o1 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getTrustManagerFactory();
                    o1 = ((api.ch.qos.logback.core.net.ssl.TrustManagerFactoryFactoryBean) o1).createTrustManagerFactory();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "trust manager algorithm \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.javax.net.ssl.TrustManagerFactory) o1).getAlgorithm();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.javax.net.ssl.TrustManagerFactory) o1).getProvider();
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAware) arg1).addInfo(o2);
                    ((api.javax.net.ssl.TrustManagerFactory) o1).init(o0);
                    arg1 = ((api.javax.net.ssl.TrustManagerFactory) o1).getTrustManagers();
                    return arg1;
            }
        }
    }

    /** keyStoreFromSystemProperties(Ljava/lang/String;)Lch/qos/logback/core/net/ssl/KeyStoreFactoryBean; */
    public static Object keyStoreFromSystemProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.System.getProperty(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean.$allocate();
                    ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) o0).$init();
                    o1 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).locationFromSystemProperty(arg1);
                    ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) o0).setLocation(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = "Provider";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.System.getProperty(o1);
                    ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) o0).setProvider(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = "Password";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.System.getProperty(o1);
                    ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) o0).setPassword(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "Type";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = api.java.lang.System.getProperty(arg1);
                    ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) o0).setType(arg1);
                    return o0;
            }
        }
    }

    /** locationFromSystemProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object locationFromSystemProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.java.lang.System.getProperty(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = "file:";
                    i1 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 3:
                    return arg1;
            }
        }
    }

    /** createContext(Lch/qos/logback/core/spi/ContextAware;)Ljavax/net/ssl/SSLContext; */
    public static Object createContext(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getProvider();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getProtocol();
                    o1 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getProvider();
                    o0 = api.javax.net.ssl.SSLContext.getInstance(o0, o1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).getProtocol();
                    o0 = api.javax.net.ssl.SSLContext.getInstance(o0);
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "SSL protocol \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.javax.net.ssl.SSLContext) o0).getProtocol();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "\' provider \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.javax.net.ssl.SSLContext) o0).getProvider();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAware) arg1).addInfo(o1);
                    o1 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).createKeyManagers(arg1);
                    o2 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).createTrustManagers(arg1);
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).createSecureRandom(arg1);
                    ((api.javax.net.ssl.SSLContext) o0).init(o1, o2, arg1);
                    return o0;
            }
        }
    }

    /** getKeyManagerFactory()Lch/qos/logback/core/net/ssl/KeyManagerFactoryFactoryBean; */
    public static Object getKeyManagerFactory(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).keyManagerFactory;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean.$allocate();
                    ((api.ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean) o0).$init();
                case 2:
                    return o0;
            }
        }
    }

    /** getKeyStore()Lch/qos/logback/core/net/ssl/KeyStoreFactoryBean; */
    public static Object getKeyStore(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).keyStore;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "javax.net.ssl.keyStore";
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).keyStoreFromSystemProperties(o0);
                    ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).keyStore = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).keyStore;
                    return o0;
            }
        }
    }

    /** getProtocol()Ljava/lang/String; */
    public static Object getProtocol(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).protocol;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "SSL";
                case 2:
                    return o0;
            }
        }
    }

    /** getProvider()Ljava/lang/String; */
    public static Object getProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).provider;
        return o0;
    }

    /** getSecureRandom()Lch/qos/logback/core/net/ssl/SecureRandomFactoryBean; */
    public static Object getSecureRandom(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).secureRandom;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean.$allocate();
                    ((api.ch.qos.logback.core.net.ssl.SecureRandomFactoryBean) o0).$init();
                case 2:
                    return o0;
            }
        }
    }

    /** getTrustManagerFactory()Lch/qos/logback/core/net/ssl/TrustManagerFactoryFactoryBean; */
    public static Object getTrustManagerFactory(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).trustManagerFactory;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.net.ssl.TrustManagerFactoryFactoryBean.$allocate();
                    ((api.ch.qos.logback.core.net.ssl.TrustManagerFactoryFactoryBean) o0).$init();
                case 2:
                    return o0;
            }
        }
    }

    /** getTrustStore()Lch/qos/logback/core/net/ssl/KeyStoreFactoryBean; */
    public static Object getTrustStore(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).trustStore;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "javax.net.ssl.trustStore";
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).keyStoreFromSystemProperties(o0);
                    ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).trustStore = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).trustStore;
                    return o0;
            }
        }
    }

    /** setKeyManagerFactory(Lch/qos/logback/core/net/ssl/KeyManagerFactoryFactoryBean;)V */
    public static void setKeyManagerFactory(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).keyManagerFactory = arg1;
        return;
    }

    /** setKeyStore(Lch/qos/logback/core/net/ssl/KeyStoreFactoryBean;)V */
    public static void setKeyStore(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).keyStore = arg1;
        return;
    }

    /** setProtocol(Ljava/lang/String;)V */
    public static void setProtocol(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).protocol = arg1;
        return;
    }

    /** setProvider(Ljava/lang/String;)V */
    public static void setProvider(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).provider = arg1;
        return;
    }

    /** setSecureRandom(Lch/qos/logback/core/net/ssl/SecureRandomFactoryBean;)V */
    public static void setSecureRandom(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).secureRandom = arg1;
        return;
    }

    /** setTrustManagerFactory(Lch/qos/logback/core/net/ssl/TrustManagerFactoryFactoryBean;)V */
    public static void setTrustManagerFactory(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).trustManagerFactory = arg1;
        return;
    }

    /** setTrustStore(Lch/qos/logback/core/net/ssl/KeyStoreFactoryBean;)V */
    public static void setTrustStore(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) self).trustStore = arg1;
        return;
    }
}
