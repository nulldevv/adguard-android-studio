package com.adguard.dnslibs.proxy;

import android.content.Context;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.security.KeyStore;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import q9.e;

public class DnsProxy implements Closeable {
    private static final String LIBNAME = "adguard-dns";
    private final long nativePtr;
    private State state;

    public static class EventsAdapter {
        private static final Logger log = DnsProxy.getLogger(EventsAdapter.class);
        private final CertificateFactory certificateFactory;
        private final X509TrustManager trustManager;
        private final DnsProxyEvents userEvents;

        public EventsAdapter(DnsProxyEvents dnsProxyEvents) {
            this.userEvents = dnsProxyEvents;
            try {
                this.certificateFactory = CertificateFactory.getInstance("X.509");
                KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
                keyStore.load(null);
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(keyStore);
                this.trustManager = (X509TrustManager) trustManagerFactory.getTrustManagers()[0];
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize X509 stuff", e);
            }
        }

        private static void logHandlerException(Exception exc) {
            log.error("Unexpected exception in event handler: ", exc);
        }

        public String onCertificateVerification(CertificateVerificationEvent certificateVerificationEvent) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add((X509Certificate) this.certificateFactory.generateCertificate(new ByteArrayInputStream(certificateVerificationEvent.getCertificate())));
                Iterator it = certificateVerificationEvent.getChain().iterator();
                while (it.hasNext()) {
                    arrayList.add((X509Certificate) this.certificateFactory.generateCertificate(new ByteArrayInputStream((byte[]) it.next())));
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.trustManager.checkServerTrusted((X509Certificate[]) arrayList.toArray(new X509Certificate[0]), "UNKNOWN");
                log.debug("Certificate verification took {}ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return null;
            } catch (Exception e) {
                return e.toString();
            }
        }

        public void onRequestProcessed(DnsRequestProcessedEvent dnsRequestProcessedEvent) {
            try {
                DnsProxyEvents dnsProxyEvents = this.userEvents;
                if (dnsProxyEvents != null) {
                    dnsProxyEvents.onRequestProcessed(dnsRequestProcessedEvent);
                }
            } catch (Exception e) {
                logHandlerException(e);
            }
        }
    }

    public enum InitErrorCode {
        PROXY_NOT_SET,
        EVENT_LOOP_NOT_SET,
        INVALID_ADDRESS,
        EMPTY_PROXY,
        PROTOCOL_ERROR,
        LISTENER_INIT_ERROR,
        INVALID_IPV4,
        INVALID_IPV6,
        UPSTREAM_INIT_ERROR,
        FALLBACK_FILTER_INIT_ERROR,
        FILTER_LOAD_ERROR,
        MEM_LIMIT_REACHED,
        NON_UNIQUE_FILTER_ID,
        OK
    }

    public static class InitResult {
        public InitErrorCode code = InitErrorCode.OK;
        public String description = "";
        public boolean success;
    }

    public enum LogLevel {
        ERROR,
        WARN,
        INFO,
        DEBUG,
        TRACE;

        public static LogLevel translate(int i) {
            if (i < 0 || i >= values().length) {
                throw new IllegalArgumentException("nativeLogLevel out of range");
            }
            return values()[i];
        }
    }

    public interface Logger {
        default void debug(String str, Throwable th) {
            log(LogLevel.DEBUG, str + ": {}", th);
        }

        default void error(String str, Throwable th) {
            log(LogLevel.ERROR, str + ": {}", th);
        }

        default void info(String str, Throwable th) {
            log(LogLevel.INFO, str + ": {}", th);
        }

        void log(LogLevel logLevel, String str, Object... objArr);

        default void trace(String str, Throwable th) {
            log(LogLevel.TRACE, str + ": {}", th);
        }

        default void warn(String str, Throwable th) {
            log(LogLevel.WARN, str + ": {}", th);
        }

        default void debug(String str, Object... objArr) {
            log(LogLevel.DEBUG, str, objArr);
        }

        default void error(String str, Object... objArr) {
            log(LogLevel.ERROR, str, objArr);
        }

        default void info(String str, Object... objArr) {
            log(LogLevel.INFO, str, objArr);
        }

        default void trace(String str, Object... objArr) {
            log(LogLevel.TRACE, str, objArr);
        }

        default void warn(String str, Object... objArr) {
            log(LogLevel.WARN, str, objArr);
        }
    }

    @FunctionalInterface
    public interface LoggingCallback {
        void log(int i, String str);
    }

    public enum ReapplyOption {
        SETTINGS(1),
        FILTERS(2);

        public final int code;

        ReapplyOption(int i) {
            this.code = i;
        }

        public static int encode(EnumSet<ReapplyOption> enumSet) {
            Iterator<ReapplyOption> it = enumSet.iterator();
            int i = 0;
            while (it.hasNext()) {
                i |= it.next().code;
            }
            return i;
        }
    }

    public enum State {
        NEW,
        INITIALIZED,
        CLOSED
    }

    static {
        load();
    }

    private DnsProxy() {
        this.state = State.NEW;
        this.nativePtr = create();
    }

    public static native void crash();

    private native long create();

    private native void deinit(long j);

    private native void delete(long j);

    private native FilteringLogAction filteringLogActionFromEvent(long j, DnsRequestProcessedEvent dnsRequestProcessedEvent);

    private native String generateRuleFromTemplate(long j, FilteringLogAction.RuleTemplate ruleTemplate, DnsRequestProcessedEvent dnsRequestProcessedEvent, int i);

    public static DnsProxySettings getDefaultSettings() {
        DnsProxy dnsProxy = new DnsProxy();
        try {
            DnsProxySettings defaultSettings = dnsProxy.getDefaultSettings(dnsProxy.nativePtr);
            dnsProxy.close();
            return defaultSettings;
        } catch (Throwable th) {
            try {
                dnsProxy.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private native DnsProxySettings getDefaultSettings(long j);

    public static Logger getLogger(final Class<?> cls) {
        return new Logger() {
            @Override
            public final void log(DnsProxy.LogLevel logLevel, String str, Object[] objArr) {
                DnsProxy.lambda$getLogger$0(cls, logLevel, str, objArr);
            }
        };
    }

    private native DnsProxySettings getSettings(long j);

    private native byte[] handleMessage(long j, byte[] bArr, DnsMessageInfo dnsMessageInfo);

    private native void handleMessageAsync(long j, byte[] bArr, DnsMessageInfo dnsMessageInfo, Consumer<byte[]> consumer);

    private native InitResult init(long j, DnsProxySettings dnsProxySettings, EventsAdapter eventsAdapter);

    public static native boolean isValidRule(String str);

    public static void lambda$getLogger$0(Class cls, LogLevel logLevel, String str, Object[] objArr) {
        log(logLevel.ordinal(), cls.getSimpleName() + e.a(str, objArr).a());
    }

    private static void load() {
        System.loadLibrary("adguard-dns");
    }

    private static native void log(int i, String str);

    private native InitResult reapplySettings(long j, DnsProxySettings dnsProxySettings, int i);

    private static native void setApplicationContext(Context context);

    private static native void setLogLevel(int i);

    public static void setLogLevel(LogLevel logLevel) {
        setLogLevel(logLevel.ordinal());
    }

    public static native void setLoggingCallback(LoggingCallback loggingCallback);

    public static void testUpstream(UpstreamSettings upstreamSettings, long j, boolean z, boolean z2) {
        DnsProxy dnsProxy = new DnsProxy();
        try {
            String strTestUpstreamNative = testUpstreamNative(dnsProxy.nativePtr, upstreamSettings, j, z, new EventsAdapter(null), z2);
            dnsProxy.close();
            if (strTestUpstreamNative != null) {
                throw new IllegalArgumentException(strTestUpstreamNative);
            }
        } catch (Throwable th) {
            try {
                dnsProxy.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static native String testUpstreamNative(long j, Object obj, long j2, boolean z, Object obj2, boolean z2);

    public static native String version();

    @Override
    public void close() {
        if (this.state == State.INITIALIZED) {
            deinit(this.nativePtr);
            this.state = State.NEW;
        }
        if (this.state == State.NEW) {
            delete(this.nativePtr);
            this.state = State.CLOSED;
        }
    }

    public FilteringLogAction filteringLogActionFromEvent(DnsRequestProcessedEvent dnsRequestProcessedEvent) {
        long j = this.nativePtr;
        Objects.requireNonNull(dnsRequestProcessedEvent);
        return filteringLogActionFromEvent(j, dnsRequestProcessedEvent);
    }

    public String generateRuleWithOptions(FilteringLogAction.RuleTemplate ruleTemplate, DnsRequestProcessedEvent dnsRequestProcessedEvent, EnumSet<FilteringLogAction.Option> enumSet) {
        Iterator<FilteringLogAction.Option> it = enumSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= it.next().value;
        }
        long j = this.nativePtr;
        Objects.requireNonNull(ruleTemplate);
        Objects.requireNonNull(dnsRequestProcessedEvent);
        return generateRuleFromTemplate(j, ruleTemplate, dnsRequestProcessedEvent, i);
    }

    public DnsProxySettings getSettings() {
        if (this.state == State.INITIALIZED) {
            return getSettings(this.nativePtr);
        }
        throw new IllegalStateException("Closed");
    }

    public byte[] handleMessage(byte[] bArr, DnsMessageInfo dnsMessageInfo) {
        if (this.state == State.INITIALIZED) {
            return handleMessage(this.nativePtr, bArr, dnsMessageInfo);
        }
        throw new IllegalStateException("Closed");
    }

    public void handleMessageAsync(byte[] bArr, DnsMessageInfo dnsMessageInfo, Consumer<byte[]> consumer) {
        if (this.state != State.INITIALIZED) {
            throw new IllegalStateException("Closed");
        }
        handleMessageAsync(this.nativePtr, bArr, dnsMessageInfo, consumer);
    }

    public InitResult reapplySettings(DnsProxySettings dnsProxySettings, EnumSet<ReapplyOption> enumSet) {
        if (this.state != State.INITIALIZED) {
            throw new IllegalStateException("Closed");
        }
        InitResult initResultReapplySettings = reapplySettings(this.nativePtr, dnsProxySettings, ReapplyOption.encode(enumSet));
        if (initResultReapplySettings.success) {
            return initResultReapplySettings;
        }
        throw new DnsProxyInitException(initResultReapplySettings);
    }

    public DnsProxy(Context context, DnsProxySettings dnsProxySettings) {
        this(context, dnsProxySettings, null);
    }

    public DnsProxy(Context context, DnsProxySettings dnsProxySettings, DnsProxyEvents dnsProxyEvents) {
        this();
        List<String> dNSSearchDomains;
        Objects.requireNonNull(dnsProxySettings);
        setApplicationContext(context);
        if (dnsProxySettings.isDetectSearchDomains() && (dNSSearchDomains = DnsNetworkUtils.getDNSSearchDomains(context)) != null) {
            for (String strSubstring : dNSSearchDomains) {
                strSubstring = strSubstring.startsWith(".") ? strSubstring.substring(1) : strSubstring;
                strSubstring = strSubstring.endsWith(".") ? strSubstring.substring(0, strSubstring.length() - 1) : strSubstring;
                if (!strSubstring.isEmpty()) {
                    dnsProxySettings.getFallbackDomains().add(String.format("*.%s", strSubstring));
                }
            }
        }
        InitResult initResultInit = init(this.nativePtr, dnsProxySettings, new EventsAdapter(dnsProxyEvents));
        if (initResultInit.success) {
            this.state = State.INITIALIZED;
        } else {
            close();
            throw new DnsProxyInitException(initResultInit);
        }
    }

    // Binary entry used by an existing callback.
    public static void f(Class type, LogLevel level, String text, Object[] args) {
        lambda$getLogger$0(type, level, text, args);
    }
}
