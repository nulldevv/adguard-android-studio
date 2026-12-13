package p548z3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z3.d, reason: use source file name */
/* JADX INFO: compiled from: ProxyInputStream.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0007\u0010\u000bJ)\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u001f\u0010\u0019J\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b \u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!H\u0004¢\u0006\u0004\b\u001e\u0010#¨\u0006$"}, m34209d2 = {"Lz3/d;", "Ljava/io/FilterInputStream;", "Ljava/io/InputStream;", "ins", "<init>", "(Ljava/io/InputStream;)V", "", "read", "()I", "", "bts", "([B)I", "off", "len", "([BII)I", "", "ln", "skip", "(J)J", "available", "Le7/E;", "close", "()V", "readlimit", "mark", "(I)V", "reset", "", "markSupported", "()Z", "n", IntegerTokenConverter.CONVERTER_KEY, "f", "Ljava/io/IOException;", "e", "(Ljava/io/IOException;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ProxyInputStream extends FilterInputStream {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyInputStream(InputStream ins) {
        super(ins);
        Intrinsics3.m34267g(ins, "ins");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        try {
            return super.available();
        } catch (IOException e10) {
            m40727n(e10);
            return 0;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterInputStream) this).in.close();
        } catch (IOException e10) {
            m40727n(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo40715f(int n10);

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int readlimit) {
        ((FilterInputStream) this).in.mark(readlimit);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    /* JADX INFO: renamed from: n */
    public final void m40727n(IOException e10) throws IOException {
        Intrinsics3.m34267g(e10, "e");
        throw e10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10 = 1;
        try {
            m40726i(1);
            int i11 = ((FilterInputStream) this).in.read();
            if (i11 == -1) {
                i10 = -1;
            }
            mo40715f(i10);
            return i11;
        } catch (IOException e10) {
            m40727n(e10);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e10) {
            m40727n(e10);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long ln) throws IOException {
        try {
            return ((FilterInputStream) this).in.skip(ln);
        } catch (IOException e10) {
            m40727n(e10);
            return 0L;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bts) throws IOException {
        int length;
        if (bts != null) {
            try {
                length = bts.length;
            } catch (IOException e10) {
                m40727n(e10);
                return -1;
            }
        } else {
            length = 0;
        }
        m40726i(length);
        int i10 = ((FilterInputStream) this).in.read(bts);
        mo40715f(i10);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bts, int off, int len) throws IOException {
        try {
            m40726i(len);
            int i10 = ((FilterInputStream) this).in.read(bts, off, len);
            mo40715f(i10);
            return i10;
        } catch (IOException e10) {
            m40727n(e10);
            return -1;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m40726i(int n10) {
    }
}
