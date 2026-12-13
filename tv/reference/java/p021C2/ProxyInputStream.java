package p021C2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C2.d, reason: use source file name */
/* JADX INFO: compiled from: ProxyInputStream.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0007\u0010\u000bJ)\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u001f\u0010\u0019J\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b \u0010\u0019J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!H\u0004¢\u0006\u0004\b#\u0010$¨\u0006%"}, m19802d2 = {"LC2/d;", "Ljava/io/FilterInputStream;", "Ljava/io/InputStream;", "ins", "<init>", "(Ljava/io/InputStream;)V", "", "read", "()I", "", "bts", "([B)I", "off", "len", "([BII)I", "", "ln", "skip", "(J)J", "available", "Lm6/E;", "close", "()V", "readlimit", "mark", "(I)V", "reset", "", "markSupported", "()Z", "n", IntegerTokenConverter.CONVERTER_KEY, "f", "Ljava/io/IOException;", "e", "m", "(Ljava/io/IOException;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class ProxyInputStream extends FilterInputStream {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyInputStream(InputStream ins) {
        super(ins);
        Intrinsics.m19859f(ins, "ins");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        try {
            return super.available();
        } catch (IOException e9) {
            m611m(e9);
            return 0;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterInputStream) this).in.close();
        } catch (IOException e9) {
            m611m(e9);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo599f(int n9);

    /* JADX INFO: renamed from: m */
    public final void m611m(IOException e9) throws IOException {
        Intrinsics.m19859f(e9, "e");
        throw e9;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int readlimit) {
        ((FilterInputStream) this).in.mark(readlimit);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i9 = 1;
        try {
            m610i(1);
            int i10 = ((FilterInputStream) this).in.read();
            if (i10 == -1) {
                i9 = -1;
            }
            mo599f(i9);
            return i10;
        } catch (IOException e9) {
            m611m(e9);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e9) {
            m611m(e9);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long ln) throws IOException {
        try {
            return ((FilterInputStream) this).in.skip(ln);
        } catch (IOException e9) {
            m611m(e9);
            return 0L;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bts) throws IOException {
        int length;
        if (bts != null) {
            try {
                length = bts.length;
            } catch (IOException e9) {
                m611m(e9);
                return -1;
            }
        } else {
            length = 0;
        }
        m610i(length);
        int i9 = ((FilterInputStream) this).in.read(bts);
        mo599f(i9);
        return i9;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bts, int off, int len) throws IOException {
        try {
            m610i(len);
            int i9 = ((FilterInputStream) this).in.read(bts, off, len);
            mo599f(i9);
            return i9;
        } catch (IOException e9) {
            m611m(e9);
            return -1;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m610i(int n9) {
    }
}
