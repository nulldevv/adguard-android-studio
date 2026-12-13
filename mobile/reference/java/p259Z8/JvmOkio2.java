package p259Z8;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;
import p139N8.Strings2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.h, reason: use source file name */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\"\u001c\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001c\u0010\u0011\u001a\u00020\u000f*\u00060\rj\u0002`\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Ljava/io/OutputStream;", "LZ8/r;", "b", "(Ljava/io/OutputStream;)LZ8/r;", "Ljava/io/InputStream;", "LZ8/s;", "c", "(Ljava/io/InputStream;)LZ8/s;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "", "(Ljava/lang/AssertionError;)Z", "isAndroidGetsocknameError", "okio"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "okio/Okio")
public final /* synthetic */ class JvmOkio2 {

    /* JADX INFO: renamed from: a */
    public static final Logger f12763a = Logger.getLogger("okio.Okio");

    /* JADX INFO: renamed from: a */
    public static final boolean m14189a(AssertionError assertionError) {
        String message;
        Intrinsics3.m34267g(assertionError, "<this>");
        return (assertionError.getCause() == null || (message = assertionError.getMessage()) == null || !Strings2.m9018P(message, "getsockname failed", false, 2, null)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static final Sink m14190b(OutputStream outputStream) {
        Intrinsics3.m34267g(outputStream, "<this>");
        return new sink(outputStream, new Timeout());
    }

    /* JADX INFO: renamed from: c */
    public static final Source2 m14191c(InputStream inputStream) {
        Intrinsics3.m34267g(inputStream, "<this>");
        return new source(inputStream, new Timeout());
    }
}
