package lowered.io.sentry;

/** SentryEnvelopeItemHeader.java (io.sentry.Z1$a) */
public final class SentryEnvelopeItemHeader$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.SentryEnvelopeItemHeader$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/Z1; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i8 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o3 = o0;
                    o5 = o3;
                    o6 = o5;
                    o7 = o6;
                    i4 = i1;
                case 1:
                    o2 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o8 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    o9 = "type";
                    if (o2 != o8) { block = 28; continue; }
                case 2:
                    o2 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i8 = ((api.java.lang.String) o2).$hashCode();
                    i10 = -1;
                    switch (i8) {
                        case -1106363674: block = 16; continue;
                        case -734768633: block = 13; continue;
                        case -672977706: block = 10; continue;
                        case 3575610: block = 7; continue;
                        case 831846208: block = 4; continue;
                    }
                case 3:
                    block = 19; continue;
                case 4:
                    o8 = "content_type";
                    i8 = ((api.java.lang.String) o2).$equals(o8);
                    if (i8 != 0) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    i10 = 4;
                    block = 19; continue;
                case 7:
                    i8 = ((api.java.lang.String) o2).$equals(o9);
                    if (i8 != 0) { block = 9; continue; }
                case 8:
                    block = 19; continue;
                case 9:
                    i10 = 3;
                    block = 19; continue;
                case 10:
                    o8 = "attachment_type";
                    i8 = ((api.java.lang.String) o2).$equals(o8);
                    if (i8 != 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i10 = 2;
                    block = 19; continue;
                case 13:
                    o8 = "filename";
                    i8 = ((api.java.lang.String) o2).$equals(o8);
                    if (i8 != 0) { block = 15; continue; }
                case 14:
                    block = 19; continue;
                case 15:
                    i10 = 1;
                    block = 19; continue;
                case 16:
                    o8 = "length";
                    i8 = ((api.java.lang.String) o2).$equals(o8);
                    if (i8 != 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i10 = i1;
                case 19:
                    switch (i10) {
                        case 0: block = 27; continue;
                        case 1: block = 26; continue;
                        case 2: block = 25; continue;
                        case 3: block = 24; continue;
                        case 4: block = 23; continue;
                    }
                case 20:
                    if (o0 != null) { block = 22; continue; }
                case 21:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                case 22:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o0, o2);
                    block = 1; continue;
                case 23:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    o5 = o2;
                    block = 1; continue;
                case 24:
                    o2 = api.io.sentry.SentryItemType$a.$allocate();
                    ((api.io.sentry.SentryItemType$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.SentryItemType.class);
                    o3 = o2;
                    block = 1; continue;
                case 25:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    o7 = o2;
                    block = 1; continue;
                case 26:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    o6 = o2;
                    block = 1; continue;
                case 27:
                    i4 = ((api.io.sentry.ObjectReader) arg1).e0();
                    block = 1; continue;
                case 28:
                    if (o3 == null) { block = 30; continue; }
                case 29:
                    arg2 = api.io.sentry.SentryEnvelopeItemHeader.$allocate();
                    o2 = arg2;
                    ((api.io.sentry.SentryEnvelopeItemHeader) o2).$init(o3, i4, o5, o6, o7);
                    ((api.io.sentry.SentryEnvelopeItemHeader) arg2).c(o0);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return arg2;
                case 30:
                    arg1 = ((api.io.sentry.SentryEnvelopeItemHeader$a) self).c(o9, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/Exception; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Missing required field \"";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "\"";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init(arg1);
        o1 = api.io.sentry.SentryLevel.ERROR;
        ((api.io.sentry.ILogger) arg2).b(o1, arg1, o0);
        return o0;
    }
}
