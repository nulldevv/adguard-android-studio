package h8;

/** JvmOkio.kt */
public final class h {
    public static final java.util.logging.Logger a;

    private h() {}

    static {
        java.util.logging.Logger logger = java.util.logging.Logger.getLogger("okio.Okio");
        a = logger;
    }

    public static final boolean a(AssertionError assertionError) {
        kotlin.jvm.internal.p.f((Object) assertionError, "<this>");
        Throwable throwable = ((Throwable) assertionError).getCause();
        if (throwable == null) {
            return false;
        }
        String text = ((Throwable) assertionError).getMessage();
        if (text == null) {
            return false;
        }
        boolean flag = V7.o.P((CharSequence) text, (CharSequence) "getsockname failed", false, 2, (Object) null);
        if (!flag) {
            return false;
        }
        return true;
    }

    public static final h8.r b(java.io.OutputStream outputStream) {
        kotlin.jvm.internal.p.f((Object) outputStream, "<this>");
        h8.t item = new h8.t();
        h8.k item2 = new h8.k(outputStream, item);
        return item2;
    }

    public static final h8.s c(java.io.InputStream inputStream) {
        kotlin.jvm.internal.p.f((Object) inputStream, "<this>");
        h8.t item = new h8.t();
        h8.f item2 = new h8.f(inputStream, item);
        return item2;
    }
}
