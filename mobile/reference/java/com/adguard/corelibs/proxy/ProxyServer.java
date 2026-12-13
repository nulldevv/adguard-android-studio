package com.adguard.corelibs.proxy;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import com.adguard.corelibs.CoreLibs;
import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.network.Protocol;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ProxyServer implements Closeable {
    private static final int NESTED_CONNECTION_FD = Integer.MIN_VALUE;
    private final Context androidContext;
    private final Callbacks callbacks;
    private InetSocketAddress listenAddress;
    private long nativePtr;
    private final Object nativePtrLock = new Object();
    private static final NativeLogger.Facade LOG = NativeLogger.getFacade(ProxyServer.class);
    private static final AtomicBoolean isActive = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.adguard.corelibs.proxy.ProxyServer$1 */
    public static /* synthetic */ class C67101 {
        static final /* synthetic */ int[] $SwitchMap$com$adguard$corelibs$proxy$CertificateEvent$Type;

        static {
            int[] iArr = new int[CertificateEvent.Type.values().length];
            $SwitchMap$com$adguard$corelibs$proxy$CertificateEvent$Type = iArr;
            try {
                iArr[CertificateEvent.Type.EV_CERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adguard$corelibs$proxy$CertificateEvent$Type[CertificateEvent.Type.UNKNOWN_CA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class Callbacks {
        private final ProxyServerListener listener;
        private final ExecutorService listenerExecutor;
        private final long threshold;

        public Callbacks(ExecutorService executorService, ProxyServerListener proxyServerListener) {
            this.listenerExecutor = executorService;
            this.listener = proxyServerListener;
            this.threshold = CoreLibs.getDeveloperModeFlags().contains(CoreLibs.DeveloperModeFlag.CALLBACKS_PROFILING) ? CoreLibs.getCallbacksProfilingThresholdNanos() : -1L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$execute$0(Runnable runnable, String str) {
            long jNanoTime = System.nanoTime();
            runnable.run();
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            if (jNanoTime2 > this.threshold) {
                ProxyServer.LOG.warn("Application-side handler for {} ran for {} ms, threshold {} ms", str, Double.valueOf(jNanoTime2 / 1000000.0d), Double.valueOf(this.threshold / 1000000.0d));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDnsMessage$2(DnsMessageEvent dnsMessageEvent) {
            try {
                ProxyServerListener proxyServerListener = this.listener;
                if (proxyServerListener != null) {
                    proxyServerListener.onDnsMessage(dnsMessageEvent);
                }
            } catch (Throwable th) {
                throw new RuntimeException("Uncaught exception in onDnsMessage handler", th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$submit$1(Callable callable, String str) throws Exception {
            long jNanoTime = System.nanoTime();
            Object objCall = callable.call();
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            if (jNanoTime2 > this.threshold) {
                ProxyServer.LOG.warn("Application-side handler for {} ran for {} ms, threshold {} ms", str, Double.valueOf(jNanoTime2 / 1000000.0d), Double.valueOf(this.threshold / 1000000.0d));
            }
            return objCall;
        }

        public void execute(final Runnable runnable) {
            if (this.threshold > 0) {
                final String name = getClass().getName();
                final String name2 = ProxyServer.class.getName();
                final String strCall = new Callable<String>() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.1
                    @Override // java.util.concurrent.Callable
                    public String call() {
                        int i10 = 0;
                        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                            if (name2.equals(stackTraceElement.getClassName())) {
                                return stackTraceElement.getMethodName();
                            }
                            if (Objects.equals(stackTraceElement.getClassName(), name)) {
                                int i11 = i10 + 1;
                                if (i10 == 1) {
                                    return stackTraceElement.getMethodName();
                                }
                                i10 = i11;
                            }
                        }
                        return "";
                    }
                }.call();
                runnable = new Runnable() { // from class: com.adguard.corelibs.proxy.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24979e.lambda$execute$0(runnable, strCall);
                    }
                };
            }
            this.listenerExecutor.execute(runnable);
        }

        public void onBeforeRequest(final BeforeRequestEvent beforeRequestEvent) {
            execute(new Runnable() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Callbacks.this.listener != null) {
                            Callbacks.this.listener.onBeforeRequest(beforeRequestEvent);
                        }
                    } catch (Throwable th) {
                        ProxyServer.LOG.warn("Uncaught exception in onRequestProcessed handler", th);
                    }
                }
            });
        }

        public void onBrowserApiRequest(final BrowserApiRequestEvent browserApiRequestEvent) {
            execute(new Runnable() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Callbacks.this.listener != null) {
                            Callbacks.this.listener.onBrowserApiRequest(browserApiRequestEvent);
                        }
                    } catch (Throwable th) {
                        throw new RuntimeException("Uncaught exception in onBrowserApiRequest handler", th);
                    }
                }
            });
        }

        public int onCertificate(final CertificateEvent certificateEvent) {
            try {
                return ((CertificateEvent.Action) submit(new Callable<CertificateEvent.Action>() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.7
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.concurrent.Callable
                    public CertificateEvent.Action call() {
                        try {
                            int i10 = C67101.$SwitchMap$com$adguard$corelibs$proxy$CertificateEvent$Type[certificateEvent.type.ordinal()];
                            if (i10 == 1 || i10 == 2) {
                                return Callbacks.this.listener != null ? Callbacks.this.listener.onCertificate(certificateEvent) : CertificateEvent.Action.ADD_EXCEPTION;
                            }
                            return CertificateEvent.Action.IGNORE;
                        } catch (Throwable th) {
                            throw new RuntimeException("Uncaught exception in onCertificate handler", th);
                        }
                    }
                }).get()).getCode();
            } catch (InterruptedException | ExecutionException unused) {
                return CertificateEvent.Action.ADD_EXCEPTION.getCode();
            }
        }

        public void onConnectionClosed(final ConnectionClosedEvent connectionClosedEvent) {
            execute(new Runnable() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Callbacks.this.listener != null) {
                            Callbacks.this.listener.onConnectionClosed(connectionClosedEvent);
                        }
                    } catch (Throwable th) {
                        throw new RuntimeException("Uncaught exception in onConnectionClosed handler", th);
                    }
                }
            });
        }

        public void onCookieModified(final CookieModifiedEvent cookieModifiedEvent) {
            execute(new Runnable() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Callbacks.this.listener != null) {
                            Callbacks.this.listener.onCookieModified(cookieModifiedEvent);
                        }
                    } catch (Throwable th) {
                        throw new RuntimeException("Uncaught exception in onCookieModified handler", th);
                    }
                }
            });
        }

        public void onDnsMessage(final DnsMessageEvent dnsMessageEvent) {
            execute(new Runnable() { // from class: com.adguard.corelibs.proxy.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24977e.lambda$onDnsMessage$2(dnsMessageEvent);
                }
            });
        }

        public void onHtmlElementRemoved(final HtmlElementRemovedEvent htmlElementRemovedEvent) {
            execute(new Runnable() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Callbacks.this.listener != null) {
                            Callbacks.this.listener.onHtmlElementRemoved(htmlElementRemovedEvent);
                        }
                    } catch (Throwable th) {
                        throw new RuntimeException("Uncaught exception in onHtmlElementRemoved handler", th);
                    }
                }
            });
        }

        public void onRequestProcessed(final RequestProcessedEvent requestProcessedEvent) {
            execute(new Runnable() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Callbacks.this.listener != null) {
                            Callbacks.this.listener.onRequestProcessed(requestProcessedEvent);
                        }
                    } catch (Throwable th) {
                        throw new RuntimeException("Uncaught exception in onRequestProcessed handler", th);
                    }
                }
            });
        }

        public void onTlsInfo(final TlsInfoEvent tlsInfoEvent) {
            execute(new Runnable() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Callbacks.this.listener != null) {
                            Callbacks.this.listener.onTlsInfo(tlsInfoEvent);
                        }
                    } catch (Throwable th) {
                        throw new RuntimeException("Uncaught exception in onTlsInfo handler", th);
                    }
                }
            });
        }

        public <T> Future<T> submit(final Callable<T> callable) {
            if (this.threshold > 0) {
                final String name = getClass().getName();
                final String strCall = new Callable<String>() { // from class: com.adguard.corelibs.proxy.ProxyServer.Callbacks.2
                    @Override // java.util.concurrent.Callable
                    public String call() {
                        int i10 = 0;
                        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                            if (Objects.equals(stackTraceElement.getClassName(), name)) {
                                int i11 = i10 + 1;
                                if (i10 == 1) {
                                    return stackTraceElement.getMethodName();
                                }
                                i10 = i11;
                            }
                        }
                        return "";
                    }
                }.call();
                callable = new Callable() { // from class: com.adguard.corelibs.proxy.b
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.f24974e.lambda$submit$1(callable, strCall);
                    }
                };
            }
            return this.listenerExecutor.submit(callable);
        }
    }

    public enum StartStatus {
        OK(0),
        ERROR(1),
        INVALID_CA_CERT_OR_KEY(2);

        private static final Map<Integer, StartStatus> map = new HashMap();
        private final int code;

        static {
            for (StartStatus startStatus : values()) {
                map.put(Integer.valueOf(startStatus.code), startStatus);
            }
        }

        StartStatus(int i10) {
            this.code = i10;
        }

        public static StartStatus getByCode(int i10) {
            StartStatus startStatus = map.get(Integer.valueOf(i10));
            if (startStatus != null) {
                return startStatus;
            }
            throw new IllegalArgumentException("Invalid start status code " + i10);
        }
    }

    public ProxyServer(Context context, int i10, ProxyServerConfig proxyServerConfig, ProxyServerListener proxyServerListener, ExecutorService executorService) throws IOException {
        byte[][] certificates = ProxyUtils.getCertificates();
        if (certificates == null) {
            LOG.error("Failed to read CA store", new Object[0]);
        }
        this.androidContext = context;
        this.callbacks = new Callbacks(executorService, proxyServerListener);
        long jInit = init(i10, proxyServerConfig, certificates);
        this.nativePtr = jInit;
        if (jInit == 0) {
            throw new IOException("Failed to create server instance");
        }
    }

    private native void close(long j10);

    private static native void completeOnNewConnectionWithInfo(long j10, boolean z9, int i10, byte[] bArr, int i11, byte[] bArr2, int i12, int i13, String str, int i14, boolean z10);

    private native int[] getRuntimeProperties(long j10);

    private native void handleDnsMessage(long j10, long j11, short s10, byte[] bArr);

    private long init(int i10, ProxyServerConfig proxyServerConfig, byte[][] bArr) {
        return init0(i10, proxyServerConfig, proxyServerConfig.getFilteringConfig().getFiltersJNI(), bArr);
    }

    private native long init0(int i10, ProxyServerConfig proxyServerConfig, Object[] objArr, byte[][] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onNewConnection, reason: merged with bridge method [inline-methods] */
    public void lambda$onNewConnection0$0(long j10, int i10, byte[] bArr, int i11, int i12) {
        byte[] bArr2;
        try {
            Protocol byCode = Protocol.getByCode(i12);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(InetAddress.getByAddress(bArr), i11);
            int port = 0;
            ConnectionInfo connectionInfoOnNewConnection = this.callbacks.listener.onNewConnection(byCode, inetSocketAddress, i10 < 0 ? new InetSocketAddress(0) : ProxyUtils.getSocketLocalAddress(i10), j10);
            if (connectionInfoOnNewConnection.getDstAddress() != null) {
                byte[] address = connectionInfoOnNewConnection.getDstAddress().getAddress().getAddress();
                port = connectionInfoOnNewConnection.getDstAddress().getPort();
                LOG.debug("New {} proxy connection {}<->{}", byCode, inetSocketAddress, new InetSocketAddress(InetAddress.getByAddress(address), port));
                bArr2 = address;
            } else {
                if (byCode != Protocol.TCP) {
                    throw new IllegalStateException("Original destination is unknown");
                }
                LOG.debug("New proxy connection from {} (HTTP proxy mode)", inetSocketAddress);
                bArr2 = null;
            }
            int i13 = port;
            synchronized (this.nativePtrLock) {
                try {
                    long j11 = this.nativePtr;
                    if (j11 != 0) {
                        completeOnNewConnectionWithInfo(j11, true, i10, connectionInfoOnNewConnection.getSrcAddress().getAddress().getAddress(), connectionInfoOnNewConnection.getSrcAddress().getPort(), bArr2, i13, connectionInfoOnNewConnection.getUid(), connectionInfoOnNewConnection.getAppName(), connectionInfoOnNewConnection.getFilterAction().getCode(), connectionInfoOnNewConnection.isForceDirectConnection());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            LOG.error("Failed to get remote host: ", th2);
            synchronized (this.nativePtrLock) {
                try {
                    long j12 = this.nativePtr;
                    if (j12 != 0) {
                        completeOnNewConnectionWithInfo(j12, false, i10, null, 0, null, 0, 0, null, 0, false);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private void onNewConnection0(final long j10, final int i10, final byte[] bArr, final int i11, final int i12) {
        this.callbacks.execute(new Runnable() { // from class: com.adguard.corelibs.proxy.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f24968e.lambda$onNewConnection0$0(j10, i10, bArr, i11, i12);
            }
        });
    }

    private static native long openProxyFilter0(long j10);

    private native void prepareForReconfig(long j10);

    private native void reconfigFiltering(long j10, FilteringConfig filteringConfig, Object[] objArr, byte[][] bArr);

    private native int start(long j10);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j10;
        isActive.getAndSet(false);
        synchronized (this.nativePtrLock) {
            j10 = this.nativePtr;
            this.nativePtr = 0L;
        }
        if (j10 != 0) {
            close(j10);
        }
    }

    public Context getAndroidContext() {
        return this.androidContext;
    }

    public ProxyServerProperties getRuntimeProperties() {
        int[] runtimeProperties;
        synchronized (this.nativePtrLock) {
            long j10 = this.nativePtr;
            if (j10 == 0) {
                throw new IllegalStateException("Failed to get runtime properties: proxy server is not running");
            }
            runtimeProperties = getRuntimeProperties(j10);
        }
        return new ProxyServerProperties(runtimeProperties[0], runtimeProperties[1]);
    }

    public void handleDnsMessage(long j10, short s10, byte[] bArr) {
        synchronized (this.nativePtrLock) {
            try {
                long j11 = this.nativePtr;
                if (j11 != 0) {
                    handleDnsMessage(j11, j10, s10, bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean initServerFd(int i10, int i11) {
        try {
            ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(i10);
            try {
                if (!prepareServerFd(parcelFileDescriptorFromFd.getFd())) {
                    throw new IOException("Error preparing server fd");
                }
                if (i11 < 0) {
                    i11 = this.listenAddress.getPort();
                }
                Os.bind(parcelFileDescriptorFromFd.getFileDescriptor(), this.listenAddress.getAddress(), i11);
                parcelFileDescriptorFromFd.close();
                return true;
            } catch (Throwable th) {
                if (parcelFileDescriptorFromFd != null) {
                    try {
                        parcelFileDescriptorFromFd.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (ErrnoException | IOException e10) {
            LOG.error("Error configuring server fd", e10);
            return false;
        }
    }

    public ProxyFilter openProxyFilter() {
        ProxyFilter proxyFilter;
        synchronized (this.nativePtrLock) {
            proxyFilter = new ProxyFilter(openProxyFilter0(this.nativePtr));
        }
        return proxyFilter;
    }

    public void prepareForReconfig() {
        synchronized (this.nativePtrLock) {
            try {
                long j10 = this.nativePtr;
                if (j10 != 0) {
                    prepareForReconfig(j10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract boolean prepareServerFd(int i10);

    public abstract boolean protectSocket(int i10);

    public void reconfigFiltering(FilteringConfig filteringConfig) {
        Object[] filtersJNI = filteringConfig.getFiltersJNI();
        byte[][] certificates = ProxyUtils.getCertificates();
        if (certificates == null) {
            LOG.error("Failed to read CA store", new Object[0]);
        }
        synchronized (this.nativePtrLock) {
            try {
                long j10 = this.nativePtr;
                if (j10 != 0) {
                    reconfigFiltering(j10, filteringConfig, filtersJNI, certificates);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public StartStatus start(byte[] bArr, int i10) {
        if (isActive.getAndSet(true)) {
            LOG.error("Already started", new Object[0]);
            return StartStatus.ERROR;
        }
        try {
            this.listenAddress = new InetSocketAddress(InetAddress.getByAddress(bArr), i10);
            int iStart = StartStatus.ERROR.code;
            synchronized (this.nativePtrLock) {
                try {
                    long j10 = this.nativePtr;
                    if (j10 != 0) {
                        iStart = start(j10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return StartStatus.getByCode(iStart);
        } catch (UnknownHostException e10) {
            LOG.error("Invalid listen address: " + e10, new Object[0]);
            return StartStatus.ERROR;
        }
    }
}
