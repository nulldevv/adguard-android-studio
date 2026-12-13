package p365l5;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import javax.annotation.concurrent.GuardedBy;
import p212X4.PrimitiveSet;
import p212X4.StreamingAead;

/* JADX INFO: renamed from: l5.c, reason: use source file name */
/* JADX INFO: compiled from: InputStreamDecrypter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class InputStreamDecrypter extends InputStream {

    /* JADX INFO: renamed from: e */
    @GuardedBy("this")
    public boolean f17544e = false;

    /* JADX INFO: renamed from: i */
    @GuardedBy("this")
    public InputStream f17545i = null;

    /* JADX INFO: renamed from: j */
    @GuardedBy("this")
    public InputStream f17546j;

    /* JADX INFO: renamed from: k */
    public PrimitiveSet<StreamingAead> f17547k;

    /* JADX INFO: renamed from: l */
    public byte[] f17548l;

    public InputStreamDecrypter(PrimitiveSet<StreamingAead> primitiveSet, InputStream inputStream, byte[] bArr) {
        this.f17547k = primitiveSet;
        if (inputStream.markSupported()) {
            this.f17546j = inputStream;
        } else {
            this.f17546j = new BufferedInputStream(inputStream);
        }
        this.f17546j.mark(Integer.MAX_VALUE);
        this.f17548l = (byte[]) bArr.clone();
    }

    @Override // java.io.InputStream
    @GuardedBy("this")
    public synchronized int available() {
        InputStream inputStream = this.f17545i;
        if (inputStream == null) {
            return 0;
        }
        return inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    @GuardedBy("this")
    public synchronized void close() {
        this.f17546j.close();
    }

    @GuardedBy("this")
    /* JADX INFO: renamed from: f */
    public final void m20026f() {
        this.f17546j.mark(0);
    }

    @GuardedBy("this")
    /* JADX INFO: renamed from: i */
    public final void m20027i() throws IOException {
        this.f17546j.reset();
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
    public synchronized int read(byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        InputStream inputStream = this.f17545i;
        if (inputStream != null) {
            return inputStream.read(bArr, i9, i10);
        }
        if (!this.f17544e) {
            this.f17544e = true;
            Iterator<PrimitiveSet.c<StreamingAead>> it = this.f17547k.m7630h().iterator();
            while (it.hasNext()) {
                try {
                    try {
                        InputStream inputStreamMo7667b = it.next().m7643g().mo7667b(this.f17546j, this.f17548l);
                        int i11 = inputStreamMo7667b.read(bArr, i9, i10);
                        if (i11 != 0) {
                            this.f17545i = inputStreamMo7667b;
                            m20026f();
                            return i11;
                        }
                        throw new IOException("Could not read bytes from the ciphertext stream");
                    } catch (GeneralSecurityException unused) {
                        m20027i();
                    }
                } catch (IOException unused2) {
                    m20027i();
                }
            }
            throw new IOException("No matching key found for the ciphertext in the stream.");
        }
        throw new IOException("No matching key found for the ciphertext in the stream.");
    }
}
