package p484t3;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p004A3.ReversedLinesFileReader;
import p076H5.C0771d;
import p334f7.Collections4;
import p334f7.MapsJVM;
import p334f7.ReversedViews3;
import p334f7._Collections;
import p548z3.C10758c;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t3.d, reason: use source file name */
/* JADX INFO: compiled from: LogPagesCollector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u000bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u000fj\b\u0012\u0004\u0012\u00020\u0006`\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lt3/d;", "", "LH5/d;", "regexPattern", "<init>", "(LH5/d;)V", "", "logFilePath", "", "pagesCount", "", "a", "(Ljava/lang/String;I)Ljava/util/Map;", "Lz3/c;", "logFile", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "resultBuffer", "bufferSizeBytes", "", "offsetSizeBytes", "c", "(Lz3/c;Ljava/util/ArrayList;IJ)J", "LH5/d;", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LogPagesCollector {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f39864c = LoggerFactory.f756a.m1215b(Reflection.m34216b(LogPagesCollector.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C0771d regexPattern;

    /* JADX WARN: Multi-variable type inference failed */
    public LogPagesCollector() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Map m38081b(LogPagesCollector logPagesCollector, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 3;
        }
        return logPagesCollector.m38082a(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m38082a(String logFilePath, int pagesCount) {
        Map mapM28273c = MapsJVM.m28273c();
        if (logFilePath == null) {
            f39864c.debug("Log file path is null, skipping log pages collection");
        } else {
            C10758c c10758c = new C10758c(logFilePath);
            if (c10758c.m40723e()) {
                ArrayList arrayList = new ArrayList(pagesCount);
                int i10 = 0;
                for (int i11 = 0; i11 < pagesCount; i11++) {
                    arrayList.add(new ArrayList());
                }
                long jM40720b = c10758c.m40720b();
                if (jM40720b == 0) {
                    f39864c.debug("Log file is empty: " + logFilePath);
                } else {
                    Iterator it = arrayList.iterator();
                    long j10 = jM40720b;
                    while (it.hasNext()) {
                        long jM38083c = m38083c(c10758c, (ArrayList) it.next(), 16384, j10);
                        if (jM38083c > 0) {
                            j10 -= jM38083c;
                        }
                    }
                    for (Object obj : ReversedViews3.m28656S(arrayList)) {
                        int i12 = i10 + 1;
                        if (i10 < 0) {
                            Collections4.m28634w();
                        }
                        String strM28223u0 = _Collections.m28223u0((ArrayList) obj, "\n", null, null, 0, null, null, 62, null);
                        if (strM28223u0.length() > 0) {
                            mapM28273c.put("Log file, page " + i12, strM28223u0);
                        }
                        i10 = i12;
                    }
                }
            } else {
                f39864c.warn("Log file does not exist or is not a file: " + logFilePath);
            }
        }
        return MapsJVM.m28272b(mapM28273c);
    }

    /* JADX INFO: renamed from: c */
    public final long m38083c(C10758c logFile, ArrayList<String> resultBuffer, int bufferSizeBytes, long offsetSizeBytes) {
        String strM120m;
        ReversedLinesFileReader reversedLinesFileReader = null;
        try {
            ReversedLinesFileReader reversedLinesFileReader2 = new ReversedLinesFileReader(logFile, 0L, offsetSizeBytes, 4096L, 2, null);
            try {
                resultBuffer.ensureCapacity(SyslogConstants.LOG_CLOCK);
                long length = 0;
                long length2 = 0;
                while (true) {
                    long j10 = bufferSizeBytes;
                    if (length >= j10 || (strM120m = reversedLinesFileReader2.m120m()) == null) {
                        break;
                    }
                    try {
                        String strM4408b = this.regexPattern.m4408b(strM120m);
                        if (j10 - length >= strM4408b.length()) {
                            resultBuffer.add(0, strM4408b);
                            length2 += (long) (strM120m.length() + 1);
                            length += (long) (strM4408b.length() + 1);
                        }
                    } catch (Throwable th) {
                        th = th;
                        reversedLinesFileReader = reversedLinesFileReader2;
                        try {
                            f39864c.error("Error occurred while reading log file", th);
                        } finally {
                            if (reversedLinesFileReader != null) {
                                reversedLinesFileReader.m108a();
                            }
                        }
                    }
                    reversedLinesFileReader2.m108a();
                    return length2;
                }
                reversedLinesFileReader2.m108a();
                return length2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public LogPagesCollector(C0771d regexPattern) {
        Intrinsics3.m34267g(regexPattern, "regexPattern");
        this.regexPattern = regexPattern;
    }

    public /* synthetic */ LogPagesCollector(C0771d c0771d, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new C0771d() : c0771d);
    }
}
