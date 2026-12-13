package p454q6;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: q6.x, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadEncryptingStream.java */
/* JADX INFO: loaded from: classes3.dex */
public class StreamingAeadEncryptingStream extends FilterOutputStream {

    /* JADX INFO: renamed from: e */
    public StreamSegmentEncrypter f39434e;

    /* JADX INFO: renamed from: i */
    public int f39435i;

    /* JADX INFO: renamed from: j */
    public ByteBuffer f39436j;

    /* JADX INFO: renamed from: k */
    public ByteBuffer f39437k;

    /* JADX INFO: renamed from: l */
    public boolean f39438l;

    public StreamingAeadEncryptingStream(NonceBasedStreamingAead nonceBasedStreamingAead, OutputStream outputStream, byte[] bArr) throws IOException {
        super(outputStream);
        this.f39434e = nonceBasedStreamingAead.mo37494h(bArr);
        int iMo37492f = nonceBasedStreamingAead.mo37492f();
        this.f39435i = iMo37492f;
        this.f39436j = ByteBuffer.allocate(iMo37492f);
        this.f39437k = ByteBuffer.allocate(nonceBasedStreamingAead.mo37490d());
        this.f39436j.limit(this.f39435i - nonceBasedStreamingAead.mo37489c());
        ByteBuffer byteBufferMo37506c = this.f39434e.mo37506c();
        byte[] bArr2 = new byte[byteBufferMo37506c.remaining()];
        byteBufferMo37506c.get(bArr2);
        ((FilterOutputStream) this).out.write(bArr2);
        this.f39438l = true;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f39438l) {
            try {
                this.f39436j.flip();
                this.f39437k.clear();
                this.f39434e.mo37504a(this.f39436j, true, this.f39437k);
                this.f39437k.flip();
                ((FilterOutputStream) this).out.write(this.f39437k.array(), this.f39437k.position(), this.f39437k.remaining());
                this.f39438l = false;
                super.close();
            } catch (GeneralSecurityException e10) {
                throw new IOException("ptBuffer.remaining():" + this.f39436j.remaining() + " ctBuffer.remaining():" + this.f39437k.remaining(), e10);
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) {
        write(new byte[]{(byte) i10});
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i10, int i11) {
        try {
            if (this.f39438l) {
                while (i11 > this.f39436j.remaining()) {
                    int iRemaining = this.f39436j.remaining();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i10, iRemaining);
                    i10 += iRemaining;
                    i11 -= iRemaining;
                    try {
                        this.f39436j.flip();
                        this.f39437k.clear();
                        this.f39434e.mo37505b(this.f39436j, byteBufferWrap, false, this.f39437k);
                        this.f39437k.flip();
                        ((FilterOutputStream) this).out.write(this.f39437k.array(), this.f39437k.position(), this.f39437k.remaining());
                        this.f39436j.clear();
                        this.f39436j.limit(this.f39435i);
                    } catch (GeneralSecurityException e10) {
                        throw new IOException(e10);
                    }
                }
                this.f39436j.put(bArr, i10, i11);
            } else {
                throw new IOException("Trying to write to closed stream");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
