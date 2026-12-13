package p259Z8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import java.io.OutputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.k, reason: use source file name and from toString */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LZ8/k;", "LZ8/r;", "Ljava/io/OutputStream;", "out", "LZ8/t;", "timeout", "<init>", "(Ljava/io/OutputStream;LZ8/t;)V", "LZ8/b;", "source", "", "byteCount", "Le7/E;", "j0", "(LZ8/b;J)V", "flush", "()V", "close", "", "toString", "()Ljava/lang/String;", "e", "Ljava/io/OutputStream;", IntegerTokenConverter.CONVERTER_KEY, "LZ8/t;", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class sink implements Sink {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OutputStream out;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Timeout timeout;

    public sink(OutputStream out, Timeout timeout) {
        Intrinsics3.m34267g(out, "out");
        Intrinsics3.m34267g(timeout, "timeout");
        this.out = out;
        this.timeout = timeout;
    }

    @Override // p259Z8.Sink, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        this.out.close();
    }

    @Override // p259Z8.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // p259Z8.Sink
    /* JADX INFO: renamed from: j0 */
    public void mo14146j0(Buffer source, long byteCount) throws IOException {
        Intrinsics3.m34267g(source, "source");
        Util2.m14101b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            this.timeout.mo14221a();
            Segment2 segment2 = source.head;
            Intrinsics3.m34264d(segment2);
            int iMin = (int) Math.min(byteCount, segment2.limit - segment2.pos);
            this.out.write(segment2.data, segment2.pos, iMin);
            segment2.pos += iMin;
            long j10 = iMin;
            byteCount -= j10;
            source.m14126U0(source.getSize() - j10);
            if (segment2.pos == segment2.limit) {
                source.head = segment2.m14209b();
                SegmentPool.m14214b(segment2);
            }
        }
    }

    public String toString() {
        return "sink(" + this.out + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
