package h8;

import java.io.InputStream;
import kotlin.jvm.internal.p;

/** Buffer.kt */
@kotlin.Metadata(
    d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011"},
    d2 = {"h8/b$b", "Ljava/io/InputStream;", "", "read", "()I", "", "sink", "offset", "byteCount", "([BII)I", "available", "Lm6/E;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b$b extends InputStream {
    public final b e;

    public b$b(b value) {
        this.e = value;
    }

    public int available() {
        return (int)Math.min(this.e.Q0(), (long)Integer.MAX_VALUE);
    }

    public void close() {
    }

    public int read() {
        int number;
        if (this.e.Q0() > 0L) {
            number = this.e.readByte() & 255;
        } else {
            number = -1;
        }

        return number;
    }

    public int read(byte[] sink, int offset, int byteCount) {
        p.f(sink, "sink");
        return this.e.read(sink, offset, byteCount);
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.e);
        builder.append(".inputStream()");
        return builder.toString();
    }
}
