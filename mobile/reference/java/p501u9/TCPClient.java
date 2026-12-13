package p501u9;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

/* JADX INFO: renamed from: u9.O0, reason: use source file name */
/* JADX INFO: compiled from: TCPClient.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TCPClient extends Client2 {
    public TCPClient(long j10) {
        super(SocketChannel.open(), j10);
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m38559i(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, long j10) throws IOException {
        TCPClient tCPClient = new TCPClient(j10);
        if (socketAddress != null) {
            try {
                tCPClient.m38561e(socketAddress);
            } finally {
                tCPClient.m38696b();
            }
        }
        tCPClient.m38562f(socketAddress2);
        tCPClient.m38564h(bArr);
        return tCPClient.m38563g();
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m38560d(int i10) {
        SocketChannel socketChannel = (SocketChannel) this.f40550b.channel();
        byte[] bArr = new byte[i10];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.f40550b.interestOps(1);
        int i11 = 0;
        while (i11 < i10) {
            try {
                if (this.f40550b.isReadable()) {
                    long j10 = socketChannel.read(byteBufferWrap);
                    if (j10 < 0) {
                        throw new EOFException();
                    }
                    i11 += (int) j10;
                    if (i11 < i10 && System.currentTimeMillis() > this.f40549a) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    Client2.m38694a(this.f40550b, this.f40549a);
                }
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
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public void m38561e(SocketAddress socketAddress) throws IOException {
        ((SocketChannel) this.f40550b.channel()).socket().bind(socketAddress);
    }

    /* JADX INFO: renamed from: f */
    public void m38562f(SocketAddress socketAddress) {
        SocketChannel socketChannel = (SocketChannel) this.f40550b.channel();
        if (socketChannel.connect(socketAddress)) {
            return;
        }
        this.f40550b.interestOps(8);
        while (true) {
            try {
                if (socketChannel.finishConnect()) {
                    break;
                } else if (!this.f40550b.isConnectable()) {
                    Client2.m38694a(this.f40550b, this.f40549a);
                }
            } finally {
                if (this.f40550b.isValid()) {
                    this.f40550b.interestOps(0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public byte[] m38563g() {
        byte[] bArrM38560d = m38560d(2);
        byte[] bArrM38560d2 = m38560d(((bArrM38560d[0] & 255) << 8) + (bArrM38560d[1] & 255));
        SocketChannel socketChannel = (SocketChannel) this.f40550b.channel();
        Client2.m38695c("TCP read", socketChannel.socket().getLocalSocketAddress(), socketChannel.socket().getRemoteSocketAddress(), bArrM38560d2);
        return bArrM38560d2;
    }

    /* JADX INFO: renamed from: h */
    public void m38564h(byte[] bArr) {
        SocketChannel socketChannel = (SocketChannel) this.f40550b.channel();
        Client2.m38695c("TCP write", socketChannel.socket().getLocalSocketAddress(), socketChannel.socket().getRemoteSocketAddress(), bArr);
        ByteBuffer[] byteBufferArr = {ByteBuffer.wrap(new byte[]{(byte) (bArr.length >>> 8), (byte) (bArr.length & 255)}), ByteBuffer.wrap(bArr)};
        this.f40550b.interestOps(4);
        int i10 = 0;
        while (i10 < bArr.length + 2) {
            try {
                if (this.f40550b.isWritable()) {
                    long jWrite = socketChannel.write(byteBufferArr);
                    if (jWrite < 0) {
                        throw new EOFException();
                    }
                    i10 += (int) jWrite;
                    if (i10 < bArr.length + 2 && System.currentTimeMillis() > this.f40549a) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    Client2.m38694a(this.f40550b, this.f40549a);
                }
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
    }
}
