package lowered.ch.qos.logback.classic.net;

/** ch.qos.logback.classic.net.SMTPAppender */
public final class SMTPAppender {
    public static final String DEFAULT_SUBJECT_PATTERN = "%logger{20} - %m";
    public boolean includeCallerData;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.net.SMTPAppender) self).includeCallerData = i0;
        return;
    }

    /** <init>(Lch/qos/logback/core/boolex/EventEvaluator;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.net.SMTPAppender) self).includeCallerData = i0;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).eventEvaluator = arg1;
        return;
    }

    /** eventMarksEndOfLife(Lch/qos/logback/classic/spi/ILoggingEvent;)Z */
    public static int eventMarksEndOfLife(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMarker();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = api.ch.qos.logback.classic.ClassicConstants.FINALIZE_SESSION_MARKER;
                    iA1 = ((api.r8.Marker) arg1).n(o0);
                    return iA1;
            }
        }
    }

    /** eventMarksEndOfLife(Ljava/lang/Object;)Z */
    public static int eventMarksEndOfLife$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        iA1 = ((api.ch.qos.logback.classic.net.SMTPAppender) self).eventMarksEndOfLife(arg1);
        return iA1;
    }

    /** fillBuffer(Lch/qos/logback/core/helpers/CyclicBuffer;Ljava/lang/StringBuffer;)V */
    public static void fillBuffer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) arg1).get();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
                    o3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout;
                    o2 = ((api.ch.qos.logback.core.Layout) o3).doLayout(o2);
                    ((api.java.lang.StringBuffer) arg2).append(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** isIncludeCallerData()Z */
    public static int isIncludeCallerData(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.net.SMTPAppender) self).includeCallerData;
        return i0;
    }

    /** makeNewToPatternLayout(Ljava/lang/String;)Lch/qos/logback/classic/PatternLayout; */
    public static Object makeNewToPatternLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.ch.qos.logback.classic.PatternLayout.$allocate();
        ((api.ch.qos.logback.classic.PatternLayout) o0).$init();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "%nopex";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).setPattern(arg1);
        return o0;
    }

    /** makeNewToPatternLayout(Ljava/lang/String;)Lch/qos/logback/core/pattern/PatternLayoutBase; */
    public static Object makeNewToPatternLayout$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.classic.net.SMTPAppender) self).makeNewToPatternLayout(arg1);
        return arg1;
    }

    /** makeSubjectLayout(Ljava/lang/String;)Lch/qos/logback/core/Layout; */
    public static Object makeSubjectLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "%logger{20} - %m";
                case 2:
                    o0 = api.ch.qos.logback.classic.PatternLayout.$allocate();
                    ((api.ch.qos.logback.classic.PatternLayout) o0).$init();
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                    ((api.ch.qos.logback.core.LayoutBase) o0).setContext(o1);
                    ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).setPattern(arg1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).setPostCompileProcessor(arg1);
                    ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).start();
                    return o0;
            }
        }
    }

    /** setIncludeCallerData(Z)V */
    public static void setIncludeCallerData(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.SMTPAppender) self).includeCallerData = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).eventEvaluator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.classic.boolex.OnErrorEvaluator.$allocate();
                    ((api.ch.qos.logback.classic.boolex.OnErrorEvaluator) o0).$init();
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                    o1 = "onError";
                    ((api.ch.qos.logback.core.boolex.EventEvaluatorBase) o0).setName(o1);
                    ((api.ch.qos.logback.core.boolex.EventEvaluatorBase) o0).start();
                    ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).eventEvaluator = o0;
                case 2:
                    ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).$parent$start();
                    return;
            }
        }
    }

    /** subAppend(Lch/qos/logback/core/helpers/CyclicBuffer;Lch/qos/logback/classic/spi/ILoggingEvent;)V */
    public static void subAppend(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.net.SMTPAppender) self).includeCallerData;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg2).getCallerData();
                case 2:
                    ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg2).prepareForDeferredProcessing();
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) arg1).add(arg2);
                    return;
            }
        }
    }

    /** subAppend(Lch/qos/logback/core/helpers/CyclicBuffer;Ljava/lang/Object;)V */
    public static void subAppend$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        ((api.ch.qos.logback.classic.net.SMTPAppender) self).subAppend(arg1, arg2);
        return;
    }
}
