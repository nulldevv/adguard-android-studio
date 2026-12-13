package p323e7;

import java.io.PrintWriter;
import java.io.StringWriter;
import p422n7.PlatformImplementations2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e7.b */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"", "", "b", "(Ljava/lang/Throwable;)Ljava/lang/String;", "exception", "Le7/E;", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/ExceptionsKt")
public class C8050b {
    /* JADX INFO: renamed from: a */
    public static void m27653a(Throwable th, Throwable exception) {
        Intrinsics3.m34267g(th, "<this>");
        Intrinsics3.m34267g(exception, "exception");
        if (th != exception) {
            PlatformImplementations2.f37637a.mo35435a(th, exception);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m27654b(Throwable th) {
        Intrinsics3.m34267g(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }
}
