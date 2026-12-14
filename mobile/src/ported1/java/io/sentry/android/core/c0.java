package io.sentry.android.core;

/** EnvelopeFileObserver.java */
public final class c0 extends android.os.FileObserver {
    public final String a;
    public final io.sentry.N b;
    public final io.sentry.ILogger c;
    public final long d;

    public c0(String text, io.sentry.N item, io.sentry.ILogger iLogger, long value) {
        super(text);
        this.a = text;
        Object object = io.sentry.util.p.c((Object) item, "Envelope sender is required.");
        io.sentry.N item2 = (io.sentry.N) object;
        this.b = item2;
        Object object2 = io.sentry.util.p.c((Object) iLogger, "Logger is required.");
        io.sentry.ILogger iLogger2 = (io.sentry.ILogger) object2;
        this.c = iLogger2;
        this.d = value;
    }

    public void onEvent(int value, String text) {
        if (text == null) {
            return;
        }
        if (value == 8) {
            io.sentry.ILogger iLogger = this.c;
            io.sentry.h2 item = io.sentry.h2.DEBUG;
            Integer integer = Integer.valueOf(value);
            String text2 = this.a;
            Object[] array = new Object[] {integer, text2, text};
            iLogger.c(item, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", array);
            long value2 = this.d;
            io.sentry.ILogger iLogger2 = this.c;
            io.sentry.android.core.c0$a item2 = new io.sentry.android.core.c0$a(value2, iLogger2);
            io.sentry.C item3 = io.sentry.util.j.e((Object) item2);
            io.sentry.N item4 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            String text3 = this.a;
            stringBuilder.append(text3);
            String text4 = java.io.File.separator;
            stringBuilder.append(text4);
            stringBuilder.append(text);
            String text5 = stringBuilder.toString();
            item4.a(text5, item3);
            return;
        }
    }
}
