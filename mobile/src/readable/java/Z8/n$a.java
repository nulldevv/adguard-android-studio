package Z8;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.p;

/** RealBufferedSource.kt */
@kotlin.Metadata(
    d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011"},
    d2 = {"Z8/n$a", "Ljava/io/InputStream;", "", "read", "()I", "", "data", "offset", "byteCount", "([BII)I", "available", "Le7/E;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"},
    k = 1,
    mv = {1, 9, 0}
)
public final class n$a extends InputStream {
    public final n e;

    public n$a(n value) {
        this.e = value;
    }

    public int available() throws java.io.IOException {
        n value = this.e;
        if (!value.j) {
            return (int)Math.min(value.i.V0(), (long)Integer.MAX_VALUE);
        } else {
            throw new IOException("closed");
        }
    }

    public void close() {
        this.e.close();
    }

    public int read() throws java.io.IOException {
        n value = this.e;
        if (!value.j) {
            if (value.i.V0() == 0L) {
                value = this.e;
                if (value.e.t0(value.i, 8192L) == -1L) {
                    return -1;
                }
            }

            return this.e.i.readByte() & 0xFF;
        } else {
            throw new IOException("closed");
        }
    }

    public int read(byte[] data, int offset, int byteCount) throws java.io.IOException {
        p.g(data, "data");
        if (!this.e.j) {
            a.b(data.length, offset, byteCount);
            if (this.e.i.V0() == 0L) {
                n value = this.e;
                if (value.e.t0(value.i, 8192L) == -1L) {
                    return -1;
                }
            }

            return this.e.i.read(data, offset, byteCount);
        } else {
            throw new IOException("closed");
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.e);
        builder.append(".inputStream()");
        return builder.toString();
    }
}
