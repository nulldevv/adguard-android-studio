package p375m5;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: renamed from: m5.w, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadDecryptingStream.java */
/* JADX INFO: loaded from: classes2.dex */
public class StreamingAeadDecryptingStream extends FilterInputStream {

    /* JADX INFO: renamed from: e */
    public final ByteBuffer f18526e;

    /* JADX INFO: renamed from: i */
    public final ByteBuffer f18527i;

    /* JADX INFO: renamed from: j */
    public final int f18528j;

    /* JADX INFO: renamed from: k */
    public boolean f18529k;

    /* JADX INFO: renamed from: l */
    public boolean f18530l;

    /* JADX INFO: renamed from: m */
    public boolean f18531m;

    /* JADX INFO: renamed from: n */
    public boolean f18532n;

    /* JADX INFO: renamed from: o */
    public final byte[] f18533o;

    /* JADX INFO: renamed from: p */
    public int f18534p;

    /* JADX INFO: renamed from: q */
    public final StreamSegmentDecrypter f18535q;

    /* JADX INFO: renamed from: r */
    public final int f18536r;

    /* JADX INFO: renamed from: s */
    public final int f18537s;

    public StreamingAeadDecryptingStream(NonceBasedStreamingAead nonceBasedStreamingAead, InputStream inputStream, byte[] bArr) {
        super(inputStream);
        this.f18535q = nonceBasedStreamingAead.mo21488g();
        this.f18528j = nonceBasedStreamingAead.mo21486e();
        this.f18533o = Arrays.copyOf(bArr, bArr.length);
        int iMo21485d = nonceBasedStreamingAead.mo21485d();
        this.f18536r = iMo21485d;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iMo21485d + 1);
        this.f18526e = byteBufferAllocate;
        byteBufferAllocate.limit(0);
        this.f18537s = iMo21485d - nonceBasedStreamingAead.mo21484c();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(nonceBasedStreamingAead.mo21487f() + 16);
        this.f18527i = byteBufferAllocate2;
        byteBufferAllocate2.limit(0);
        this.f18529k = false;
        this.f18530l = false;
        this.f18531m = false;
        this.f18534p = 0;
        this.f18532n = false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return this.f18527i.remaining();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        super.close();
    }

    /* JADX INFO: renamed from: f */
    public final void m21564f() throws IOException {
        byte b9;
        while (!this.f18530l && this.f18526e.remaining() > 0) {
            int i9 = ((FilterInputStream) this).in.read(this.f18526e.array(), this.f18526e.position(), this.f18526e.remaining());
            if (i9 > 0) {
                ByteBuffer byteBuffer = this.f18526e;
                byteBuffer.position(byteBuffer.position() + i9);
            } else if (i9 == -1) {
                this.f18530l = true;
            } else if (i9 == 0) {
                throw new IOException("Could not read bytes from the ciphertext stream");
            }
        }
        if (this.f18530l) {
            b9 = 0;
        } else {
            ByteBuffer byteBuffer2 = this.f18526e;
            b9 = byteBuffer2.get(byteBuffer2.position() - 1);
            ByteBuffer byteBuffer3 = this.f18526e;
            byteBuffer3.position(byteBuffer3.position() - 1);
        }
        this.f18526e.flip();
        this.f18527i.clear();
        try {
            this.f18535q.mo21498b(this.f18526e, this.f18534p, this.f18530l, this.f18527i);
            this.f18534p++;
            this.f18527i.flip();
            this.f18526e.clear();
            if (this.f18530l) {
                return;
            }
            this.f18526e.clear();
            this.f18526e.limit(this.f18536r + 1);
            this.f18526e.put(b9);
        } catch (GeneralSecurityException e9) {
            m21566m();
            throw new IOException(e9.getMessage() + "\n" + toString() + "\nsegmentNr:" + this.f18534p + " endOfCiphertext:" + this.f18530l, e9);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m21565i() throws IOException {
        if (this.f18529k) {
            m21566m();
            throw new IOException("Decryption failed.");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f18528j);
        while (byteBufferAllocate.remaining() > 0) {
            int i9 = ((FilterInputStream) this).in.read(byteBufferAllocate.array(), byteBufferAllocate.position(), byteBufferAllocate.remaining());
            if (i9 == -1) {
                m21566m();
                throw new IOException("Ciphertext is too short");
            }
            if (i9 == 0) {
                throw new IOException("Could not read bytes from the ciphertext stream");
            }
            byteBufferAllocate.position(byteBufferAllocate.position() + i9);
        }
        byteBufferAllocate.flip();
        try {
            this.f18535q.mo21497a(byteBufferAllocate, this.f18533o);
            this.f18529k = true;
        } catch (GeneralSecurityException e9) {
            throw new IOException(e9);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m21566m() {
        this.f18532n = true;
        this.f18527i.limit(0);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i9) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int i9 = read(bArr, 0, 1);
        if (i9 == 1) {
            return bArr[0] & 255;
        }
        if (i9 == -1) {
            return i9;
        }
        throw new IOException("Reading failed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j9) {
        int i9;
        long j10 = this.f18536r;
        if (j9 <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j10, j9);
        byte[] bArr = new byte[iMin];
        long j11 = j9;
        while (j11 > 0 && (i9 = read(bArr, 0, (int) Math.min(iMin, j11))) > 0) {
            j11 -= (long) i9;
        }
        return j9 - j11;
    }

    public synchronized String toString() {
        return "StreamingAeadDecryptingStream\nsegmentNr:" + this.f18534p + "\nciphertextSegmentSize:" + this.f18536r + "\nheaderRead:" + this.f18529k + "\nendOfCiphertext:" + this.f18530l + "\nendOfPlaintext:" + this.f18531m + "\ndecryptionErrorOccured:" + this.f18532n + "\nciphertextSgement position:" + this.f18526e.position() + " limit:" + this.f18526e.limit() + "\nplaintextSegment position:" + this.f18527i.position() + " limit:" + this.f18527i.limit();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i9, int i10) {
        try {
            if (!this.f18532n) {
                if (!this.f18529k) {
                    m21565i();
                    this.f18526e.clear();
                    this.f18526e.limit(this.f18537s + 1);
                }
                if (this.f18531m) {
                    return -1;
                }
                int i11 = 0;
                while (i11 < i10) {
                    if (this.f18527i.remaining() == 0) {
                        if (this.f18530l) {
                            this.f18531m = true;
                            break;
                        }
                        m21564f();
                    }
                    int iMin = Math.min(this.f18527i.remaining(), i10 - i11);
                    this.f18527i.get(bArr, i11 + i9, iMin);
                    i11 += iMin;
                }
                if (i11 == 0 && this.f18531m) {
                    return -1;
                }
                return i11;
            }
            throw new IOException("Decryption failed.");
        } catch (Throwable th) {
            throw th;
        }
    }
}
