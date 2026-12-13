package kotlin;

import io.sentry.android.core.SentryLogcatAdapter;
import java.util.ArrayList;
import java.util.List;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C3.h */
/* JADX INFO: compiled from: LogFailures.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"", "line", "Le7/E;", "b", "(Ljava/lang/String;)V", "", "", "a", "(Ljava/lang/Throwable;)Ljava/util/List;", "logging_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C0251h {
    /* JADX INFO: renamed from: a */
    public static final List<String> m1173a(Throwable th) {
        Intrinsics3.m34267g(th, "<this>");
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics3.m34266f(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList.add(stackTraceElement.toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final void m1174b(String line) {
        Intrinsics3.m34267g(line, "line");
        SentryLogcatAdapter.m31125d("MultiKitLogging", line);
    }
}
