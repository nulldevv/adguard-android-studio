package p509F2;

import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: F2.i, reason: use source file name */
/* JADX INFO: compiled from: LogLevel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m19802d2 = {"LF2/i;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "Error", "Warn", "Info", "Debug", "Trace", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum LogLevel2 {
    Error(0),
    Warn(1),
    Info(2),
    Debug(3),
    Trace(4);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    private final int number;

    LogLevel2(int i9) {
        this.number = i9;
    }

    public static EnumEntries<LogLevel2> getEntries() {
        return $ENTRIES;
    }

    public final int getNumber() {
        return this.number;
    }
}
