package p259Z8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import java.io.InputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LZ8/f;", "LZ8/s;", "Ljava/io/InputStream;", "input", "LZ8/t;", "timeout", "<init>", "(Ljava/io/InputStream;LZ8/t;)V", "LZ8/b;", "sink", "", "byteCount", "t0", "(LZ8/b;J)J", "Le7/E;", "close", "()V", "", "toString", "()Ljava/lang/String;", "e", "Ljava/io/InputStream;", IntegerTokenConverter.CONVERTER_KEY, "LZ8/t;", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public class source implements Source2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InputStream input;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Timeout timeout;

    public source(InputStream input, Timeout timeout) {
        Intrinsics3.m34267g(input, "input");
        Intrinsics3.m34267g(timeout, "timeout");
        this.input = input;
        this.timeout = timeout;
    }

    @Override // p259Z8.Source2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p259Z8.Sink
    public void close() throws IOException {
        this.input.close();
    }

    @Override // p259Z8.Source2
    /* JADX INFO: renamed from: t0 */
    public long mo14156t0(Buffer sink, long byteCount) throws IOException {
        Intrinsics3.m34267g(sink, "sink");
        if (byteCount == 0) {
            return 0L;
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        try {
            this.timeout.mo14221a();
            Segment2 segment2M14131Y0 = sink.m14131Y0(1);
            int i10 = this.input.read(segment2M14131Y0.data, segment2M14131Y0.limit, (int) Math.min(byteCount, 8192 - segment2M14131Y0.limit));
            if (i10 != -1) {
                segment2M14131Y0.limit += i10;
                long j10 = i10;
                sink.m14126U0(sink.getSize() + j10);
                return j10;
            }
            if (segment2M14131Y0.pos != segment2M14131Y0.limit) {
                return -1L;
            }
            sink.head = segment2M14131Y0.m14209b();
            SegmentPool.m14214b(segment2M14131Y0);
            return -1L;
        } catch (AssertionError e10) {
            if (C2707g.m14186c(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    public String toString() {
        return "source(" + this.input + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
