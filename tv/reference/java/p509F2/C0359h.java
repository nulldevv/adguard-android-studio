package p509F2;

import io.sentry.android.core.SentryLogcatAdapter;
import java.util.ArrayList;
import java.util.List;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F2.h */
/* JADX INFO: compiled from: LogFailures.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"", "line", "Lm6/E;", "b", "(Ljava/lang/String;)V", "", "", "a", "(Ljava/lang/Throwable;)Ljava/util/List;", "logging_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C0359h {
    /* JADX INFO: renamed from: a */
    public static final List<String> m1541a(Throwable th) {
        Intrinsics.m19859f(th, "<this>");
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.m19858e(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList.add(stackTraceElement.toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final void m1542b(String line) {
        Intrinsics.m19859f(line, "line");
        SentryLogcatAdapter.m16946d("MultiKitLogging", line);
    }
}
