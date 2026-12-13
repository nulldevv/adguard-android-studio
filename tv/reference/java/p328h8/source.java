package p328h8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import java.io.InputStream;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"Lh8/f;", "Lh8/s;", "Ljava/io/InputStream;", "input", "Lh8/t;", "timeout", "<init>", "(Ljava/io/InputStream;Lh8/t;)V", "Lh8/b;", "sink", "", "byteCount", "J0", "(Lh8/b;J)J", "Lm6/E;", "close", "()V", "", "toString", "()Ljava/lang/String;", "e", "Ljava/io/InputStream;", IntegerTokenConverter.CONVERTER_KEY, "Lh8/t;", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
public class source implements Source2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InputStream input;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Timeout timeout;

    public source(InputStream input, Timeout timeout) {
        Intrinsics.m19859f(input, "input");
        Intrinsics.m19859f(timeout, "timeout");
        this.input = input;
        this.timeout = timeout;
    }

    @Override // p328h8.Source2
    /* JADX INFO: renamed from: J0 */
    public long mo15400J0(Buffer sink, long byteCount) throws IOException {
        Intrinsics.m19859f(sink, "sink");
        if (byteCount == 0) {
            return 0L;
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        try {
            this.timeout.mo15501a();
            Segment2 segment2M15412T0 = sink.m15412T0(1);
            int i9 = this.input.read(segment2M15412T0.data, segment2M15412T0.limit, (int) Math.min(byteCount, 8192 - segment2M15412T0.limit));
            if (i9 != -1) {
                segment2M15412T0.limit += i9;
                long j9 = i9;
                sink.m15406P0(sink.getSize() + j9);
                return j9;
            }
            if (segment2M15412T0.pos != segment2M15412T0.limit) {
                return -1L;
            }
            sink.head = segment2M15412T0.m15489b();
            SegmentPool.m15494b(segment2M15412T0);
            return -1L;
        } catch (AssertionError e9) {
            if (C5556g.m15466c(e9)) {
                throw new IOException(e9);
            }
            throw e9;
        }
    }

    @Override // p328h8.Source2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p328h8.Sink
    public void close() throws IOException {
        this.input.close();
    }

    public String toString() {
        return "source(" + this.input + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
