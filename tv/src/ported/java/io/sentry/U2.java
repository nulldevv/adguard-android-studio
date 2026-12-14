package io.sentry;

/** SystemOutLogger.java */
public final class U2 implements io.sentry.ILogger {
    public U2() {}

    public void a(io.sentry.h2 item, Throwable throwable, String text, Object[] array) {
        if (throwable != null) {
            java.io.PrintStream printStream = System.out;
            String text2 = String.format(text, array);
            String text3 = throwable.toString();
            String text4 = this.e(throwable);
            Object[] array2 = new Object[] {item, text2, text3, text4};
            String text5 = String.format("%s: %s \n %s\n%s", array2);
            printStream.println(text5);
            return;
        }
        this.c(item, text, array);
    }

    public void b(io.sentry.h2 item, String text, Throwable throwable) {
        if (throwable != null) {
            java.io.PrintStream printStream = System.out;
            String text2 = throwable.toString();
            Object[] array = new Object[] {text2};
            String text3 = String.format(text, array);
            String text4 = this.e(throwable);
            Object[] array2 = new Object[] {item, text3, text4};
            String text5 = String.format("%s: %s\n%s", array2);
            printStream.println(text5);
            return;
        }
        Object[] array3 = new Object[0];
        this.c(item, text, array3);
    }

    public void c(io.sentry.h2 item, String text, Object[] array) {
        java.io.PrintStream printStream = System.out;
        String text2 = String.format(text, array);
        Object[] array2 = new Object[] {item, text2};
        String text3 = String.format("%s: %s", array2);
        printStream.println(text3);
    }

    public boolean d(io.sentry.h2 item) {
        return true;
    }

    public final String e(Throwable throwable) {
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        java.io.PrintWriter printWriter = new java.io.PrintWriter((java.io.Writer) stringWriter);
        throwable.printStackTrace(printWriter);
        return stringWriter.toString();
    }
}
