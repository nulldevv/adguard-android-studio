package Z8;

import java.io.Closeable;

/** Source.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u001f\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&\u00a2\u0006\u0004\b\n\u0010\u000b\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\f\u00c0\u0006\u0001"},
    d2 = {"LZ8/s;", "Ljava/io/Closeable;", "Lokio/Closeable;", "LZ8/b;", "sink", "", "byteCount", "t0", "(LZ8/b;J)J", "Le7/E;", "close", "()V", "okio"},
    k = 1,
    mv = {1, 9, 0}
)
public interface s extends Closeable {
    void close();

    long t0(b sink, long byteCount);
}
