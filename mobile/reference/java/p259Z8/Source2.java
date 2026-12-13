package p259Z8;

import java.io.Closeable;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Z8.s, reason: use source file name */
/* JADX INFO: compiled from: Source.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u001f\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m34209d2 = {"LZ8/s;", "Ljava/io/Closeable;", "Lokio/Closeable;", "LZ8/b;", "sink", "", "byteCount", "t0", "(LZ8/b;J)J", "Le7/E;", "close", "()V", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Source2 extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p259Z8.Sink
    void close();

    /* JADX INFO: renamed from: t0 */
    long mo14156t0(Buffer sink, long byteCount);
}
