package p443p6;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import javax.annotation.concurrent.GuardedBy;
import p282b6.PrimitiveSet;
import p282b6.StreamingAead;

/* JADX INFO: renamed from: p6.c, reason: use source file name */
/* JADX INFO: compiled from: InputStreamDecrypter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class InputStreamDecrypter extends InputStream {

    /* JADX INFO: renamed from: e */
    @GuardedBy("this")
    public boolean f39136e = false;

    /* JADX INFO: renamed from: i */
    @GuardedBy("this")
    public InputStream f39137i = null;

    /* JADX INFO: renamed from: j */
    @GuardedBy("this")
    public InputStream f39138j;

    /* JADX INFO: renamed from: k */
    public PrimitiveSet<StreamingAead> f39139k;

    /* JADX INFO: renamed from: l */
    public byte[] f39140l;

    public InputStreamDecrypter(PrimitiveSet<StreamingAead> primitiveSet, InputStream inputStream, byte[] bArr) {
        this.f39139k = primitiveSet;
        if (inputStream.markSupported()) {
            this.f39138j = inputStream;
        } else {
            this.f39138j = new BufferedInputStream(inputStream);
        }
        this.f39138j.mark(Integer.MAX_VALUE);
        this.f39140l = (byte[]) bArr.clone();
    }

    @Override // java.io.InputStream
    @GuardedBy("this")
    public synchronized int available() {
        InputStream inputStream = this.f39137i;
        if (inputStream == null) {
            return 0;
        }
        return inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    @GuardedBy("this")
    public synchronized void close() {
        this.f39138j.close();
    }

    @GuardedBy("this")
    /* JADX INFO: renamed from: f */
    public final void m37288f() {
        this.f39138j.mark(0);
    }

    @GuardedBy("this")
    /* JADX INFO: renamed from: i */
    public final void m37289i() throws IOException {
        this.f39138j.reset();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    @GuardedBy("this")
    public synchronized int read() {
        byte[] bArr = new byte[1];
        if (read(bArr) != 1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    @GuardedBy("this")
    public synchronized int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    @GuardedBy("this")
    public synchronized int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = this.f39137i;
        if (inputStream != null) {
            return inputStream.read(bArr, i10, i11);
        }
        if (!this.f39136e) {
            this.f39136e = true;
            Iterator<PrimitiveSet.c<StreamingAead>> it = this.f39139k.m15638h().iterator();
            while (it.hasNext()) {
                try {
                    try {
                        InputStream inputStreamMo15675b = it.next().m15651g().mo15675b(this.f39138j, this.f39140l);
                        int i12 = inputStreamMo15675b.read(bArr, i10, i11);
                        if (i12 != 0) {
                            this.f39137i = inputStreamMo15675b;
                            m37288f();
                            return i12;
                        }
                        throw new IOException("Could not read bytes from the ciphertext stream");
                    } catch (GeneralSecurityException unused) {
                        m37289i();
                    }
                } catch (IOException unused2) {
                    m37289i();
                }
            }
            throw new IOException("No matching key found for the ciphertext in the stream.");
        }
        throw new IOException("No matching key found for the ciphertext in the stream.");
    }
}
