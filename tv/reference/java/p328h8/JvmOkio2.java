package p328h8;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;
import p197V7.Strings2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.h, reason: use source file name */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\"\u001c\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001c\u0010\u0011\u001a\u00020\u000f*\u00060\rj\u0002`\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"Ljava/io/OutputStream;", "Lh8/r;", "b", "(Ljava/io/OutputStream;)Lh8/r;", "Ljava/io/InputStream;", "Lh8/s;", "c", "(Ljava/io/InputStream;)Lh8/s;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "", "(Ljava/lang/AssertionError;)Z", "isAndroidGetsocknameError", "okio"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "okio/Okio")
public final /* synthetic */ class JvmOkio2 {

    /* JADX INFO: renamed from: a */
    public static final Logger f13776a = Logger.getLogger("okio.Okio");

    /* JADX INFO: renamed from: a */
    public static final boolean m15469a(AssertionError assertionError) {
        String message;
        Intrinsics.m19859f(assertionError, "<this>");
        return (assertionError.getCause() == null || (message = assertionError.getMessage()) == null || !Strings2.m7164P(message, "getsockname failed", false, 2, null)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static final Sink m15470b(OutputStream outputStream) {
        Intrinsics.m19859f(outputStream, "<this>");
        return new sink(outputStream, new Timeout());
    }

    /* JADX INFO: renamed from: c */
    public static final Source2 m15471c(InputStream inputStream) {
        Intrinsics.m19859f(inputStream, "<this>");
        return new source(inputStream, new Timeout());
    }
}
