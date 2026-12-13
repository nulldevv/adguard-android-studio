package p376m6;

import java.io.PrintWriter;
import java.io.StringWriter;
import p466v6.PlatformImplementations2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m6.b */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"", "", "b", "(Ljava/lang/Throwable;)Ljava/lang/String;", "exception", "Lm6/E;", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/ExceptionsKt")
public class C6618b {
    /* JADX INFO: renamed from: a */
    public static void m21597a(Throwable th, Throwable exception) {
        Intrinsics.m19859f(th, "<this>");
        Intrinsics.m19859f(exception, "exception");
        if (th != exception) {
            PlatformImplementations2.f21157a.mo25460a(th, exception);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m21598b(Throwable th) {
        Intrinsics.m19859f(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }
}
