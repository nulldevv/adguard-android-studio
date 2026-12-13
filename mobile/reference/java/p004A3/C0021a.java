package p004A3;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Tuples;
import p528x3.ByteArrayExtensions;
import p548z3.C10758c;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A3.a */
/* JADX INFO: compiled from: FileChunkReader.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LA3/a;", "", "Lz3/c;", Action.FILE_ATTRIBUTE, "<init>", "(Lz3/c;)V", "", TypedValues.Cycle.S_WAVE_OFFSET, "byteLength", "", "c", "(JJ)[B", "Le7/E;", "a", "()V", "", "fileSize", "Le7/n;", DateTokenConverter.CONVERTER_KEY, "(III)Le7/n;", "Lz3/c;", "b", "()Lz3/c;", "LC3/n;", "LC3/n;", "LOG", "Ljava/io/RandomAccessFile;", "Ljava/io/RandomAccessFile;", "randomAccessFile", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class C0021a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C10758c file;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Logger2 LOG;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RandomAccessFile randomAccessFile;

    public C0021a(C10758c file) {
        Intrinsics3.m34267g(file, "file");
        this.file = file;
        this.LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(C0021a.class));
        this.randomAccessFile = new RandomAccessFile(file.getPath(), "r");
    }

    /* JADX INFO: renamed from: a */
    public final void m108a() {
        try {
            this.randomAccessFile.close();
        } catch (Throwable th) {
            this.LOG.error("On close file error occurred", th);
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C10758c getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m110c(long offset, long byteLength) throws IOException {
        Tuples<Integer, Integer> tuplesM111d = m111d((int) this.file.m40720b(), (int) offset, (int) byteLength);
        this.randomAccessFile.seek(tuplesM111d.m27666c().intValue());
        int iIntValue = tuplesM111d.m27667d().intValue();
        byte[] bArr = new byte[iIntValue];
        if (iIntValue != this.randomAccessFile.read(bArr, 0, tuplesM111d.m27667d().intValue())) {
            return null;
        }
        return ByteArrayExtensions.m39806c(bArr);
    }

    /* JADX INFO: renamed from: d */
    public final Tuples<Integer, Integer> m111d(int fileSize, int offset, int byteLength) {
        int iMax = Math.max(Math.min(fileSize, offset), 0);
        int i10 = byteLength >= 0 ? byteLength > fileSize ? fileSize - iMax : byteLength : 0;
        if (iMax + i10 > fileSize) {
            i10 = fileSize - iMax;
        }
        return new Tuples<>(Integer.valueOf(iMax), Integer.valueOf(i10));
    }
}
