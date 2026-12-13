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

        public Callbacks(NativeTcpIpStackListener listener, ExecutorService listenerExecutor, VpnService vpnService) {
            this.listener = listener;
            this.listenerExecutor = listenerExecutor;
            this.vpnService = vpnService;
        }

        public void onTcpClosed(final long j) {
            if (NativeTcpIpStackImpl.this.raisedConnections.remove(Long.valueOf(j)) == null) {
                return;
            }
            this.listenerExecutor.execute(new Runnable() {
                @Override
                public void run() {
                    Callbacks.this.listener.onTcpClosed(j);
                }
            });
        }

        public void onTcpConnectRequest(final long j, byte[] bArr, int i, byte[] bArr2, int i2) {
            try {
                final TcpIpConnectionInfo tcpIpConnectionInfoConstructConnectionInfo = NativeTcpIpStackImpl.this.constructConnectionInfo(Protocol.TCP.getCode(), bArr, i, bArr2, i2);
                NativeTcpIpStackImpl.this.raisedConnections.put(Long.valueOf(j), 0);
                this.listenerExecutor.execute(new Runnable() {
                    @Override
                    public void run() {
                        Callbacks callbacks = Callbacks.this;
                        NativeTcpIpStackImpl.this.completeTcpConnectRequest(j, callbacks.listener.onTcpConnectRequest(j, tcpIpConnectionInfoConstructConnectionInfo));
                    }
                });
            } catch (IOException unused) {
                NativeTcpIpStackImpl.this.completeTcpConnectRequest(j, ConnectionRequestResult.REJECT);
            }
        }

        public void onTcpStatistics(final long j, final long j2, final long j3) {
            if (NativeTcpIpStackImpl.this.raisedConnections.get(Long.valueOf(j)) == null) {
                return;
            }
            this.listenerExecutor.execute(new Runnable() {
                @Override
                public void run() {
                    Callbacks.this.listener.onTcpStatistics(j, j2, j3);
                }
            });
        }

        public void onUdpClosed(final long j) {
            if (NativeTcpIpStackImpl.this.raisedConnections.remove(Long.valueOf(j)) == null) {
                return;
            }
            this.listenerExecutor.execute(new Runnable() {
                @Override
                public void run() {
                    Callbacks.this.listener.onUdpClosed(j);
                }
            });
        }

        public void onUdpConnectRequest(final long j, int i, byte[] bArr, int i2, byte[] bArr2, int i3) {
            try {
                final TcpIpConnectionInfo tcpIpConnectionInfoConstructConnectionInfo = NativeTcpIpStackImpl.this.constructConnectionInfo(i, bArr, i2, bArr2, i3);
                NativeTcpIpStackImpl.this.raisedConnections.put(Long.valueOf(j), 0);
                this.listenerExecutor.execute(new Runnable() {
                    @Override
                    public void run() {
                        Callbacks callbacks = Callbacks.this;
                        NativeTcpIpStackImpl.this.completeUdpConnectRequest(j, callbacks.listener.onUdpConnectRequest(j, tcpIpConnectionInfoConstructConnectionInfo));
                    }
                });
            } catch (IOException unused) {
                NativeTcpIpStackImpl.this.completeUdpConnectRequest(j, ConnectionRequestResult.REJECT);
            }
        }

        public void onUdpStatistics(final long j, final long j2, final long j3) {
            if (NativeTcpIpStackImpl.this.raisedConnections.get(Long.valueOf(j)) == null) {
                return;
            }
            this.listenerExecutor.execute(new Runnable() {
                @Override
                public void run() {
                    Callbacks.this.listener.onUdpStatistics(j, j2, j3);
                }
            });
        }

        public boolean protect(int i) {
            return this.vpnService.protect(i);
        }
    }

    public NativeTcpIpStackImpl(ParcelFileDescriptor parcelFileDescriptor, int i, File file, OutboundProxyConfig outboundProxyConfig, NativeTcpIpStackListener nativeTcpIpStackListener, ExecutorService executorService, VpnService vpnService) {
        this.nativePtr = init(parcelFileDescriptor.getFd(), i, file != null ? file.getAbsolutePath() : null, outboundProxyConfig);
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

    private native void close(long j);

    private static native void completeTcpConnectRequest(long j, long j2, int i, byte[] bArr, int i2, boolean z);

    public void completeTcpConnectRequest(long j, ConnectionRequestResult connectionRequestResult) {
        synchronized (this.syncRoot) {
            try {
                if (this.nativePtr != 0) {
                    completeTcpConnectRequest(this.nativePtr, j, connectionRequestResult.getResultType().getCode(), connectionRequestResult.getRedirectAddress() != null ? connectionRequestResult.getRedirectAddress().getAddress().getAddress() : new byte[0], connectionRequestResult.getRedirectAddress() != null ? connectionRequestResult.getRedirectAddress().getPort() : 0, connectionRequestResult.isForceDirectConnection());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static native void completeUdpConnectRequest(long j, long j2, int i, byte[] bArr, int i2, boolean z);

    public void completeUdpConnectRequest(long j, ConnectionRequestResult connectionRequestResult) {
        synchronized (this.syncRoot) {
            try {
                if (this.nativePtr != 0) {
                    completeUdpConnectRequest(this.nativePtr, j, connectionRequestResult.getResultType().getCode(), connectionRequestResult.getRedirectAddress() != null ? connectionRequestResult.getRedirectAddress().getAddress().getAddress() : new byte[0], connectionRequestResult.getRedirectAddress() != null ? connectionRequestResult.getRedirectAddress().getPort() : 0, connectionRequestResult.isForceDirectConnection());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public TcpIpConnectionInfo constructConnectionInfo(int i, byte[] bArr, int i2, byte[] bArr2, int i3) throws java.net.UnknownHostException {
        return new TcpIpConnectionInfo(Protocol.getByCode(i), new InetSocketAddress(InetAddress.getByAddress(bArr), i2), new InetSocketAddress(InetAddress.getByAddress(bArr2), i3));
    }

    private native long getTcpConnectionIdByAddrPort(long j, byte[] bArr, int i);

    private native long getUdpConnectionIdByPort(long j, int i);

    public void handleInterruptedException() {
        stop();
    }

    private native long init(int i, int i2, String str, OutboundProxyConfig outboundProxyConfig);

    private native void reset(long j);

    private native void run(long j);

    public void runNative() {
        checkOpen();
        run(this.nativePtr);
    }

    private native void stop(long j);

    @Override
    public void close() {
        synchronized (this.syncRoot) {
            try {
                long j = this.nativePtr;
                if (j != 0) {
                    close(j);
                    this.nativePtr = 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override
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

    @Override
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

    @Override
    public void reset() {
        synchronized (this.syncRoot) {
            checkOpen();
            reset(this.nativePtr);
        }
    }

    @Override
    public void run() {
        NativeRunner.run(new NativeRunner.NativeRunnable() {
            @Override
            public void handleInterruptedException() {
                NativeTcpIpStackImpl.this.handleInterruptedException();
            }

            @Override
            public void runNative() {
                NativeTcpIpStackImpl.this.runNative();
            }
        });
    }

    @Override
    public void stop() {
        synchronized (this.syncRoot) {
            checkOpen();
            stop(this.nativePtr);
        }
    }
}
