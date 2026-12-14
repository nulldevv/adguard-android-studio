package lowered.ch.qos.logback.core.html;

/** ch.qos.logback.core.html.HTMLLayoutBase */
public abstract class HTMLLayoutBase {
    public long counter;
    /** Lch/qos/logback/core/html/CssBuilder; */
    public Object cssBuilder;
    /** Lch/qos/logback/core/pattern/Converter; */
    public Object head;
    public String pattern;
    public String title;

    /** getDefaultConverterMap()Ljava/util/Map; */
    public abstract Object getDefaultConverterMap();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        ((api.ch.qos.logback.core.LayoutBase) self).$init();
        o0 = "Logback Log Messages";
        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).title = o0;
        l0 = 0L;
        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).counter = l0;
        return;
    }

    /** buildHeaderRowForTable(Ljava/lang/StringBuilder;)V */
    public static void buildHeaderRowForTable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).head;
                    o1 = "<tr class=\"header\">";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).computeConverterName(o0);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.ch.qos.logback.core.pattern.Converter) o0).getNext();
                    block = 1; continue;
                case 4:
                    o1 = "<td class=\"";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).computeConverterName(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = "\">";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).computeConverterName(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = "</td>";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    block = 3; continue;
                case 5:
                    o0 = "</tr>";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return;
            }
        }
    }

    /** computeConverterName(Lch/qos/logback/core/pattern/Converter;)Ljava/lang/String; */
    public static Object computeConverterName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    o0 = "Converter";
                    i0 = ((api.java.lang.String) arg1).indexOf(o0);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i0);
                    return arg1;
            }
        }
    }

    /** getContentType()Ljava/lang/String; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = "text/html";
        return o0;
    }

    /** getCssBuilder()Lch/qos/logback/core/html/CssBuilder; */
    public static Object getCssBuilder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).cssBuilder;
        return o0;
    }

    /** getEffectiveConverterMap()Ljava/util/Map; */
    public static Object getEffectiveConverterMap(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).getDefaultConverterMap();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.Map) o0).putAll(o1);
                case 2:
                    o1 = ((api.ch.qos.logback.core.LayoutBase) self).getContext();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o2 = "PATTERN_RULE_REGISTRY";
                    o1 = ((api.ch.qos.logback.core.Context) o1).getObject(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.Map) o0).putAll(o1);
                case 5:
                    return o0;
            }
        }
    }

    /** getFileFooter()Ljava/lang/String; */
    public static Object getFileFooter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "</body></html>";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** getFileHeader()Ljava/lang/String; */
    public static Object getFileHeader(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Strict//EN\"";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd\">";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = "<html>";
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = "  <head>";
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = "    <title>";
        ((api.java.lang.StringBuilder) o0).append(o2);
        o2 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).title;
        ((api.java.lang.StringBuilder) o0).append(o2);
        o2 = "</title>";
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).cssBuilder;
        ((api.ch.qos.logback.core.html.CssBuilder) o2).addCss(o0);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = "  </head>";
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = "<body>";
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** getPattern()Ljava/lang/String; */
    public static Object getPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).pattern;
        return o0;
    }

    /** getPresentationFooter()Ljava/lang/String; */
    public static Object getPresentationFooter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "</table>";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** getPresentationHeader()Ljava/lang/String; */
    public static Object getPresentationHeader(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "<hr/>";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = "<p>Log session start time ";
        ((api.java.lang.StringBuilder) o0).append(o2);
        o2 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o2).$init();
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o2 = "</p><p></p>";
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = "<table cellspacing=\"0\">";
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).buildHeaderRowForTable(o0);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** getTitle()Ljava/lang/String; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).title;
        return o0;
    }

    /** setCssBuilder(Lch/qos/logback/core/html/CssBuilder;)V */
    public static void setCssBuilder(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).cssBuilder = arg1;
        return;
    }

    /** setPattern(Ljava/lang/String;)V */
    public static void setPattern(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).pattern = arg1;
        return;
    }

    /** setTitle(Ljava/lang/String;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).title = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.ch.qos.logback.core.pattern.parser.Parser.$allocate();
                        o1 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).pattern;
                        ((api.ch.qos.logback.core.pattern.parser.Parser) o0).$init(o1);
                        o1 = ((api.ch.qos.logback.core.LayoutBase) self).getContext();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                        o1 = ((api.ch.qos.logback.core.pattern.parser.Parser) o0).parse();
                        o2 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).getEffectiveConverterMap();
                        o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) o0).compile(o1, o2);
                        ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).head = o0;
                        api.ch.qos.logback.core.pattern.ConverterUtil.startConverters(o0);
                    } catch (caught.api.ch.qos.logback.core.spi.ScanException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    i0 = 1;
                    ((api.ch.qos.logback.core.LayoutBase) self).started = i0;
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = "Incorrect pattern found";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                case 3:
                    return;
            }
        }
    }

    /** startNewTableIfLimitReached(Ljava/lang/StringBuilder;)V */
    public static void startNewTableIfLimitReached(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).counter;
                    l2 = 10000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).counter = l0;
                    o0 = "</table>";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o1 = "<p></p>";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = "<table cellspacing=\"0\">";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.ch.qos.logback.core.html.HTMLLayoutBase) self).buildHeaderRowForTable(arg1);
                case 2:
                    return;
            }
        }
    }
}
