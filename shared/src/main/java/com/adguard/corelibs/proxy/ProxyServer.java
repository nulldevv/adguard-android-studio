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

public abstract class ProxyServer implements Closeable {
    private static final int NESTED_CONNECTION_FD = Integer.MIN_VALUE;
    private final Context androidContext;
    private final Callbacks callbacks;
    private InetSocketAddress listenAddress;
    private long nativePtr;
    private final Object nativePtrLock = new Object();
    private static final NativeLogger.Facade LOG = NativeLogger.getFacade(ProxyServer.class);
    private static final AtomicBoolean isActive = new AtomicBoolean(false);

    // Entry points for callback objects that are still part of the compiled runtime.
    public static void f(ProxyServer server, long id, int fd, byte[] data, int offset, int size) {
        server.lambda$onNewConnection0$0(id, fd, data, offset, size);
    }

    public static class Callbacks {
        public static void a(Callbacks callbacks, Runnable work, String method) {
            callbacks.lambda$execute$0(work, method);
        }

        public static Object b(Callbacks callbacks, Callable<?> work, String method) throws Exception {
            return callbacks.lambda$submit$1(work, method);
        }

        public static void c(Callbacks callbacks, DnsMessageEvent event) {
            callbacks.lambda$onDnsMessage$2(event);
        }

        private final ProxyServerListener listener;
        private final ExecutorService listenerExecutor;
        private final long threshold;

        public Callbacks(ExecutorService listenerExecutor, ProxyServerListener listener) {
            this.listenerExecutor = listenerExecutor;
            this.listener = listener;
            this.threshold = CoreLibs.getDeveloperModeFlags().contains(CoreLibs.DeveloperModeFlag.CALLBACKS_PROFILING) ? CoreLibs.getCallbacksProfilingThresholdNanos() : -1L;
        }

        public void lambda$execute$0(Runnable runnable, String str) {
            long jNanoTime = System.nanoTime();
            runnable.run();
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            if (jNanoTime2 > this.threshold) {
                ProxyServer.LOG.warn("Application-side handler for {} ran for {} ms, threshold {} ms", str, Double.valueOf(jNanoTime2 / 1000000.0d), Double.valueOf(this.threshold / 1000000.0d));
            }
        }

        public void lambda$onDnsMessage$2(DnsMessageEvent dnsMessageEvent) {
            try {
                ProxyServerListener proxyServerListener = this.listener;
                if (proxyServerListener != null) {
                    proxyServerListener.onDnsMessage(dnsMessageEvent);
                }
            } catch (Throwable th) {
                throw new RuntimeException("Uncaught exception in onDnsMessage handler", th);
            }
        }

        public Object lambda$submit$1(Callable callable, String str) throws Exception {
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
                final String strCall = new Callable<String>() {
                    @Override
                    public String call() {
                        int i = 0;
                        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                            if (name2.equals(stackTraceElement.getClassName())) {
                                return stackTraceElement.getMethodName();
                            }
                            if (Objects.equals(stackTraceElement.getClassName(), name)) {
                                int i2 = i + 1;
                                if (i == 1) {
                                    return stackTraceElement.getMethodName();
                                }
                                i = i2;
                            }
                        }
                        return "";
                    }
                }.call();
                this.listenerExecutor.execute(new Runnable() {
                    @Override
                    public final void run() {
                        Callbacks.this.lambda$execute$0(runnable, strCall);
                    }
                });
                return;
            }
            this.listenerExecutor.execute(runnable);
        }

        public void onBeforeRequest(final BeforeRequestEvent beforeRequestEvent) {
            execute(new Runnable() {
                @Override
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
            execute(new Runnable() {
                @Override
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
                return ((CertificateEvent.Action) submit(new Callable<CertificateEvent.Action>() {
                    @Override
                    public CertificateEvent.Action call() {
                        try {
                            CertificateEvent.Type type = certificateEvent.type;
                            if (type == CertificateEvent.Type.EV_CERT || type == CertificateEvent.Type.UNKNOWN_CA) {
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
            execute(new Runnable() {
                @Override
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
            execute(new Runnable() {
                @Override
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
            execute(new Runnable() {
                @Override
                public final void run() {
                    Callbacks.this.lambda$onDnsMessage$2(dnsMessageEvent);
                }
            });
        }

        public void onHtmlElementRemoved(final HtmlElementRemovedEvent htmlElementRemovedEvent) {
            execute(new Runnable() {
                @Override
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
            execute(new Runnable() {
                @Override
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
            execute(new Runnable() {
                @Override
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
                final String strCall = new Callable<String>() {
                    @Override
                    public String call() {
                        int i = 0;
                        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                            if (Objects.equals(stackTraceElement.getClassName(), name)) {
                                int i2 = i + 1;
                                if (i == 1) {
                                    return stackTraceElement.getMethodName();
                                }
                                i = i2;
                            }
                        }
                        return "";
                    }
                }.call();
                return this.listenerExecutor.submit(new Callable<T>() {
                    @Override
                    public T call() throws Exception {
                        return (T) Callbacks.this.lambda$submit$1(callable, strCall);
                    }
                });
            }
            return this.listenerExecutor.submit(callable);
        }
    }

    public enum StartStatus {
        OK(0),
        ERROR(1),
        INVALID_CA_CERT_OR_KEY(2);

        private static final Map<Integer, StartStatus> map = new HashMap<>();
        private final int code;

        static {
            for (StartStatus startStatus : values()) {
                map.put(Integer.valueOf(startStatus.code), startStatus);
            }
        }

        StartStatus(int i) {
            this.code = i;
        }

        public static StartStatus getByCode(int i) {
            StartStatus startStatus = map.get(Integer.valueOf(i));
            if (startStatus != null) {
                return startStatus;
            }
            throw new IllegalArgumentException("Invalid start status code " + i);
        }
    }

    public ProxyServer(Context context, int i, ProxyServerConfig proxyServerConfig, ProxyServerListener proxyServerListener, ExecutorService executorService) throws IOException {
        byte[][] certificates = ProxyUtils.getCertificates();
        if (certificates == null) {
            LOG.error("Failed to read CA store", new Object[0]);
        }
        this.androidContext = context;
        this.callbacks = new Callbacks(executorService, proxyServerListener);
        long jInit = init(i, proxyServerConfig, certificates);
        this.nativePtr = jInit;
        if (jInit == 0) {
            throw new IOException("Failed to create server instance");
        }
    }

    private native void close(long j);

    private static native void completeOnNewConnectionWithInfo(long j, boolean z, int i, byte[] bArr, int i2, byte[] bArr2, int i3, int i4, String str, int i5, boolean z2);

    private native int[] getRuntimeProperties(long j);

    private native void handleDnsMessage(long j, long j2, short s, byte[] bArr);

    private long init(int i, ProxyServerConfig proxyServerConfig, byte[][] bArr) {
        return init0(i, proxyServerConfig, proxyServerConfig.getFilteringConfig().getFiltersJNI(), bArr);
    }

    private native long init0(int i, ProxyServerConfig proxyServerConfig, Object[] objArr, byte[][] bArr);

    public void lambda$onNewConnection0$0(long j, int i, byte[] bArr, int i2, int i3) {
        byte[] bArr2;
        try {
            Protocol byCode = Protocol.getByCode(i3);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(InetAddress.getByAddress(bArr), i2);
            int port = 0;
            ConnectionInfo connectionInfoOnNewConnection = this.callbacks.listener.onNewConnection(byCode, inetSocketAddress, i < 0 ? new InetSocketAddress(0) : ProxyUtils.getSocketLocalAddress(i), j);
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
            int i4 = port;
            synchronized (this.nativePtrLock) {
                try {
                    long j2 = this.nativePtr;
                    if (j2 != 0) {
                        completeOnNewConnectionWithInfo(j2, true, i, connectionInfoOnNewConnection.getSrcAddress().getAddress().getAddress(), connectionInfoOnNewConnection.getSrcAddress().getPort(), bArr2, i4, connectionInfoOnNewConnection.getUid(), connectionInfoOnNewConnection.getAppName(), connectionInfoOnNewConnection.getFilterAction().getCode(), connectionInfoOnNewConnection.isForceDirectConnection());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            LOG.error("Failed to get remote host: ", th2);
            synchronized (this.nativePtrLock) {
                try {
                    long j3 = this.nativePtr;
                    if (j3 != 0) {
                        completeOnNewConnectionWithInfo(j3, false, i, null, 0, null, 0, 0, null, 0, false);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private void onNewConnection0(final long j, final int i, final byte[] bArr, final int i2, final int i3) {
        this.callbacks.execute(new Runnable() {
            @Override
            public final void run() {
                ProxyServer.this.lambda$onNewConnection0$0(j, i, bArr, i2, i3);
            }
        });
    }

    private static native long openProxyFilter0(long j);

    private native void prepareForReconfig(long j);

    private native void reconfigFiltering(long j, FilteringConfig filteringConfig, Object[] objArr, byte[][] bArr);

    private native int start(long j);

    @Override
    public void close() {
        long j;
        isActive.getAndSet(false);
        synchronized (this.nativePtrLock) {
            j = this.nativePtr;
            this.nativePtr = 0L;
        }
        if (j != 0) {
            close(j);
        }
    }

    public Context getAndroidContext() {
        return this.androidContext;
    }

    public ProxyServerProperties getRuntimeProperties() {
        int[] runtimeProperties;
        synchronized (this.nativePtrLock) {
            long j = this.nativePtr;
            if (j == 0) {
                throw new IllegalStateException("Failed to get runtime properties: proxy server is not running");
            }
            runtimeProperties = getRuntimeProperties(j);
        }
        return new ProxyServerProperties(runtimeProperties[0], runtimeProperties[1]);
    }

    public void handleDnsMessage(long j, short s, byte[] bArr) {
        synchronized (this.nativePtrLock) {
            try {
                long j2 = this.nativePtr;
                if (j2 != 0) {
                    handleDnsMessage(j2, j, s, bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean initServerFd(int i, int i2) {
        try {
            ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(i);
            try {
                if (!prepareServerFd(parcelFileDescriptorFromFd.getFd())) {
                    throw new IOException("Error preparing server fd");
                }
                if (i2 < 0) {
                    i2 = this.listenAddress.getPort();
                }
                Os.bind(parcelFileDescriptorFromFd.getFileDescriptor(), this.listenAddress.getAddress(), i2);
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
        } catch (ErrnoException | IOException e) {
            LOG.error("Error configuring server fd", e);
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
                long j = this.nativePtr;
                if (j != 0) {
                    prepareForReconfig(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract boolean prepareServerFd(int i);

    public abstract boolean protectSocket(int i);

    public void reconfigFiltering(FilteringConfig filteringConfig) {
        Object[] filtersJNI = filteringConfig.getFiltersJNI();
        byte[][] certificates = ProxyUtils.getCertificates();
        if (certificates == null) {
            LOG.error("Failed to read CA store", new Object[0]);
        }
        synchronized (this.nativePtrLock) {
            try {
                long j = this.nativePtr;
                if (j != 0) {
                    reconfigFiltering(j, filteringConfig, filtersJNI, certificates);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public StartStatus start(byte[] bArr, int i) {
        if (isActive.getAndSet(true)) {
            LOG.error("Already started", new Object[0]);
            return StartStatus.ERROR;
        }
        try {
            this.listenAddress = new InetSocketAddress(InetAddress.getByAddress(bArr), i);
            int iStart = StartStatus.ERROR.code;
            synchronized (this.nativePtrLock) {
                try {
                    long j = this.nativePtr;
                    if (j != 0) {
                        iStart = start(j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return StartStatus.getByCode(iStart);
        } catch (UnknownHostException e) {
            LOG.error("Invalid listen address: " + e, new Object[0]);
            return StartStatus.ERROR;
        }
    }
}
