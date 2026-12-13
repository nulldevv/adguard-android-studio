package p509F2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F2.e, reason: use source file name */
/* JADX INFO: compiled from: InternalLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H$¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0015¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0003R\u001a\u0010\u0014\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, m19802d2 = {"LF2/e;", "", "<init>", "()V", "LF2/i;", "logLevel", "", "threadName", "label", "message", "Lm6/E;", "e", "(LF2/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "f", "a", "b", "LF2/c;", "LF2/c;", DateTokenConverter.CONVERTER_KEY, "()LF2/c;", "writeFailures", "c", "flushFailures", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class InternalLogger {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LogFailures writeFailures = new LogFailures();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LogFailures flushFailures = new LogFailures();

    /* JADX INFO: renamed from: b */
    public final void m1522b() {
        m1521a();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LogFailures getFlushFailures() {
        return this.flushFailures;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LogFailures getWriteFailures() {
        return this.writeFailures;
    }

    /* JADX INFO: renamed from: e */
    public final void m1525e(LogLevel2 logLevel, String threadName, String label, String message) {
        Intrinsics.m19859f(logLevel, "logLevel");
        Intrinsics.m19859f(threadName, "threadName");
        Intrinsics.m19859f(label, "label");
        Intrinsics.m19859f(message, "message");
        mo1526f(logLevel, threadName, label, message);
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo1526f(LogLevel2 logLevel, String threadName, String label, String message);

    /* JADX INFO: renamed from: a */
    public void m1521a() {
    }
}
