package p375m5;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: m5.x, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadEncryptingStream.java */
/* JADX INFO: loaded from: classes2.dex */
public class StreamingAeadEncryptingStream extends FilterOutputStream {

    /* JADX INFO: renamed from: e */
    public StreamSegmentEncrypter f18538e;

    /* JADX INFO: renamed from: i */
    public int f18539i;

    /* JADX INFO: renamed from: j */
    public ByteBuffer f18540j;

    /* JADX INFO: renamed from: k */
    public ByteBuffer f18541k;

    /* JADX INFO: renamed from: l */
    public boolean f18542l;

    public StreamingAeadEncryptingStream(NonceBasedStreamingAead nonceBasedStreamingAead, OutputStream outputStream, byte[] bArr) throws IOException {
        super(outputStream);
        this.f18538e = nonceBasedStreamingAead.mo21489h(bArr);
        int iMo21487f = nonceBasedStreamingAead.mo21487f();
        this.f18539i = iMo21487f;
        this.f18540j = ByteBuffer.allocate(iMo21487f);
        this.f18541k = ByteBuffer.allocate(nonceBasedStreamingAead.mo21485d());
        this.f18540j.limit(this.f18539i - nonceBasedStreamingAead.mo21484c());
        ByteBuffer byteBufferMo21501c = this.f18538e.mo21501c();
        byte[] bArr2 = new byte[byteBufferMo21501c.remaining()];
        byteBufferMo21501c.get(bArr2);
        ((FilterOutputStream) this).out.write(bArr2);
        this.f18542l = true;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f18542l) {
            try {
                this.f18540j.flip();
                this.f18541k.clear();
                this.f18538e.mo21499a(this.f18540j, true, this.f18541k);
                this.f18541k.flip();
                ((FilterOutputStream) this).out.write(this.f18541k.array(), this.f18541k.position(), this.f18541k.remaining());
                this.f18542l = false;
                super.close();
            } catch (GeneralSecurityException e9) {
                throw new IOException("ptBuffer.remaining():" + this.f18540j.remaining() + " ctBuffer.remaining():" + this.f18541k.remaining(), e9);
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i9) {
        write(new byte[]{(byte) i9});
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i9, int i10) {
        try {
            if (this.f18542l) {
                while (i10 > this.f18540j.remaining()) {
                    int iRemaining = this.f18540j.remaining();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i9, iRemaining);
                    i9 += iRemaining;
                    i10 -= iRemaining;
                    try {
                        this.f18540j.flip();
                        this.f18541k.clear();
                        this.f18538e.mo21500b(this.f18540j, byteBufferWrap, false, this.f18541k);
                        this.f18541k.flip();
                        ((FilterOutputStream) this).out.write(this.f18541k.array(), this.f18541k.position(), this.f18541k.remaining());
                        this.f18540j.clear();
                        this.f18540j.limit(this.f18539i);
                    } catch (GeneralSecurityException e9) {
                        throw new IOException(e9);
                    }
                }
                this.f18540j.put(bArr, i9, i10);
            } else {
                throw new IOException("Trying to write to closed stream");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
