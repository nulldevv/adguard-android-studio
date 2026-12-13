package p454q6;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: renamed from: q6.w, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadDecryptingStream.java */
/* JADX INFO: loaded from: classes3.dex */
public class StreamingAeadDecryptingStream extends FilterInputStream {

    /* JADX INFO: renamed from: e */
    public final ByteBuffer f39422e;

    /* JADX INFO: renamed from: i */
    public final ByteBuffer f39423i;

    /* JADX INFO: renamed from: j */
    public final int f39424j;

    /* JADX INFO: renamed from: k */
    public boolean f39425k;

    /* JADX INFO: renamed from: l */
    public boolean f39426l;

    /* JADX INFO: renamed from: m */
    public boolean f39427m;

    /* JADX INFO: renamed from: n */
    public boolean f39428n;

    /* JADX INFO: renamed from: o */
    public final byte[] f39429o;

    /* JADX INFO: renamed from: p */
    public int f39430p;

    /* JADX INFO: renamed from: q */
    public final StreamSegmentDecrypter f39431q;

    /* JADX INFO: renamed from: r */
    public final int f39432r;

    /* JADX INFO: renamed from: s */
    public final int f39433s;

    public StreamingAeadDecryptingStream(NonceBasedStreamingAead nonceBasedStreamingAead, InputStream inputStream, byte[] bArr) {
        super(inputStream);
        this.f39431q = nonceBasedStreamingAead.mo37493g();
        this.f39424j = nonceBasedStreamingAead.mo37491e();
        this.f39429o = Arrays.copyOf(bArr, bArr.length);
        int iMo37490d = nonceBasedStreamingAead.mo37490d();
        this.f39432r = iMo37490d;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iMo37490d + 1);
        this.f39422e = byteBufferAllocate;
        byteBufferAllocate.limit(0);
        this.f39433s = iMo37490d - nonceBasedStreamingAead.mo37489c();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(nonceBasedStreamingAead.mo37492f() + 16);
        this.f39423i = byteBufferAllocate2;
        byteBufferAllocate2.limit(0);
        this.f39425k = false;
        this.f39426l = false;
        this.f39427m = false;
        this.f39430p = 0;
        this.f39428n = false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return this.f39423i.remaining();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        super.close();
    }

    /* JADX INFO: renamed from: f */
    public final void m37569f() throws IOException {
        byte b10;
        while (!this.f39426l && this.f39422e.remaining() > 0) {
            int i10 = ((FilterInputStream) this).in.read(this.f39422e.array(), this.f39422e.position(), this.f39422e.remaining());
            if (i10 > 0) {
                ByteBuffer byteBuffer = this.f39422e;
                byteBuffer.position(byteBuffer.position() + i10);
            } else if (i10 == -1) {
                this.f39426l = true;
            } else if (i10 == 0) {
                throw new IOException("Could not read bytes from the ciphertext stream");
            }
        }
        if (this.f39426l) {
            b10 = 0;
        } else {
            ByteBuffer byteBuffer2 = this.f39422e;
            b10 = byteBuffer2.get(byteBuffer2.position() - 1);
            ByteBuffer byteBuffer3 = this.f39422e;
            byteBuffer3.position(byteBuffer3.position() - 1);
        }
        this.f39422e.flip();
        this.f39423i.clear();
        try {
            this.f39431q.mo37503b(this.f39422e, this.f39430p, this.f39426l, this.f39423i);
            this.f39430p++;
            this.f39423i.flip();
            this.f39422e.clear();
            if (this.f39426l) {
                return;
            }
            this.f39422e.clear();
            this.f39422e.limit(this.f39432r + 1);
            this.f39422e.put(b10);
        } catch (GeneralSecurityException e10) {
            m37571n();
            throw new IOException(e10.getMessage() + "\n" + toString() + "\nsegmentNr:" + this.f39430p + " endOfCiphertext:" + this.f39426l, e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m37570i() throws IOException {
        if (this.f39425k) {
            m37571n();
            throw new IOException("Decryption failed.");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f39424j);
        while (byteBufferAllocate.remaining() > 0) {
            int i10 = ((FilterInputStream) this).in.read(byteBufferAllocate.array(), byteBufferAllocate.position(), byteBufferAllocate.remaining());
            if (i10 == -1) {
                m37571n();
                throw new IOException("Ciphertext is too short");
            }
            if (i10 == 0) {
                throw new IOException("Could not read bytes from the ciphertext stream");
            }
            byteBufferAllocate.position(byteBufferAllocate.position() + i10);
        }
        byteBufferAllocate.flip();
        try {
            this.f39431q.mo37502a(byteBufferAllocate, this.f39429o);
            this.f39425k = true;
        } catch (GeneralSecurityException e10) {
            throw new IOException(e10);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final void m37571n() {
        this.f39428n = true;
        this.f39423i.limit(0);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int i10 = read(bArr, 0, 1);
        if (i10 == 1) {
            return bArr[0] & 255;
        }
        if (i10 == -1) {
            return i10;
        }
        throw new IOException("Reading failed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) {
        int i10;
        long j11 = this.f39432r;
        if (j10 <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j11, j10);
        byte[] bArr = new byte[iMin];
        long j12 = j10;
        while (j12 > 0 && (i10 = read(bArr, 0, (int) Math.min(iMin, j12))) > 0) {
            j12 -= (long) i10;
        }
        return j10 - j12;
    }

    public synchronized String toString() {
        return "StreamingAeadDecryptingStream\nsegmentNr:" + this.f39430p + "\nciphertextSegmentSize:" + this.f39432r + "\nheaderRead:" + this.f39425k + "\nendOfCiphertext:" + this.f39426l + "\nendOfPlaintext:" + this.f39427m + "\ndecryptionErrorOccured:" + this.f39428n + "\nciphertextSgement position:" + this.f39422e.position() + " limit:" + this.f39422e.limit() + "\nplaintextSegment position:" + this.f39423i.position() + " limit:" + this.f39423i.limit();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        try {
            if (!this.f39428n) {
                if (!this.f39425k) {
                    m37570i();
                    this.f39422e.clear();
                    this.f39422e.limit(this.f39433s + 1);
                }
                if (this.f39427m) {
                    return -1;
                }
                int i12 = 0;
                while (i12 < i11) {
                    if (this.f39423i.remaining() == 0) {
                        if (this.f39426l) {
                            this.f39427m = true;
                            break;
                        }
                        m37569f();
                    }
                    int iMin = Math.min(this.f39423i.remaining(), i11 - i12);
                    this.f39423i.get(bArr, i12 + i10, iMin);
                    i12 += iMin;
                }
                if (i12 == 0 && this.f39427m) {
                    return -1;
                }
                return i12;
            }
            throw new IOException("Decryption failed.");
        } catch (Throwable th) {
            throw th;
        }
    }
}
