package h8;

import java.io.Closeable;
import java.io.Flushable;

/** Sink.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H&\u00a2\u0006\u0004\b\f\u0010\u000b\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\r\u00c0\u0006\u0001"},
    d2 = {"Lh8/r;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "Lh8/b;", "source", "", "byteCount", "Lm6/E;", "k0", "(Lh8/b;J)V", "flush", "()V", "close", "okio"},
    k = 1,
    mv = {1, 9, 0}
)
public interface r extends Closeable, Flushable {
    void close();

    void flush();

    void k0(b source, long byteCount);
}
