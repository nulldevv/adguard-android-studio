package io.sentry.instrumentation.file;

/** SentryFileOutputStream.java */
public final class l$b {
    public l$b() {}

    public static java.io.FileOutputStream a(java.io.FileOutputStream fileOutputStream, java.io.File file) {
        io.sentry.K item = io.sentry.K.a();
        io.sentry.instrumentation.file.c item2 = io.sentry.instrumentation.file.l.p(file, false, fileOutputStream, (io.sentry.O) item);
        io.sentry.instrumentation.file.l item3 = new io.sentry.instrumentation.file.l(item2, (io.sentry.instrumentation.file.l$a) null);
        return item3;
    }

    public static java.io.FileOutputStream b(java.io.FileOutputStream fileOutputStream, java.io.File file, boolean flag) {
        io.sentry.K item = io.sentry.K.a();
        io.sentry.instrumentation.file.c item2 = io.sentry.instrumentation.file.l.p(file, flag, fileOutputStream, (io.sentry.O) item);
        io.sentry.instrumentation.file.l item3 = new io.sentry.instrumentation.file.l(item2, (io.sentry.instrumentation.file.l$a) null);
        return item3;
    }

    public static java.io.FileOutputStream c(java.io.FileOutputStream fileOutputStream, java.io.FileDescriptor fileDescriptor) {
        io.sentry.K item = io.sentry.K.a();
        io.sentry.instrumentation.file.c item2 = io.sentry.instrumentation.file.l.v(fileDescriptor, fileOutputStream, (io.sentry.O) item);
        io.sentry.instrumentation.file.l item3 = new io.sentry.instrumentation.file.l(item2, fileDescriptor, (io.sentry.instrumentation.file.l$a) null);
        return item3;
    }

    public static java.io.FileOutputStream d(java.io.FileOutputStream fileOutputStream, String text) {
        if (text == null) {
            io.sentry.K item = io.sentry.K.a();
            io.sentry.instrumentation.file.c item2 = io.sentry.instrumentation.file.l.p((java.io.File) null, false, fileOutputStream, (io.sentry.O) item);
            io.sentry.instrumentation.file.l item3 = new io.sentry.instrumentation.file.l(item2, (io.sentry.instrumentation.file.l$a) null);
            return item3;
        }
        java.io.File file = new java.io.File(text);
        io.sentry.K item4 = io.sentry.K.a();
        io.sentry.instrumentation.file.c item5 = io.sentry.instrumentation.file.l.p(file, false, fileOutputStream, (io.sentry.O) item4);
        io.sentry.instrumentation.file.l item6 = new io.sentry.instrumentation.file.l(item5, (io.sentry.instrumentation.file.l$a) null);
        return item6;
    }
}
