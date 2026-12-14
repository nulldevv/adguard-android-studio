package lowered.ch.qos.logback.core.net.ssl;

/** ch.qos.logback.core.net.ssl.SSLParametersConfiguration */
public final class SSLParametersConfiguration {
    /** [Ljava/lang/String; */
    public String[] enabledCipherSuites;
    /** [Ljava/lang/String; */
    public String[] enabledProtocols;
    public String excludedCipherSuites;
    public String excludedProtocols;
    public String includedCipherSuites;
    public String includedProtocols;
    /** Ljava/lang/Boolean; */
    public Object needClientAuth;
    /** Ljava/lang/Boolean; */
    public Object wantClientAuth;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        return;
    }

    /** enabledCipherSuites([Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object enabledCipherSuites(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledCipherSuites;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).getIncludedCipherSuites();
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).getExcludedCipherSuites();
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    arg1 = api.java.util.Arrays.copyOf$2(arg2, iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledCipherSuites = arg1;
                    block = 5; continue;
                case 4:
                    arg2 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).getIncludedCipherSuites();
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).getExcludedCipherSuites();
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).includedStrings(arg1, arg2, o0);
                    ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledCipherSuites = arg1;
                case 5:
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledCipherSuites;
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (i0 >= iA2) { block = 8; continue; }
                case 7:
                    o1 = ((Object[]) arg1)[i0];
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "enabled cipher suite: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    i0 = i0 + 1;
                    block = 6; continue;
                case 8:
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledCipherSuites;
                    return arg1;
            }
        }
    }

    /** enabledProtocols([Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object enabledProtocols(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledProtocols;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).getIncludedProtocols();
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).getExcludedProtocols();
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    arg1 = api.java.util.Arrays.copyOf$2(arg2, iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledProtocols = arg1;
                    block = 5; continue;
                case 4:
                    arg2 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).getIncludedProtocols();
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).getExcludedProtocols();
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).includedStrings(arg1, arg2, o0);
                    ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledProtocols = arg1;
                case 5:
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledProtocols;
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (i0 >= iA2) { block = 8; continue; }
                case 7:
                    o1 = ((Object[]) arg1)[i0];
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "enabled protocol: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    i0 = i0 + 1;
                    block = 6; continue;
                case 8:
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledProtocols;
                    return arg1;
            }
        }
    }

    /** includedStrings([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String; */
    public static Object includedStrings(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = api.java.util.Arrays.asList(arg1);
                    ((api.java.util.List) o0).addAll(arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).stringToArray(arg2);
                    api.ch.qos.logback.core.util.StringCollectionUtil.retainMatching(o0, arg1);
                case 2:
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).stringToArray(arg3);
                    api.ch.qos.logback.core.util.StringCollectionUtil.removeMatching(o0, arg1);
                case 4:
                    iA1 = ((api.java.util.List) o0).size();
                    arg1 = new api.java.lang.String[iA1];
                    arg1 = ((api.java.util.List) o0).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    return arg1;
            }
        }
    }

    /** stringToArray(Ljava/lang/String;)[Ljava/lang/String; */
    public static Object stringToArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "\\s*,\\s*";
        arg1 = ((api.java.lang.String) arg1).split(o0);
        return arg1;
    }

    /** configure(Lch/qos/logback/core/net/ssl/SSLConfigurable;)V */
    public static void configure(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLConfigurable) arg1).getSupportedProtocols();
                    o1 = ((api.ch.qos.logback.core.net.ssl.SSLConfigurable) arg1).getDefaultProtocols();
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledProtocols(o0, o1);
                    ((api.ch.qos.logback.core.net.ssl.SSLConfigurable) arg1).setEnabledProtocols(o0);
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLConfigurable) arg1).getSupportedCipherSuites();
                    o1 = ((api.ch.qos.logback.core.net.ssl.SSLConfigurable) arg1).getDefaultCipherSuites();
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).enabledCipherSuites(o0, o1);
                    ((api.ch.qos.logback.core.net.ssl.SSLConfigurable) arg1).setEnabledCipherSuites(o0);
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).isNeedClientAuth();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).isNeedClientAuth();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.ch.qos.logback.core.net.ssl.SSLConfigurable) arg1).setNeedClientAuth(i0);
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).isWantClientAuth();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).isWantClientAuth();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.ch.qos.logback.core.net.ssl.SSLConfigurable) arg1).setWantClientAuth(i0);
                case 4:
                    return;
            }
        }
    }

    /** getExcludedCipherSuites()Ljava/lang/String; */
    public static Object getExcludedCipherSuites(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).excludedCipherSuites;
        return o0;
    }

    /** getExcludedProtocols()Ljava/lang/String; */
    public static Object getExcludedProtocols(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).excludedProtocols;
        return o0;
    }

    /** getIncludedCipherSuites()Ljava/lang/String; */
    public static Object getIncludedCipherSuites(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).includedCipherSuites;
        return o0;
    }

    /** getIncludedProtocols()Ljava/lang/String; */
    public static Object getIncludedProtocols(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).includedProtocols;
        return o0;
    }

    /** isNeedClientAuth()Ljava/lang/Boolean; */
    public static Object isNeedClientAuth(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).needClientAuth;
        return o0;
    }

    /** isWantClientAuth()Ljava/lang/Boolean; */
    public static Object isWantClientAuth(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).wantClientAuth;
        return o0;
    }

    /** setExcludedCipherSuites(Ljava/lang/String;)V */
    public static void setExcludedCipherSuites(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).excludedCipherSuites = arg1;
        return;
    }

    /** setExcludedProtocols(Ljava/lang/String;)V */
    public static void setExcludedProtocols(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).excludedProtocols = arg1;
        return;
    }

    /** setIncludedCipherSuites(Ljava/lang/String;)V */
    public static void setIncludedCipherSuites(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).includedCipherSuites = arg1;
        return;
    }

    /** setIncludedProtocols(Ljava/lang/String;)V */
    public static void setIncludedProtocols(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).includedProtocols = arg1;
        return;
    }

    /** setNeedClientAuth(Ljava/lang/Boolean;)V */
    public static void setNeedClientAuth(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).needClientAuth = arg1;
        return;
    }

    /** setWantClientAuth(Ljava/lang/Boolean;)V */
    public static void setWantClientAuth(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) self).wantClientAuth = arg1;
        return;
    }
}
