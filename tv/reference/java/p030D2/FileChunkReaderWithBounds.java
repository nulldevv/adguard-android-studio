package p030D2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import p021C2.C0163c;
import p376m6.Tuples;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D2.b, reason: use source file name */
/* JADX INFO: compiled from: FileChunkReaderWithBounds.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001d¨\u0006!"}, m19802d2 = {"LD2/b;", "LD2/a;", "", "upperBoundOfReading", "lowerBoundOfReading", "LC2/c;", Action.FILE_ATTRIBUTE, "<init>", "(JJLC2/c;)V", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "h", "upperBound", "lowerBound", "j", "(JJ)V", "", "f", "()Z", "byteLength", "", "g", "(J)[B", "bytesLength", "Lm6/n;", "e", "(J)Lm6/n;", DateTokenConverter.CONVERTER_KEY, "J", "fileSizeWithBounds", "bytesReadFromUpperToLowerBoundsAccumulator", "bytesReadFromLowerToUpperBoundsAccumulator", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class FileChunkReaderWithBounds extends C0204a {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long upperBoundOfReading;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long lowerBoundOfReading;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long fileSizeWithBounds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long bytesReadFromUpperToLowerBoundsAccumulator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long bytesReadFromLowerToUpperBoundsAccumulator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileChunkReaderWithBounds(long j9, long j10, C0163c file) {
        super(file);
        Intrinsics.m19859f(file, "file");
        m765j(j9, j10);
    }

    /* JADX INFO: renamed from: e */
    public final Tuples<Long, Long> m760e(long bytesLength) {
        long j9 = this.fileSizeWithBounds;
        if (bytesLength > j9) {
            return new Tuples<>(Long.valueOf(this.upperBoundOfReading), Long.valueOf(this.fileSizeWithBounds));
        }
        long j10 = this.lowerBoundOfReading - bytesLength;
        long j11 = this.bytesReadFromLowerToUpperBoundsAccumulator;
        long j12 = j10 - j11;
        long j13 = this.upperBoundOfReading;
        if (j12 < j13) {
            j12 = j13;
        }
        long j14 = j9 - j11;
        if (j14 < bytesLength) {
            bytesLength = j14;
        }
        return new Tuples<>(Long.valueOf(j12), Long.valueOf(bytesLength));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m761f() {
        return this.bytesReadFromLowerToUpperBoundsAccumulator >= this.fileSizeWithBounds;
    }

    /* JADX INFO: renamed from: g */
    public final byte[] m762g(long byteLength) throws IOException {
        if (this.bytesReadFromLowerToUpperBoundsAccumulator >= this.fileSizeWithBounds) {
            return null;
        }
        Tuples<Long, Long> tuplesM760e = m760e(byteLength);
        byte[] bArrM758c = m758c(tuplesM760e.m21610c().longValue(), tuplesM760e.m21611d().longValue());
        if (bArrM758c == null) {
            return null;
        }
        this.bytesReadFromLowerToUpperBoundsAccumulator += (long) bArrM758c.length;
        return bArrM758c;
    }

    /* JADX INFO: renamed from: h */
    public final void m763h() {
        this.bytesReadFromLowerToUpperBoundsAccumulator = 0L;
    }

    /* JADX INFO: renamed from: i */
    public final void m764i() {
        this.bytesReadFromUpperToLowerBoundsAccumulator = 0L;
    }

    /* JADX INFO: renamed from: j */
    public final void m765j(long upperBound, long lowerBound) {
        this.upperBoundOfReading = Math.max(Math.min(getCh.qos.logback.core.joran.action.Action.FILE_ATTRIBUTE java.lang.String().m604b(), upperBound), 0L);
        long jMax = Math.max(Math.min(getCh.qos.logback.core.joran.action.Action.FILE_ATTRIBUTE java.lang.String().m604b(), lowerBound), 0L);
        this.lowerBoundOfReading = jMax;
        this.fileSizeWithBounds = jMax - this.upperBoundOfReading;
        m764i();
        m763h();
    }
}
