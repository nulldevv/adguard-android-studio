package Z8;

/** JvmOkio.kt */
public final class h {
    public static final java.util.logging.Logger a;

    private h() {}

    static {
        java.util.logging.Logger logger = java.util.logging.Logger.getLogger("okio.Okio");
        a = logger;
    }

    public static final boolean a(AssertionError assertionError) {
        kotlin.jvm.internal.p.g((Object) assertionError, "<this>");
        Throwable throwable = ((Throwable) assertionError).getCause();
        if (throwable == null) {
            return false;
        }
        String text = ((Throwable) assertionError).getMessage();
        if (text == null) {
            return false;
        }
        boolean flag = N8.o.P((CharSequence) text, (CharSequence) "getsockname failed", false, 2, (Object) null);
        if (!flag) {
            return false;
        }
        return true;
    }

    public static final Z8.r b(java.io.OutputStream outputStream) {
        kotlin.jvm.internal.p.g((Object) outputStream, "<this>");
        Z8.t item = new Z8.t();
        Z8.k item2 = new Z8.k(outputStream, item);
        return item2;
    }

    public static final Z8.s c(java.io.InputStream inputStream) {
        kotlin.jvm.internal.p.g((Object) inputStream, "<this>");
        Z8.t item = new Z8.t();
        Z8.f item2 = new Z8.f(inputStream, item);
        return item2;
    }
}
