package p004A3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import p323e7.Tuples;
import p548z3.C10758c;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A3.b, reason: use source file name */
/* JADX INFO: compiled from: FileChunkReaderWithBounds.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001d¨\u0006!"}, m34209d2 = {"LA3/b;", "LA3/a;", "", "upperBoundOfReading", "lowerBoundOfReading", "Lz3/c;", Action.FILE_ATTRIBUTE, "<init>", "(JJLz3/c;)V", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "h", "upperBound", "lowerBound", "j", "(JJ)V", "", "f", "()Z", "byteLength", "", "g", "(J)[B", "bytesLength", "Le7/n;", "e", "(J)Le7/n;", DateTokenConverter.CONVERTER_KEY, "J", "fileSizeWithBounds", "bytesReadFromUpperToLowerBoundsAccumulator", "bytesReadFromLowerToUpperBoundsAccumulator", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class FileChunkReaderWithBounds extends C0021a {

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
    public FileChunkReaderWithBounds(long j10, long j11, C10758c file) {
        super(file);
        Intrinsics3.m34267g(file, "file");
        m117j(j10, j11);
    }

    /* JADX INFO: renamed from: e */
    public final Tuples<Long, Long> m112e(long bytesLength) {
        long j10 = this.fileSizeWithBounds;
        if (bytesLength > j10) {
            return new Tuples<>(Long.valueOf(this.upperBoundOfReading), Long.valueOf(this.fileSizeWithBounds));
        }
        long j11 = this.lowerBoundOfReading - bytesLength;
        long j12 = this.bytesReadFromLowerToUpperBoundsAccumulator;
        long j13 = j11 - j12;
        long j14 = this.upperBoundOfReading;
        if (j13 < j14) {
            j13 = j14;
        }
        long j15 = j10 - j12;
        if (j15 < bytesLength) {
            bytesLength = j15;
        }
        return new Tuples<>(Long.valueOf(j13), Long.valueOf(bytesLength));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m113f() {
        return this.bytesReadFromLowerToUpperBoundsAccumulator >= this.fileSizeWithBounds;
    }

    /* JADX INFO: renamed from: g */
    public final byte[] m114g(long byteLength) throws IOException {
        if (this.bytesReadFromLowerToUpperBoundsAccumulator >= this.fileSizeWithBounds) {
            return null;
        }
        Tuples<Long, Long> tuplesM112e = m112e(byteLength);
        byte[] bArrM110c = m110c(tuplesM112e.m27666c().longValue(), tuplesM112e.m27667d().longValue());
        if (bArrM110c == null) {
            return null;
        }
        this.bytesReadFromLowerToUpperBoundsAccumulator += (long) bArrM110c.length;
        return bArrM110c;
    }

    /* JADX INFO: renamed from: h */
    public final void m115h() {
        this.bytesReadFromLowerToUpperBoundsAccumulator = 0L;
    }

    /* JADX INFO: renamed from: i */
    public final void m116i() {
        this.bytesReadFromUpperToLowerBoundsAccumulator = 0L;
    }

    /* JADX INFO: renamed from: j */
    public final void m117j(long upperBound, long lowerBound) {
        this.upperBoundOfReading = Math.max(Math.min(getCh.qos.logback.core.joran.action.Action.FILE_ATTRIBUTE java.lang.String().m40720b(), upperBound), 0L);
        long jMax = Math.max(Math.min(getCh.qos.logback.core.joran.action.Action.FILE_ATTRIBUTE java.lang.String().m40720b(), lowerBound), 0L);
        this.lowerBoundOfReading = jMax;
        this.fileSizeWithBounds = jMax - this.upperBoundOfReading;
        m116i();
        m115h();
    }
}
