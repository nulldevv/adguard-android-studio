package p391k9;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import p380j9.Validate;

/* JADX INFO: renamed from: k9.a, reason: use source file name */
/* JADX INFO: compiled from: ConstrainableInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ConstrainableInputStream extends BufferedInputStream {

    /* JADX INFO: renamed from: e */
    public final boolean f36696e;

    /* JADX INFO: renamed from: i */
    public final int f36697i;

    /* JADX INFO: renamed from: j */
    public long f36698j;

    /* JADX INFO: renamed from: k */
    public long f36699k;

    /* JADX INFO: renamed from: l */
    public int f36700l;

    /* JADX INFO: renamed from: m */
    public boolean f36701m;

    public ConstrainableInputStream(InputStream inputStream, int i10, int i11) {
        super(inputStream, i10);
        this.f36699k = 0L;
        Validate.m33214d(i11 >= 0);
        this.f36697i = i11;
        this.f36700l = i11;
        this.f36696e = i11 != 0;
        this.f36698j = System.nanoTime();
    }

    /* JADX INFO: renamed from: p */
    public static ConstrainableInputStream m34184p(InputStream inputStream, int i10, int i11) {
        return inputStream instanceof ConstrainableInputStream ? (ConstrainableInputStream) inputStream : new ConstrainableInputStream(inputStream, i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m34185f() {
        return this.f36699k != 0 && System.nanoTime() - this.f36698j > this.f36699k;
    }

    /* JADX INFO: renamed from: i */
    public ByteBuffer m34186i(int i10) throws IOException {
        Validate.m33215e(i10 >= 0, "maxSize must be 0 (unlimited) or larger");
        boolean z9 = i10 > 0;
        int i11 = 32768;
        if (z9 && i10 < 32768) {
            i11 = i10;
        }
        byte[] bArr = new byte[i11];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i11);
        while (true) {
            int i12 = read(bArr);
            if (i12 == -1) {
                break;
            }
            if (z9) {
                if (i12 >= i10) {
                    byteArrayOutputStream.write(bArr, 0, i10);
                    break;
                }
                i10 -= i12;
            }
            byteArrayOutputStream.write(bArr, 0, i12);
        }
        return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: renamed from: n */
    public ConstrainableInputStream m34187n(long j10, long j11) {
        this.f36698j = j10;
        this.f36699k = j11 * 1000000;
        return this;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        if (this.f36701m || (this.f36696e && this.f36700l <= 0)) {
            return -1;
        }
        if (Thread.interrupted()) {
            this.f36701m = true;
            return -1;
        }
        if (m34185f()) {
            throw new SocketTimeoutException("Read timeout");
        }
        if (this.f36696e && i11 > (i12 = this.f36700l)) {
            i11 = i12;
        }
        try {
            int i13 = super.read(bArr, i10, i11);
            this.f36700l -= i13;
            return i13;
        } catch (SocketTimeoutException unused) {
            return 0;
        }
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        this.f36700l = this.f36697i - ((BufferedInputStream) this).markpos;
    }
}
