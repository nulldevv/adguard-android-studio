package p548z3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z3.e, reason: use source file name */
/* JADX INFO: compiled from: ProxyOutputStream.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ)\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Lz3/e;", "Ljava/io/FilterOutputStream;", "Ljava/io/OutputStream;", "os", "<init>", "(Ljava/io/OutputStream;)V", "", "idx", "Le7/E;", "write", "(I)V", "", "bts", "([B)V", "st", "end", "([BII)V", "flush", "()V", "close", "n", IntegerTokenConverter.CONVERTER_KEY, "f", "Ljava/io/IOException;", "e", "(Ljava/io/IOException;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class ProxyOutputStream extends FilterOutputStream {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyOutputStream(OutputStream os) {
        super(os);
        Intrinsics3.m34267g(os, "os");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterOutputStream) this).out.close();
        } catch (IOException e10) {
            m40729n(e10);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            ((FilterOutputStream) this).out.flush();
        } catch (IOException e10) {
            m40729n(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo40717i(int n10) {
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final void m40729n(IOException e10) throws IOException {
        Intrinsics3.m34267g(e10, "e");
        throw e10;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int idx) throws IOException {
        try {
            mo40717i(1);
            ((FilterOutputStream) this).out.write(idx);
            m40728f(1);
        } catch (IOException e10) {
            m40729n(e10);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bts) throws IOException {
        int length;
        if (bts != null) {
            try {
                length = bts.length;
            } catch (IOException e10) {
                m40729n(e10);
                return;
            }
        } else {
            length = 0;
        }
        mo40717i(length);
        ((FilterOutputStream) this).out.write(bts);
        m40728f(length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bts, int st, int end) throws IOException {
        try {
            mo40717i(end);
            ((FilterOutputStream) this).out.write(bts, st, end);
            m40728f(end);
        } catch (IOException e10) {
            m40729n(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m40728f(int n10) {
    }
}
