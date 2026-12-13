package com.adguard.corelibs.tcpip;

import android.net.VpnService;
import android.os.ParcelFileDescriptor;
import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.network.OutboundProxyConfig;
import com.adguard.corelibs.network.Protocol;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class NativeTcpIpStackImpl implements NativeTcpIpStack {
    private static final NativeLogger.Facade LOG = NativeLogger.getFacade(NativeTcpIpStackImpl.class);
    private Callbacks callbacks;
    private long nativePtr;
    private final Object syncRoot = new Object();
    private final ConcurrentHashMap<Long, Integer> raisedConnections = new ConcurrentHashMap<>();

    public class Callbacks {
        private final NativeTcpIpStackListener listener;
        private final ExecutorService listenerExecutor;
        private final VpnService vpnService;

        public Callbacks(NativeTcpIpStackListener nativeTcpIpStackListener, ExecutorService executorService, VpnService vpnService) {
            this.listener = nativeTcpIpStackListener;
            this.listenerExecutor = executorService;
            this.vpnService = vpnService;
        }

        public void onTcpClosed(final long j9) {
            if (NativeTcpIpStackImpl.this.raisedConnections.remove(Long.valueOf(j9)) == null) {
                return;
            }
            this.listenerExecutor.execute(new Runnable() { // from class: com.adguard.corelibs.tcpip.NativeTcpIpStackImpl.Callbacks.2
                @Override // java.lang.Runnable
                public void run() {
                    Callbacks.this.listener.onTcpClosed(j9);
                }
            });
        }

        public void onTcpConnectRequest(final long j9, byte[] bArr, int i9, byte[] bArr2, int i10) {
            try {
                final TcpIpConnectionInfo tcpIpConnectionInfoConstructConnectionInfo = NativeTcpIpStackImpl.this.constructConnectionInfo(Protocol.TCP.getCode(), bArr, i9, bArr2, i10);
                NativeTcpIpStackImpl.this.raisedConnections.put(Long.valueOf(j9), 0);
                this.listenerExecutor.execute(new Runnable() { // from class: com.adguard.corelibs.tcpip.NativeTcpIpStackImpl.Callbacks.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Callbacks callbacks = Callbacks.this;
                        NativeTcpIpStackImpl.this.completeTcpConnectRequest(j9, callbacks.listener.onTcpConnectRequest(j9, tcpIpConnectionInfoConstructConnectionInfo));
                    }
                });
            } catch (IOException unused) {
                NativeTcpIpStackImpl.this.completeTcpConnectRequest(j9, ConnectionRequestResult.REJECT);
            }
        }

        public void onTcpStatistics(final long j9, final long j10, final long j11) {
            if (NativeTcpIpStackImpl.this.raisedConnections.get(Long.valueOf(j9)) == null) {
                return;
            }
            this.listenerExecutor.execute(new Runnable() { // from class: com.adguard.corelibs.tcpip.NativeTcpIpStackImpl.Callbacks.3
                @Override // java.lang.Runnable
                public void run() {
                    Callbacks.this.listener.onTcpStatistics(j9, j10, j11);
                }
            });
        }

        public void onUdpClosed(final long j9) {
            if (NativeTcpIpStackImpl.this.raisedConnections.remove(Long.valueOf(j9)) == null) {
                return;
            }
            this.listenerExecutor.execute(new Runnable() { // from class: com.adguard.corelibs.tcpip.NativeTcpIpStackImpl.Callbacks.5
                @Override // java.lang.Runnable
                public void run() {
                    Callbacks.this.listener.onUdpClosed(j9);
                }
            });
        }

        public void onUdpConnectRequest(final long j9, int i9, byte[] bArr, int i10, byte[] bArr2, int i11) {
            try {
                final TcpIpConnectionInfo tcpIpConnectionInfoConstructConnectionInfo = NativeTcpIpStackImpl.this.constructConnectionInfo(i9, bArr, i10, bArr2, i11);
                NativeTcpIpStackImpl.this.raisedConnections.put(Long.valueOf(j9), 0);
                this.listenerExecutor.execute(new Runnable() { // from class: com.adguard.corelibs.tcpip.NativeTcpIpStackImpl.Callbacks.4
                    @Override // java.lang.Runnable
                    public void run() {
                        Callbacks callbacks = Callbacks.this;
                        NativeTcpIpStackImpl.this.completeUdpConnectRequest(j9, callbacks.listener.onUdpConnectRequest(j9, tcpIpConnectionInfoConstructConnectionInfo));
                    }
                });
            } catch (IOException unused) {
                NativeTcpIpStackImpl.this.completeUdpConnectRequest(j9, ConnectionRequestResult.REJECT);
            }
        }

        public void onUdpStatistics(final long j9, final long j10, final long j11) {
            if (NativeTcpIpStackImpl.this.raisedConnections.get(Long.valueOf(j9)) == null) {
                return;
            }
            this.listenerExecutor.execute(new Runnable() { // from class: com.adguard.corelibs.tcpip.NativeTcpIpStackImpl.Callbacks.6
                @Override // java.lang.Runnable
                public void run() {
                    Callbacks.this.listener.onUdpStatistics(j9, j10, j11);
                }
            });
        }

        public boolean protect(int i9) {
            return this.vpnService.protect(i9);
        }
    }

    public NativeTcpIpStackImpl(ParcelFileDescriptor parcelFileDescriptor, int i9, File file, OutboundProxyConfig outboundProxyConfig, NativeTcpIpStackListener nativeTcpIpStackListener, ExecutorService executorService, VpnService vpnService) {
        this.nativePtr = init(parcelFileDescriptor.getFd(), i9, file != null ? file.getAbsolutePath() : null, outboundProxyConfig);
        this.callbacks = new Callbacks(nativeTcpIpStackListener, executorService, vpnService);
        parcelFileDescriptor.detachFd();
    }

    private void checkOpen() {
        synchronized (this.syncRoot) {
            try {
                if (this.nativePtr == 0) {
                    throw new IllegalStateException("This TCP/IP stack instance is closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private native void close(long j9);

    private static native void completeTcpConnectRequest(long j9, long j10, int i9, byte[] bArr, int i10, boolean z9);

    /* JADX INFO: Access modifiers changed from: private */
    public void completeTcpConnectRequest(long j9, ConnectionRequestResult connectionRequestResult) {
        synchronized (this.syncRoot) {
            try {
                if (this.nativePtr != 0) {
                    completeTcpConnectRequest(this.nativePtr, j9, connectionRequestResult.getResultType().getCode(), connectionRequestResult.getRedirectAddress() != null ? connectionRequestResult.getRedirectAddress().getAddress().getAddress() : new byte[0], connectionRequestResult.getRedirectAddress() != null ? connectionRequestResult.getRedirectAddress().getPort() : 0, connectionRequestResult.isForceDirectConnection());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static native void completeUdpConnectRequest(long j9, long j10, int i9, byte[] bArr, int i10, boolean z9);

    /* JADX INFO: Access modifiers changed from: private */
    public void completeUdpConnectRequest(long j9, ConnectionRequestResult connectionRequestResult) {
        synchronized (this.syncRoot) {
            try {
                if (this.nativePtr != 0) {
                    completeUdpConnectRequest(this.nativePtr, j9, connectionRequestResult.getResultType().getCode(), connectionRequestResult.getRedirectAddress() != null ? connectionRequestResult.getRedirectAddress().getAddress().getAddress() : new byte[0], connectionRequestResult.getRedirectAddress() != null ? connectionRequestResult.getRedirectAddress().getPort() : 0, connectionRequestResult.isForceDirectConnection());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TcpIpConnectionInfo constructConnectionInfo(int i9, byte[] bArr, int i10, byte[] bArr2, int i11) {
        return new TcpIpConnectionInfo(Protocol.getByCode(i9), new InetSocketAddress(InetAddress.getByAddress(bArr), i10), new InetSocketAddress(InetAddress.getByAddress(bArr2), i11));
    }

    private native long getTcpConnectionIdByAddrPort(long j9, byte[] bArr, int i9);

    private native long getUdpConnectionIdByPort(long j9, int i9);

    /* JADX INFO: Access modifiers changed from: private */
    public void handleInterruptedException() {
        stop();
    }

    private native long init(int i9, int i10, String str, OutboundProxyConfig outboundProxyConfig);

    private native void reset(long j9);

    private native void run(long j9);

    /* JADX INFO: Access modifiers changed from: private */
    public void runNative() {
        checkOpen();
        run(this.nativePtr);
    }

    private native void stop(long j9);

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStack, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.syncRoot) {
            try {
                long j9 = this.nativePtr;
                if (j9 != 0) {
                    close(j9);
                    this.nativePtr = 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStack
    public Long getTcpConnectionIdBySocketAddress(InetSocketAddress inetSocketAddress) {
        synchronized (this.syncRoot) {
            try {
                checkOpen();
                if (inetSocketAddress == null) {
                    LOG.error("null address", new Object[0]);
                    return null;
                }
                return Long.valueOf(getTcpConnectionIdByAddrPort(this.nativePtr, inetSocketAddress.getAddress().getAddress(), inetSocketAddress.getPort()));
            } catch (IllegalStateException | NoSuchElementException unused) {
                return null;
            }
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStack
    public Long getUdpConnectionIdBySocketAddress(InetSocketAddress inetSocketAddress) {
        synchronized (this.syncRoot) {
            try {
                checkOpen();
                if (inetSocketAddress == null) {
                    LOG.error("null address", new Object[0]);
                    return null;
                }
                return Long.valueOf(getUdpConnectionIdByPort(this.nativePtr, inetSocketAddress.getPort()));
            } catch (IllegalStateException | NoSuchElementException unused) {
                return null;
            }
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStack
    public void reset() {
        synchronized (this.syncRoot) {
            checkOpen();
            reset(this.nativePtr);
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStack, java.lang.Runnable
    public void run() {
        NativeRunner.run(new NativeRunner.NativeRunnable() { // from class: com.adguard.corelibs.tcpip.NativeTcpIpStackImpl.1
            @Override // com.adguard.corelibs.tcpip.NativeRunner.NativeRunnable
            public void handleInterruptedException() {
                NativeTcpIpStackImpl.this.handleInterruptedException();
            }

            @Override // com.adguard.corelibs.tcpip.NativeRunner.NativeRunnable
            public void runNative() {
                NativeTcpIpStackImpl.this.runNative();
            }
        });
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStack
    public void stop() {
        synchronized (this.syncRoot) {
            checkOpen();
            stop(this.nativePtr);
        }
    }
}
