package lowered.ch.qos.logback.core.net.ssl;

/** ch.qos.logback.core.net.ssl.KeyStoreFactoryBean */
public final class KeyStoreFactoryBean {
    public String location;
    public String password;
    public String provider;
    public String type;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** newKeyStore()Ljava/security/KeyStore; */
    public static Object newKeyStore(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getProvider();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getType();
                    o1 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getProvider();
                    o0 = api.java.security.KeyStore.getInstance(o0, o1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getType();
                    o0 = api.java.security.KeyStore.getInstance(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** createKeyStore()Ljava/security/KeyStore; */
    public static Object createKeyStore(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getLocation();
                    if (o0 == null) { block = 19; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    try {
                        o1 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getLocation();
                        o1 = api.ch.qos.logback.core.util.LocationUtil.urlForResource(o1);
                        o0 = ((api.java.net.URL) o1).openStream();
                        o1 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).newKeyStore();
                        o2 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getPassword();
                        o2 = ((api.java.lang.String) o2).toCharArray();
                        ((api.java.security.KeyStore) o1).load(o0, o2);
                    } catch (caught.api.java.security.NoSuchProviderException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    try {
                        ((api.java.io.InputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o2 = api.java.lang.System.err;
                    ((api.java.lang.Throwable) o0).printStackTrace(o2);
                case 7:
                    return o1;
                case 8:
                    o1 = caughtError;
                    block = 14; continue;
                case 9:
                    o1 = caughtError;
                case 10:
                    try {
                        o2 = api.java.security.KeyStoreException.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getLocation();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ": ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.java.lang.Throwable) o1).getMessage();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.security.KeyStoreException) o2).$init(o3, o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o1 = api.java.security.KeyStoreException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getLocation();
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ": file not found";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.security.KeyStoreException) o1).$init(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o1 = api.java.security.NoSuchAlgorithmException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "no such keystore type: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getType();
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.security.NoSuchAlgorithmException) o1).$init(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o1 = api.java.security.NoSuchProviderException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "no such keystore provider: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).getProvider();
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.security.NoSuchProviderException) o1).$init(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    if (o0 == null) { block = 18; continue; }
                case 15:
                    try {
                        ((api.java.io.InputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    block = 18; continue;
                case 17:
                    o0 = caughtError;
                    o2 = api.java.lang.System.err;
                    ((api.java.lang.Throwable) o0).printStackTrace(o2);
                case 18:
                    throw (Throwable) o1;
                case 19:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "location is required";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getLocation()Ljava/lang/String; */
    public static Object getLocation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).location;
        return o0;
    }

    /** getPassword()Ljava/lang/String; */
    public static Object getPassword(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).password;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "changeit";
                case 2:
                    return o0;
            }
        }
    }

    /** getProvider()Ljava/lang/String; */
    public static Object getProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).provider;
        return o0;
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).type;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "JKS";
                case 2:
                    return o0;
            }
        }
    }

    /** setLocation(Ljava/lang/String;)V */
    public static void setLocation(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).location = arg1;
        return;
    }

    /** setPassword(Ljava/lang/String;)V */
    public static void setPassword(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).password = arg1;
        return;
    }

    /** setProvider(Ljava/lang/String;)V */
    public static void setProvider(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).provider = arg1;
        return;
    }

    /** setType(Ljava/lang/String;)V */
    public static void setType(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.KeyStoreFactoryBean) self).type = arg1;
        return;
    }
}
