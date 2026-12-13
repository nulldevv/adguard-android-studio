package p501u9;

import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.security.SecureRandom;

/* JADX INFO: renamed from: u9.b1, reason: use source file name */
/* JADX INFO: compiled from: UDPClient.java */
/* JADX INFO: loaded from: classes3.dex */
public final class UDPClient2 extends Client2 {

    /* JADX INFO: renamed from: d */
    public static SecureRandom f40469d = new SecureRandom();

    /* JADX INFO: renamed from: e */
    public static volatile boolean f40470e = true;

    /* JADX INFO: renamed from: c */
    public boolean f40471c;

    static {
        new Thread(new UDPClient()).start();
    }

    public UDPClient2(long j10) {
        super(DatagramChannel.open(), j10);
        this.f40471c = false;
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m38609k(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, int i10, long j10) throws IOException {
        UDPClient2 uDPClient2 = new UDPClient2(j10);
        try {
            uDPClient2.m38610f(socketAddress);
            uDPClient2.m38612h(socketAddress2);
            uDPClient2.m38614j(bArr);
            return uDPClient2.m38613i(i10);
        } finally {
            uDPClient2.m38696b();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m38610f(SocketAddress socketAddress) throws SocketException {
        if (socketAddress == null || ((socketAddress instanceof InetSocketAddress) && ((InetSocketAddress) socketAddress).getPort() == 0)) {
            m38611g((InetSocketAddress) socketAddress);
            if (this.f40471c) {
                return;
            }
        }
        if (socketAddress != null) {
            ((DatagramChannel) this.f40550b.channel()).socket().bind(socketAddress);
            this.f40471c = true;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m38611g(InetSocketAddress inetSocketAddress) {
        if (f40470e) {
            try {
                Thread.sleep(2L);
            } catch (InterruptedException unused) {
            }
            if (f40470e) {
                return;
            }
        }
        DatagramChannel datagramChannel = (DatagramChannel) this.f40550b.channel();
        for (int i10 = 0; i10 < 1024; i10++) {
            try {
                int iNextInt = f40469d.nextInt(64511) + 1024;
                datagramChannel.socket().bind(inetSocketAddress != null ? new InetSocketAddress(inetSocketAddress.getAddress(), iNextInt) : new InetSocketAddress(iNextInt));
                this.f40471c = true;
                return;
            } catch (SocketException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m38612h(SocketAddress socketAddress) throws IOException {
        if (!this.f40471c) {
            m38610f(null);
        }
        ((DatagramChannel) this.f40550b.channel()).connect(socketAddress);
    }

    /* JADX INFO: renamed from: i */
    public byte[] m38613i(int i10) throws EOFException {
        DatagramChannel datagramChannel = (DatagramChannel) this.f40550b.channel();
        byte[] bArr = new byte[i10];
        this.f40550b.interestOps(1);
        while (!this.f40550b.isReadable()) {
            try {
                Client2.m38694a(this.f40550b, this.f40549a);
            } catch (Throwable th) {
                if (this.f40550b.isValid()) {
                    this.f40550b.interestOps(0);
                }
                throw th;
            }
        }
        if (this.f40550b.isValid()) {
            this.f40550b.interestOps(0);
        }
        long j10 = datagramChannel.read(ByteBuffer.wrap(bArr));
        if (j10 <= 0) {
            throw new EOFException();
        }
        int i11 = (int) j10;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        Client2.m38695c("UDP read", datagramChannel.socket().getLocalSocketAddress(), datagramChannel.socket().getRemoteSocketAddress(), bArr2);
        return bArr2;
    }

    /* JADX INFO: renamed from: j */
    public void m38614j(byte[] bArr) throws IOException {
        DatagramChannel datagramChannel = (DatagramChannel) this.f40550b.channel();
        Client2.m38695c("UDP write", datagramChannel.socket().getLocalSocketAddress(), datagramChannel.socket().getRemoteSocketAddress(), bArr);
        datagramChannel.write(ByteBuffer.wrap(bArr));
    }
}
