package p472w2;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p021C2.C0163c;
import p030D2.ReversedLinesFileReader;
import p032D4.C0209b;
import p386n6.Collections5;
import p386n6.MapsJVM;
import p386n6.ReversedViews3;
import p386n6._Collections;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: w2.d, reason: use source file name */
/* JADX INFO: compiled from: LogPagesCollector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u000bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u000fj\b\u0012\u0004\u0012\u00020\u0006`\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lw2/d;", "", "LD4/b;", "regexPattern", "<init>", "(LD4/b;)V", "", "logFilePath", "", "pagesCount", "", "a", "(Ljava/lang/String;I)Ljava/util/Map;", "LC2/c;", "logFile", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "resultBuffer", "bufferSizeBytes", "", "offsetSizeBytes", "c", "(LC2/c;Ljava/util/ArrayList;IJ)J", "LD4/b;", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LogPagesCollector {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f21270c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(LogPagesCollector.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C0209b regexPattern;

    /* JADX WARN: Multi-variable type inference failed */
    public LogPagesCollector() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Map m25638b(LogPagesCollector logPagesCollector, String str, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 3;
        }
        return logPagesCollector.m25639a(str, i9);
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m25639a(String logFilePath, int pagesCount) {
        Map mapM21981c = MapsJVM.m21981c();
        if (logFilePath == null) {
            f21270c.debug("Log file path is null, skipping log pages collection");
        } else {
            C0163c c0163c = new C0163c(logFilePath);
            if (c0163c.m607e()) {
                ArrayList arrayList = new ArrayList(pagesCount);
                int i9 = 0;
                for (int i10 = 0; i10 < pagesCount; i10++) {
                    arrayList.add(new ArrayList());
                }
                long jM604b = c0163c.m604b();
                if (jM604b == 0) {
                    f21270c.debug("Log file is empty: " + logFilePath);
                } else {
                    Iterator it = arrayList.iterator();
                    long j9 = jM604b;
                    while (it.hasNext()) {
                        long jM25640c = m25640c(c0163c, (ArrayList) it.next(), 16384, j9);
                        if (jM25640c > 0) {
                            j9 -= jM25640c;
                        }
                    }
                    for (Object obj : ReversedViews3.m22357S(arrayList)) {
                        int i11 = i9 + 1;
                        if (i9 < 0) {
                            Collections5.m22335w();
                        }
                        String strM21932v0 = _Collections.m21932v0((ArrayList) obj, "\n", null, null, 0, null, null, 62, null);
                        if (strM21932v0.length() > 0) {
                            mapM21981c.put("Log file, page " + i11, strM21932v0);
                        }
                        i9 = i11;
                    }
                }
            } else {
                f21270c.warn("Log file does not exist or is not a file: " + logFilePath);
            }
        }
        return MapsJVM.m21980b(mapM21981c);
    }

    /* JADX INFO: renamed from: c */
    public final long m25640c(C0163c logFile, ArrayList<String> resultBuffer, int bufferSizeBytes, long offsetSizeBytes) {
        String strM768m;
        ReversedLinesFileReader reversedLinesFileReader = null;
        try {
            ReversedLinesFileReader reversedLinesFileReader2 = new ReversedLinesFileReader(logFile, 0L, offsetSizeBytes, 4096L, 2, null);
            try {
                resultBuffer.ensureCapacity(SyslogConstants.LOG_CLOCK);
                long length = 0;
                long length2 = 0;
                while (true) {
                    long j9 = bufferSizeBytes;
                    if (length >= j9 || (strM768m = reversedLinesFileReader2.m768m()) == null) {
                        break;
                    }
                    try {
                        String strM771a = this.regexPattern.m771a(strM768m);
                        if (j9 - length >= strM771a.length()) {
                            resultBuffer.add(0, strM771a);
                            length2 += (long) (strM768m.length() + 1);
                            length += (long) (strM771a.length() + 1);
                        }
                    } catch (Throwable th) {
                        th = th;
                        reversedLinesFileReader = reversedLinesFileReader2;
                        try {
                            f21270c.error("Error occurred while reading log file", th);
                        } finally {
                            if (reversedLinesFileReader != null) {
                                reversedLinesFileReader.m756a();
                            }
                        }
                    }
                    reversedLinesFileReader2.m756a();
                    return length2;
                }
                reversedLinesFileReader2.m756a();
                return length2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public LogPagesCollector(C0209b regexPattern) {
        Intrinsics.m19859f(regexPattern, "regexPattern");
        this.regexPattern = regexPattern;
    }

    public /* synthetic */ LogPagesCollector(C0209b c0209b, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? new C0209b() : c0209b);
    }
}
