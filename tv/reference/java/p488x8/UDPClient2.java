package p488x8;

import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.security.SecureRandom;

/* JADX INFO: renamed from: x8.b1, reason: use source file name */
/* JADX INFO: compiled from: UDPClient.java */
/* JADX INFO: loaded from: classes3.dex */
public final class UDPClient2 extends Client2 {

    /* JADX INFO: renamed from: d */
    public static SecureRandom f21561d = new SecureRandom();

    /* JADX INFO: renamed from: e */
    public static volatile boolean f21562e = true;

    /* JADX INFO: renamed from: c */
    public boolean f21563c;

    static {
        new Thread(new UDPClient()).start();
    }

    public UDPClient2(long j9) {
        super(DatagramChannel.open(), j9);
        this.f21563c = false;
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m25921k(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, int i9, long j9) throws IOException {
        UDPClient2 uDPClient2 = new UDPClient2(j9);
        try {
            uDPClient2.m25922f(socketAddress);
            uDPClient2.m25924h(socketAddress2);
            uDPClient2.m25926j(bArr);
            return uDPClient2.m25925i(i9);
        } finally {
            uDPClient2.m26008b();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m25922f(SocketAddress socketAddress) throws SocketException {
        if (socketAddress == null || ((socketAddress instanceof InetSocketAddress) && ((InetSocketAddress) socketAddress).getPort() == 0)) {
            m25923g((InetSocketAddress) socketAddress);
            if (this.f21563c) {
                return;
            }
        }
        if (socketAddress != null) {
            ((DatagramChannel) this.f21642b.channel()).socket().bind(socketAddress);
            this.f21563c = true;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m25923g(InetSocketAddress inetSocketAddress) {
        if (f21562e) {
            try {
                Thread.sleep(2L);
            } catch (InterruptedException unused) {
            }
            if (f21562e) {
                return;
            }
        }
        DatagramChannel datagramChannel = (DatagramChannel) this.f21642b.channel();
        for (int i9 = 0; i9 < 1024; i9++) {
            try {
                int iNextInt = f21561d.nextInt(64511) + 1024;
                datagramChannel.socket().bind(inetSocketAddress != null ? new InetSocketAddress(inetSocketAddress.getAddress(), iNextInt) : new InetSocketAddress(iNextInt));
                this.f21563c = true;
                return;
            } catch (SocketException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m25924h(SocketAddress socketAddress) throws IOException {
        if (!this.f21563c) {
            m25922f(null);
        }
        ((DatagramChannel) this.f21642b.channel()).connect(socketAddress);
    }

    /* JADX INFO: renamed from: i */
    public byte[] m25925i(int i9) throws EOFException {
        DatagramChannel datagramChannel = (DatagramChannel) this.f21642b.channel();
        byte[] bArr = new byte[i9];
        this.f21642b.interestOps(1);
        while (!this.f21642b.isReadable()) {
            try {
                Client2.m26006a(this.f21642b, this.f21641a);
            } catch (Throwable th) {
                if (this.f21642b.isValid()) {
                    this.f21642b.interestOps(0);
                }
                throw th;
            }
        }
        if (this.f21642b.isValid()) {
            this.f21642b.interestOps(0);
        }
        long j9 = datagramChannel.read(ByteBuffer.wrap(bArr));
        if (j9 <= 0) {
            throw new EOFException();
        }
        int i10 = (int) j9;
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        Client2.m26007c("UDP read", datagramChannel.socket().getLocalSocketAddress(), datagramChannel.socket().getRemoteSocketAddress(), bArr2);
        return bArr2;
    }

    /* JADX INFO: renamed from: j */
    public void m25926j(byte[] bArr) throws IOException {
        DatagramChannel datagramChannel = (DatagramChannel) this.f21642b.channel();
        Client2.m26007c("UDP write", datagramChannel.socket().getLocalSocketAddress(), datagramChannel.socket().getRemoteSocketAddress(), bArr);
        datagramChannel.write(ByteBuffer.wrap(bArr));
    }
}
