package p488x8;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

/* JADX INFO: renamed from: x8.O0, reason: use source file name */
/* JADX INFO: compiled from: TCPClient.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TCPClient extends Client2 {
    public TCPClient(long j9) {
        super(SocketChannel.open(), j9);
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m25871i(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, long j9) throws IOException {
        TCPClient tCPClient = new TCPClient(j9);
        if (socketAddress != null) {
            try {
                tCPClient.m25873e(socketAddress);
            } finally {
                tCPClient.m26008b();
            }
        }
        tCPClient.m25874f(socketAddress2);
        tCPClient.m25876h(bArr);
        return tCPClient.m25875g();
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m25872d(int i9) {
        SocketChannel socketChannel = (SocketChannel) this.f21642b.channel();
        byte[] bArr = new byte[i9];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.f21642b.interestOps(1);
        int i10 = 0;
        while (i10 < i9) {
            try {
                if (this.f21642b.isReadable()) {
                    long j9 = socketChannel.read(byteBufferWrap);
                    if (j9 < 0) {
                        throw new EOFException();
                    }
                    i10 += (int) j9;
                    if (i10 < i9 && System.currentTimeMillis() > this.f21641a) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    Client2.m26006a(this.f21642b, this.f21641a);
                }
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
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public void m25873e(SocketAddress socketAddress) throws IOException {
        ((SocketChannel) this.f21642b.channel()).socket().bind(socketAddress);
    }

    /* JADX INFO: renamed from: f */
    public void m25874f(SocketAddress socketAddress) {
        SocketChannel socketChannel = (SocketChannel) this.f21642b.channel();
        if (socketChannel.connect(socketAddress)) {
            return;
        }
        this.f21642b.interestOps(8);
        while (true) {
            try {
                if (socketChannel.finishConnect()) {
                    break;
                } else if (!this.f21642b.isConnectable()) {
                    Client2.m26006a(this.f21642b, this.f21641a);
                }
            } finally {
                if (this.f21642b.isValid()) {
                    this.f21642b.interestOps(0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public byte[] m25875g() {
        byte[] bArrM25872d = m25872d(2);
        byte[] bArrM25872d2 = m25872d(((bArrM25872d[0] & 255) << 8) + (bArrM25872d[1] & 255));
        SocketChannel socketChannel = (SocketChannel) this.f21642b.channel();
        Client2.m26007c("TCP read", socketChannel.socket().getLocalSocketAddress(), socketChannel.socket().getRemoteSocketAddress(), bArrM25872d2);
        return bArrM25872d2;
    }

    /* JADX INFO: renamed from: h */
    public void m25876h(byte[] bArr) {
        SocketChannel socketChannel = (SocketChannel) this.f21642b.channel();
        Client2.m26007c("TCP write", socketChannel.socket().getLocalSocketAddress(), socketChannel.socket().getRemoteSocketAddress(), bArr);
        ByteBuffer[] byteBufferArr = {ByteBuffer.wrap(new byte[]{(byte) (bArr.length >>> 8), (byte) (bArr.length & 255)}), ByteBuffer.wrap(bArr)};
        this.f21642b.interestOps(4);
        int i9 = 0;
        while (i9 < bArr.length + 2) {
            try {
                if (this.f21642b.isWritable()) {
                    long jWrite = socketChannel.write(byteBufferArr);
                    if (jWrite < 0) {
                        throw new EOFException();
                    }
                    i9 += (int) jWrite;
                    if (i9 < bArr.length + 2 && System.currentTimeMillis() > this.f21641a) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    Client2.m26006a(this.f21642b, this.f21641a);
                }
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
    }
}
