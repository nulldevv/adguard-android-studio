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
import p457q9.MessageFormatter;

/* JADX INFO: loaded from: classes2.dex */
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
            } catch (Exception e10) {
                throw new RuntimeException("Failed to initialize X509 stuff", e10);
            }
        }

        private static void logHandlerException(Exception exc) {
            log.error("Unexpected exception in event handler: ", exc);
        }

        public String onCertificateVerification(CertificateVerificationEvent certificateVerificationEvent) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add((X509Certificate) this.certificateFactory.generateCertificate(new ByteArrayInputStream(certificateVerificationEvent.getCertificate())));
                Iterator<byte[]> it = certificateVerificationEvent.getChain().iterator();
                while (it.hasNext()) {
                    arrayList.add((X509Certificate) this.certificateFactory.generateCertificate(new ByteArrayInputStream(it.next())));
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.trustManager.checkServerTrusted((X509Certificate[]) arrayList.toArray(new X509Certificate[0]), "UNKNOWN");
                log.debug("Certificate verification took {}ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return null;
            } catch (Exception e10) {
                return e10.toString();
            }
        }

        public void onRequestProcessed(DnsRequestProcessedEvent dnsRequestProcessedEvent) {
            try {
                DnsProxyEvents dnsProxyEvents = this.userEvents;
                if (dnsProxyEvents != null) {
                    dnsProxyEvents.onRequestProcessed(dnsRequestProcessedEvent);
                }
            } catch (Exception e10) {
                logHandlerException(e10);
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

        public static LogLevel translate(int i10) {
            if (i10 < 0 || i10 >= values().length) {
                throw new IllegalArgumentException("nativeLogLevel out of range");
            }
            return values()[i10];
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
        void log(int i10, String str);
    }

    public enum ReapplyOption {
        SETTINGS(1),
        FILTERS(2);

        public final int code;

        ReapplyOption(int i10) {
            this.code = i10;
        }

        public static int encode(EnumSet<ReapplyOption> enumSet) {
            Iterator<ReapplyOption> it = enumSet.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                i10 |= it.next().code;
            }
            return i10;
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

    private native void deinit(long j10);

    private native void delete(long j10);

    private native FilteringLogAction filteringLogActionFromEvent(long j10, DnsRequestProcessedEvent dnsRequestProcessedEvent);

    private native String generateRuleFromTemplate(long j10, FilteringLogAction.RuleTemplate ruleTemplate, DnsRequestProcessedEvent dnsRequestProcessedEvent, int i10);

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

    private native DnsProxySettings getDefaultSettings(long j10);

    public static Logger getLogger(final Class<?> cls) {
        return new Logger() { // from class: com.adguard.dnslibs.proxy.a
            @Override // com.adguard.dnslibs.proxy.DnsProxy.Logger
            public final void log(DnsProxy.LogLevel logLevel, String str, Object[] objArr) {
                DnsProxy.lambda$getLogger$0(cls, logLevel, str, objArr);
            }
        };
    }

    private native DnsProxySettings getSettings(long j10);

    private native byte[] handleMessage(long j10, byte[] bArr, DnsMessageInfo dnsMessageInfo);

    private native void handleMessageAsync(long j10, byte[] bArr, DnsMessageInfo dnsMessageInfo, Consumer<byte[]> consumer);

    private native InitResult init(long j10, DnsProxySettings dnsProxySettings, EventsAdapter eventsAdapter);

    public static native boolean isValidRule(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getLogger$0(Class cls, LogLevel logLevel, String str, Object[] objArr) {
        log(logLevel.ordinal(), cls.getSimpleName() + MessageFormatter.m37660a(str, objArr).m37658a());
    }

    private static void load() {
        System.loadLibrary(LIBNAME);
    }

    private static native void log(int i10, String str);

    private native InitResult reapplySettings(long j10, DnsProxySettings dnsProxySettings, int i10);

    private static native void setApplicationContext(Context context);

    private static native void setLogLevel(int i10);

    public static void setLogLevel(LogLevel logLevel) {
        setLogLevel(logLevel.ordinal());
    }

    public static native void setLoggingCallback(LoggingCallback loggingCallback);

    public static void testUpstream(UpstreamSettings upstreamSettings, long j10, boolean z9, boolean z10) {
        DnsProxy dnsProxy = new DnsProxy();
        try {
            String strTestUpstreamNative = testUpstreamNative(dnsProxy.nativePtr, upstreamSettings, j10, z9, new EventsAdapter(null), z10);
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

    private static native String testUpstreamNative(long j10, Object obj, long j11, boolean z9, Object obj2, boolean z10);

    public static native String version();

    @Override // java.io.Closeable, java.lang.AutoCloseable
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
        long j10 = this.nativePtr;
        Objects.requireNonNull(dnsRequestProcessedEvent);
        return filteringLogActionFromEvent(j10, dnsRequestProcessedEvent);
    }

    public String generateRuleWithOptions(FilteringLogAction.RuleTemplate ruleTemplate, DnsRequestProcessedEvent dnsRequestProcessedEvent, EnumSet<FilteringLogAction.Option> enumSet) {
        Iterator<FilteringLogAction.Option> it = enumSet.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 |= it.next().value;
        }
        long j10 = this.nativePtr;
        Objects.requireNonNull(ruleTemplate);
        Objects.requireNonNull(dnsRequestProcessedEvent);
        return generateRuleFromTemplate(j10, ruleTemplate, dnsRequestProcessedEvent, i10);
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
        List<String> dNSSearchDomains;
        this();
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
}
