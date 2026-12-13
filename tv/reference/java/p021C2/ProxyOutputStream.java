package p021C2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C2.e, reason: use source file name */
/* JADX INFO: compiled from: ProxyOutputStream.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ)\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m19802d2 = {"LC2/e;", "Ljava/io/FilterOutputStream;", "Ljava/io/OutputStream;", "os", "<init>", "(Ljava/io/OutputStream;)V", "", "idx", "Lm6/E;", "write", "(I)V", "", "bts", "([B)V", "st", "end", "([BII)V", "flush", "()V", "close", "n", IntegerTokenConverter.CONVERTER_KEY, "f", "Ljava/io/IOException;", "e", "m", "(Ljava/io/IOException;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class ProxyOutputStream extends FilterOutputStream {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyOutputStream(OutputStream os) {
        super(os);
        Intrinsics.m19859f(os, "os");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterOutputStream) this).out.close();
        } catch (IOException e9) {
            m613m(e9);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            ((FilterOutputStream) this).out.flush();
        } catch (IOException e9) {
            m613m(e9);
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo601i(int n9) {
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public final void m613m(IOException e9) throws IOException {
        Intrinsics.m19859f(e9, "e");
        throw e9;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int idx) throws IOException {
        try {
            mo601i(1);
            ((FilterOutputStream) this).out.write(idx);
            m612f(1);
        } catch (IOException e9) {
            m613m(e9);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bts) throws IOException {
        int length;
        if (bts != null) {
            try {
                length = bts.length;
            } catch (IOException e9) {
                m613m(e9);
                return;
            }
        } else {
            length = 0;
        }
        mo601i(length);
        ((FilterOutputStream) this).out.write(bts);
        m612f(length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bts, int st, int end) throws IOException {
        try {
            mo601i(end);
            ((FilterOutputStream) this).out.write(bts, st, end);
            m612f(end);
        } catch (IOException e9) {
            m613m(e9);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m612f(int n9) {
    }
}
