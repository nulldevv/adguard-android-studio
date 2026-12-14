package e7;

/** Exceptions.kt */
public class b {
    public b() {}

    public static void a(Throwable throwable, Throwable exception) {
        kotlin.jvm.internal.p.g((Object) throwable, "<this>");
        kotlin.jvm.internal.p.g((Object) exception, "exception");
        if (throwable == exception) {
            return;
        }
        n7.a item = n7.b.a;
        item.a(throwable, exception);
    }

    public static String b(Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) throwable, "<this>");
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        java.io.PrintWriter printWriter = new java.io.PrintWriter((java.io.Writer) stringWriter);
        throwable.printStackTrace(printWriter);
        printWriter.flush();
        String text = stringWriter.toString();
        kotlin.jvm.internal.p.f((Object) text, "toString(...)");
        return text;
    }
}
