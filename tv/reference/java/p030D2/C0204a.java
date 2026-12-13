package p030D2;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.io.RandomAccessFile;
import p003A2.ByteArrayExtensions;
import p021C2.C0163c;
import p376m6.Tuples;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D2.a */
/* JADX INFO: compiled from: FileChunkReader.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"LD2/a;", "", "LC2/c;", Action.FILE_ATTRIBUTE, "<init>", "(LC2/c;)V", "", TypedValues.Cycle.S_WAVE_OFFSET, "byteLength", "", "c", "(JJ)[B", "Lm6/E;", "a", "()V", "", "fileSize", "Lm6/n;", DateTokenConverter.CONVERTER_KEY, "(III)Lm6/n;", "LC2/c;", "b", "()LC2/c;", "LF2/n;", "LF2/n;", "LOG", "Ljava/io/RandomAccessFile;", "Ljava/io/RandomAccessFile;", "randomAccessFile", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class C0204a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C0163c file;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Logger2 LOG;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RandomAccessFile randomAccessFile;

    public C0204a(C0163c file) {
        Intrinsics.m19859f(file, "file");
        this.file = file;
        this.LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(C0204a.class));
        this.randomAccessFile = new RandomAccessFile(file.getPath(), "r");
    }

    /* JADX INFO: renamed from: a */
    public final void m756a() {
        try {
            this.randomAccessFile.close();
        } catch (Throwable th) {
            this.LOG.error("On close file error occurred", th);
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C0163c getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m758c(long offset, long byteLength) throws IOException {
        Tuples<Integer, Integer> tuplesM759d = m759d((int) this.file.m604b(), (int) offset, (int) byteLength);
        this.randomAccessFile.seek(tuplesM759d.m21610c().intValue());
        int iIntValue = tuplesM759d.m21611d().intValue();
        byte[] bArr = new byte[iIntValue];
        if (iIntValue != this.randomAccessFile.read(bArr, 0, tuplesM759d.m21611d().intValue())) {
            return null;
        }
        return ByteArrayExtensions.m77c(bArr);
    }

    /* JADX INFO: renamed from: d */
    public final Tuples<Integer, Integer> m759d(int fileSize, int offset, int byteLength) {
        int iMax = Math.max(Math.min(fileSize, offset), 0);
        int i9 = byteLength >= 0 ? byteLength > fileSize ? fileSize - iMax : byteLength : 0;
        if (iMax + i9 > fileSize) {
            i9 = fileSize - iMax;
        }
        return new Tuples<>(Integer.valueOf(iMax), Integer.valueOf(i9));
    }
}
