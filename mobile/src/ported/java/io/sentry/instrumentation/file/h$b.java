package io.sentry.instrumentation.file;

/** SentryFileInputStream.java */
public final class h$b {
    public h$b() {}

    public static java.io.FileInputStream a(java.io.FileInputStream fileInputStream, java.io.File file) {
        io.sentry.K item = io.sentry.K.a();
        io.sentry.instrumentation.file.b item2 = io.sentry.instrumentation.file.h.v(file, fileInputStream, (io.sentry.O) item);
        io.sentry.instrumentation.file.h item3 = new io.sentry.instrumentation.file.h(item2, (io.sentry.instrumentation.file.h$a) null);
        return item3;
    }

    public static java.io.FileInputStream b(java.io.FileInputStream fileInputStream, java.io.FileDescriptor fileDescriptor) {
        io.sentry.K item = io.sentry.K.a();
        io.sentry.instrumentation.file.b item2 = io.sentry.instrumentation.file.h.D(fileDescriptor, fileInputStream, (io.sentry.O) item);
        io.sentry.instrumentation.file.h item3 = new io.sentry.instrumentation.file.h(item2, fileDescriptor, (io.sentry.instrumentation.file.h$a) null);
        return item3;
    }

    public static java.io.FileInputStream c(java.io.FileInputStream fileInputStream, String text) {
        if (text == null) {
            io.sentry.K item = io.sentry.K.a();
            io.sentry.instrumentation.file.b item2 = io.sentry.instrumentation.file.h.v((java.io.File) null, fileInputStream, (io.sentry.O) item);
            io.sentry.instrumentation.file.h item3 = new io.sentry.instrumentation.file.h(item2, (io.sentry.instrumentation.file.h$a) null);
            return item3;
        }
        java.io.File file = new java.io.File(text);
        io.sentry.K item4 = io.sentry.K.a();
        io.sentry.instrumentation.file.b item5 = io.sentry.instrumentation.file.h.v(file, fileInputStream, (io.sentry.O) item4);
        io.sentry.instrumentation.file.h item6 = new io.sentry.instrumentation.file.h(item5, (io.sentry.instrumentation.file.h$a) null);
        return item6;
    }
}
