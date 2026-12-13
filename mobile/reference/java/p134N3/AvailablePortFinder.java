package p134N3;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.ServerSocket;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p528x3.CloseableExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N3.a, reason: use source file name */
/* JADX INFO: compiled from: AvailablePortFinder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LN3/a;", "", "<init>", "()V", "", "b", "()I", "port", "", "a", "(I)Z", "fromPort", "c", "(I)I", "LC3/n;", "LC3/n;", "log", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "currentMinPort", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AvailablePortFinder {

    /* JADX INFO: renamed from: a */
    public static final AvailablePortFinder f7368a = new AvailablePortFinder();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 log = LoggerFactory.f756a.m1215b(Reflection.m34216b(AvailablePortFinder.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final AtomicInteger currentMinPort = new AtomicInteger(1100);

    /* JADX INFO: renamed from: a */
    public final boolean m8531a(int port) throws Throwable {
        ServerSocket serverSocket;
        if (port < currentMinPort.get() || port > 49151) {
            throw new IllegalArgumentException(("Invalid start currentMinPort: " + port).toString());
        }
        DatagramSocket datagramSocket = null;
        try {
            serverSocket = new ServerSocket(port);
            try {
                serverSocket.setReuseAddress(true);
                DatagramSocket datagramSocket2 = new DatagramSocket(port);
                try {
                    datagramSocket2.setReuseAddress(true);
                    datagramSocket2.close();
                    CloseableExtensions.m39813a(serverSocket);
                    return true;
                } catch (IOException unused) {
                    datagramSocket = datagramSocket2;
                    if (datagramSocket != null) {
                        datagramSocket.close();
                    }
                    if (serverSocket == null) {
                        return false;
                    }
                    CloseableExtensions.m39813a(serverSocket);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    datagramSocket = datagramSocket2;
                    if (datagramSocket != null) {
                        datagramSocket.close();
                    }
                    if (serverSocket != null) {
                        CloseableExtensions.m39813a(serverSocket);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused3) {
            serverSocket = null;
        } catch (Throwable th3) {
            th = th3;
            serverSocket = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m8532b() {
        int iM8533c;
        AtomicInteger atomicInteger = currentMinPort;
        iM8533c = m8533c(atomicInteger.get());
        atomicInteger.set(iM8533c + 1);
        return iM8533c;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized int m8533c(int fromPort) {
        int i10;
        if (fromPort < currentMinPort.get() || fromPort > 49151) {
            throw new IllegalArgumentException(("From port number not in valid range: " + fromPort).toString());
        }
        i10 = fromPort;
        while (i10 < 49152) {
            if (m8531a(i10)) {
                log.info("getNextAvailable(" + fromPort + ") -> " + i10);
            } else {
                i10++;
            }
        }
        throw new NoSuchElementException("Could not find an available port above " + fromPort);
        return i10;
    }
}
