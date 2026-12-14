package lowered.ch.qos.logback.classic.html;

/** ch.qos.logback.classic.html.HTMLLayout */
public final class HTMLLayout {
    public static final String DEFAULT_CONVERSION_PATTERN = "%date%thread%level%logger%mdc%msg";
    /** Lch/qos/logback/core/html/IThrowableRenderer; */
    public Object throwableRenderer;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).$init();
        o0 = "%date%thread%level%logger%mdc%msg";
        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).pattern = o0;
        o0 = api.ch.qos.logback.classic.html.DefaultThrowableRenderer.$allocate();
        ((api.ch.qos.logback.classic.html.DefaultThrowableRenderer) o0).$init();
        ((api.ch.qos.logback.classic.html.HTMLLayout) self).throwableRenderer = o0;
        o0 = api.ch.qos.logback.classic.html.DefaultCssBuilder.$allocate();
        ((api.ch.qos.logback.classic.html.DefaultCssBuilder) o0).$init();
        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).cssBuilder = o0;
        return;
    }

    /** appendEventToBuffer(Ljava/lang/StringBuilder;Lch/qos/logback/core/pattern/Converter;Lch/qos/logback/classic/spi/ILoggingEvent;)V */
    public static void appendEventToBuffer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "<td class=\"";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = ((api.ch.qos.logback.classic.html.HTMLLayout) self).computeConverterName(arg2);
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = "\">";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        arg2 = ((api.ch.qos.logback.core.pattern.Converter) arg2).convert(arg3);
        arg2 = api.ch.qos.logback.core.helpers.Transform.escapeTags(arg2);
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        arg2 = "</td>";
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        arg2 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        return;
    }

    /** computeConverterName(Lch/qos/logback/core/pattern/Converter;)Ljava/lang/String; */
    public static Object computeConverterName(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.ch.qos.logback.classic.pattern.MDCConverter ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.pattern.MDCConverter.class);
                    arg1 = ((api.ch.qos.logback.core.pattern.DynamicConverter) arg1).getFirstOption();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    arg1 = "MDC";
                    return arg1;
                case 4:
                    arg1 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).$parent$computeConverterName(arg1);
                    return arg1;
            }
        }
    }

    /** doLayout(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object doLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).startNewTableIfLimitReached(o0);
                    l1 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).counter;
                    l3 = 1L;
                    l5 = l1 + l3;
                    ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).counter = l5;
                    l1 = l1 & l3;
                    l3 = 0L;
                    i1 = Long.compare(l1, l3);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = 1;
                case 3:
                    o2 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLevel();
                    o2 = ((api.ch.qos.logback.classic.Level) o2).$toString();
                    o3 = api.java.util.Locale.US;
                    o2 = ((api.java.lang.String) o2).toLowerCase(o3);
                    o3 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o4 = "<tr class=\"";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = " odd\">";
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 7; continue;
                case 6:
                    o1 = " even\">";
                    block = 5; continue;
                case 7:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o1 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).head;
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    ((api.ch.qos.logback.classic.html.HTMLLayout) self).appendEventToBuffer(o0, o1, arg1);
                    o1 = ((api.ch.qos.logback.core.pattern.Converter) o1).getNext();
                    block = 8; continue;
                case 10:
                    o1 = "</tr>";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThrowableProxy();
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.ch.qos.logback.classic.html.HTMLLayout) self).throwableRenderer;
                    ((api.ch.qos.logback.core.html.IThrowableRenderer) o1).render(o0, arg1);
                case 12:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** doLayout(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object doLayout$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.html.HTMLLayout) self).doLayout(arg1);
        return arg1;
    }

    /** getDefaultConverterMap()Ljava/util/Map; */
    public static Object getDefaultConverterMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.PatternLayout.defaultConverterMap;
        return o0;
    }

    /** getThrowableRenderer()Lch/qos/logback/core/html/IThrowableRenderer; */
    public static Object getThrowableRenderer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.html.HTMLLayout) self).throwableRenderer;
        return o0;
    }

    /** setThrowableRenderer(Lch/qos/logback/core/html/IThrowableRenderer;)V */
    public static void setThrowableRenderer(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.html.HTMLLayout) self).throwableRenderer = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.html.HTMLLayout) self).throwableRenderer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "ThrowableRender cannot be null.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    block = 3; continue;
                case 2:
                    ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).$parent$start();
                case 3:
                    return;
            }
        }
    }
}
