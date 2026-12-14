package lowered.ch.qos.logback.classic.android;

/** ch.qos.logback.classic.android.LogcatAppender */
public final class LogcatAppender {
    public static final int MAX_TAG_LENGTH = 23;
    public boolean checkLoggable;
    /** Lch/qos/logback/classic/encoder/PatternLayoutEncoder; */
    public Object encoder;
    /** Lch/qos/logback/classic/encoder/PatternLayoutEncoder; */
    public Object tagEncoder;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.android.LogcatAppender) self).encoder = o0;
        ((api.ch.qos.logback.classic.android.LogcatAppender) self).tagEncoder = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.android.LogcatAppender) self).checkLoggable = i0;
        return;
    }

    /** append(Lch/qos/logback/classic/spi/ILoggingEvent;)V */
    public static void append(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).isStarted();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).getTag(arg1);
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLevel();
                    i1 = ((api.ch.qos.logback.classic.Level) o1).levelInt;
                    i2 = -2147483648;
                    if (i1 == i2) { block = 21; continue; }
                case 3:
                    i2 = 5000;
                    if (i1 == i2) { block = 21; continue; }
                case 4:
                    i2 = 10000;
                    if (i1 == i2) { block = 18; continue; }
                case 5:
                    i2 = 20000;
                    if (i1 == i2) { block = 15; continue; }
                case 6:
                    i2 = 30000;
                    if (i1 == i2) { block = 12; continue; }
                case 7:
                    i2 = 40000;
                    if (i1 == i2) { block = 9; continue; }
                case 8:
                    block = 24; continue;
                case 9:
                    i1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).checkLoggable;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i1 = 6;
                    i1 = api.android.util.Log.isLoggable(o0, i1);
                    if (i1 == 0) { block = 24; continue; }
                case 11:
                    o1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).encoder;
                    o1 = ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o1).getLayout();
                    arg1 = ((api.ch.qos.logback.core.Layout) o1).doLayout(arg1);
                    api.io.sentry.android.core.w0.d(o0, arg1);
                    block = 24; continue;
                case 12:
                    i1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).checkLoggable;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i1 = 5;
                    i1 = api.android.util.Log.isLoggable(o0, i1);
                    if (i1 == 0) { block = 24; continue; }
                case 14:
                    o1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).encoder;
                    o1 = ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o1).getLayout();
                    arg1 = ((api.ch.qos.logback.core.Layout) o1).doLayout(arg1);
                    api.io.sentry.android.core.w0.f(o0, arg1);
                    block = 24; continue;
                case 15:
                    i1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).checkLoggable;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    i1 = 4;
                    i1 = api.android.util.Log.isLoggable(o0, i1);
                    if (i1 == 0) { block = 24; continue; }
                case 17:
                    o1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).encoder;
                    o1 = ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o1).getLayout();
                    arg1 = ((api.ch.qos.logback.core.Layout) o1).doLayout(arg1);
                    api.android.util.Log.i(o0, arg1);
                    block = 24; continue;
                case 18:
                    i1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).checkLoggable;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    i1 = 3;
                    i1 = api.android.util.Log.isLoggable(o0, i1);
                    if (i1 == 0) { block = 24; continue; }
                case 20:
                    o1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).encoder;
                    o1 = ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o1).getLayout();
                    arg1 = ((api.ch.qos.logback.core.Layout) o1).doLayout(arg1);
                    api.android.util.Log.d(o0, arg1);
                    block = 24; continue;
                case 21:
                    i1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).checkLoggable;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    i1 = 2;
                    i1 = api.android.util.Log.isLoggable(o0, i1);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).encoder;
                    o1 = ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o1).getLayout();
                    arg1 = ((api.ch.qos.logback.core.Layout) o1).doLayout(arg1);
                    api.android.util.Log.v(o0, arg1);
                case 24:
                    return;
            }
        }
    }

    /** append(Ljava/lang/Object;)V */
    public static void append$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        ((api.ch.qos.logback.classic.android.LogcatAppender) self).append(arg1);
        return;
    }

    /** getCheckLoggable()Z */
    public static int getCheckLoggable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).checkLoggable;
        return i0;
    }

    /** getEncoder()Lch/qos/logback/classic/encoder/PatternLayoutEncoder; */
    public static Object getEncoder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).encoder;
        return o0;
    }

    /** getTag(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object getTag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).tagEncoder;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o0).getLayout();
                    arg1 = ((api.ch.qos.logback.core.Layout) o0).doLayout(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLoggerName();
                case 3:
                    i0 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).checkLoggable;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 23;
                    if (i0 <= i1) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = 22;
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "*";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 6:
                    return arg1;
            }
        }
    }

    /** getTagEncoder()Lch/qos/logback/classic/encoder/PatternLayoutEncoder; */
    public static Object getTagEncoder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).tagEncoder;
        return o0;
    }

    /** setCheckLoggable(Z)V */
    public static void setCheckLoggable(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.android.LogcatAppender) self).checkLoggable = arg1;
        return;
    }

    /** setEncoder(Lch/qos/logback/classic/encoder/PatternLayoutEncoder;)V */
    public static void setEncoder(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.android.LogcatAppender) self).encoder = arg1;
        return;
    }

    /** setTagEncoder(Lch/qos/logback/classic/encoder/PatternLayoutEncoder;)V */
    public static void setTagEncoder(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.android.LogcatAppender) self).tagEncoder = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).encoder;
                    o1 = "].";
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o0).getLayout();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o0 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).tagEncoder;
                    if (o0 == null) { block = 11; continue; }
                case 4:
                    o0 = ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o0).getLayout();
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "No tag layout set for the appender named [";
                case 6:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 7:
                    i1 = (o0 instanceof api.ch.qos.logback.classic.PatternLayout ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    o1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).tagEncoder;
                    o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutEncoderBase) o1).getPattern();
                    o2 = "%nopex";
                    i3 = ((api.java.lang.String) o1).contains(o2);
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).tagEncoder;
                    ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o3).stop();
                    o3 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).tagEncoder;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.ch.qos.logback.core.pattern.PatternLayoutEncoderBase) o3).setPattern(o1);
                    o1 = ((api.ch.qos.logback.classic.android.LogcatAppender) self).tagEncoder;
                    ((api.ch.qos.logback.classic.encoder.PatternLayoutEncoder) o1).start();
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.PatternLayout.class);
                    i1 = 0;
                    o1 = null;
                    ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).setPostCompileProcessor(o1);
                case 11:
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$parent$start();
                    return;
                case 12:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "No layout set for the appender named [";
                    block = 6; continue;
            }
        }
    }
}
