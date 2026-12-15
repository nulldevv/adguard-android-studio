package lowered.io.sentry;

/** Breadcrumb.java (io.sentry.e$a) */
public final class Breadcrumb$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.Breadcrumb$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/e; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i9 = 0, i10 = 0, i11 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o0 = api.io.sentry.DateUtils.c();
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                    i2 = 0;
                    o2 = null;
                    o3 = o2;
                    o4 = o3;
                    o5 = o4;
                    o6 = o5;
                    o7 = o6;
                case 1:
                    o8 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o9 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o8 != o9) { block = 40; continue; }
                case 2:
                    o8 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o8).$hashCode();
                    i9 = ((api.java.lang.String) o8).$hashCode();
                    i10 = 0;
                    o10 = null;
                    i11 = -1;
                    switch (i9) {
                        case -1008619738: block = 22; continue;
                        case 3076010: block = 19; continue;
                        case 3575610: block = 16; continue;
                        case 50511102: block = 13; continue;
                        case 55126294: block = 10; continue;
                        case 102865796: block = 7; continue;
                        case 954925063: block = 4; continue;
                    }
                case 3:
                    block = 25; continue;
                case 4:
                    o9 = "message";
                    i9 = ((api.java.lang.String) o8).$equals(o9);
                    if (i9 != 0) { block = 6; continue; }
                case 5:
                    block = 25; continue;
                case 6:
                    i11 = 6;
                    block = 25; continue;
                case 7:
                    o9 = "level";
                    i9 = ((api.java.lang.String) o8).$equals(o9);
                    if (i9 != 0) { block = 9; continue; }
                case 8:
                    block = 25; continue;
                case 9:
                    i11 = 5;
                    block = 25; continue;
                case 10:
                    o9 = "timestamp";
                    i9 = ((api.java.lang.String) o8).$equals(o9);
                    if (i9 != 0) { block = 12; continue; }
                case 11:
                    block = 25; continue;
                case 12:
                    i11 = 4;
                    block = 25; continue;
                case 13:
                    o9 = "category";
                    i9 = ((api.java.lang.String) o8).$equals(o9);
                    if (i9 != 0) { block = 15; continue; }
                case 14:
                    block = 25; continue;
                case 15:
                    i11 = 3;
                    block = 25; continue;
                case 16:
                    o9 = "type";
                    i9 = ((api.java.lang.String) o8).$equals(o9);
                    if (i9 != 0) { block = 18; continue; }
                case 17:
                    block = 25; continue;
                case 18:
                    i11 = 2;
                    block = 25; continue;
                case 19:
                    o9 = "data";
                    i9 = ((api.java.lang.String) o8).$equals(o9);
                    if (i9 != 0) { block = 21; continue; }
                case 20:
                    block = 25; continue;
                case 21:
                    i11 = 1;
                    block = 25; continue;
                case 22:
                    o9 = "origin";
                    i9 = ((api.java.lang.String) o8).$equals(o9);
                    if (i9 != 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i11 = i10;
                case 25:
                    switch (i11) {
                        case 0: block = 39; continue;
                        case 1: block = 37; continue;
                        case 2: block = 36; continue;
                        case 3: block = 35; continue;
                        case 4: block = 33; continue;
                        case 5: block = 30; continue;
                        case 6: block = 29; continue;
                    }
                case 26:
                    if (o7 != null) { block = 28; continue; }
                case 27:
                    o7 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o7).$init();
                case 28:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o7, o8);
                    block = 1; continue;
                case 29:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 1; continue;
                case 30:
                    try {
                        o8 = api.io.sentry.SentryLevel$a.$allocate();
                        ((api.io.sentry.SentryLevel$a) o8).$init();
                        o6 = ((api.io.sentry.SentryLevel$a) o8).b(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 31:
                    block = 1; continue;
                case 32:
                    o8 = caughtError;
                    o9 = api.io.sentry.SentryLevel.ERROR;
                    o11 = "Error when deserializing SentryLevel";
                    o10 = new api.java.lang.Object[i10];
                    ((api.io.sentry.ILogger) arg2).a(o9, o8, o11, o10);
                    block = 1; continue;
                case 33:
                    o8 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    if (o8 == null) { block = 1; continue; }
                case 34:
                    o0 = o8;
                    block = 1; continue;
                case 35:
                    o4 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 1; continue;
                case 36:
                    o3 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 1; continue;
                case 37:
                    o8 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o8 = bridge.Runtime.cast(o8, api.java.util.Map.class);
                    o8 = api.io.sentry.util.CollectionUtils.d(o8);
                    if (o8 == null) { block = 1; continue; }
                case 38:
                    o1 = o8;
                    block = 1; continue;
                case 39:
                    o5 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 1; continue;
                case 40:
                    arg2 = api.io.sentry.Breadcrumb.$allocate();
                    ((api.io.sentry.Breadcrumb) arg2).$init(o0);
                    api.io.sentry.Breadcrumb.a(arg2, o2);
                    api.io.sentry.Breadcrumb.b(arg2, o3);
                    api.io.sentry.Breadcrumb.c(arg2, o1);
                    api.io.sentry.Breadcrumb.d(arg2, o4);
                    api.io.sentry.Breadcrumb.e(arg2, o5);
                    api.io.sentry.Breadcrumb.f(arg2, o6);
                    ((api.io.sentry.Breadcrumb) arg2).r(o7);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return arg2;
            }
        }
    }
}
