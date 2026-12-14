package lowered.ch.qos.logback.core.pattern;

/** ch.qos.logback.core.pattern.PatternLayoutBase */
public abstract class PatternLayoutBase {
    public static final int INTIAL_STRING_BUILDER_SIZE = 256;
    /** Lch/qos/logback/core/pattern/Converter; */
    public Object head;
    /** Ljava/util/Map; */
    public Object instanceConverterMap;
    public boolean outputPatternAsHeader;
    public String pattern;
    /** Lch/qos/logback/core/pattern/PostCompileProcessor; */
    public Object postCompileProcessor;

    /** getDefaultConverterMap()Ljava/util/Map; */
    public abstract Object getDefaultConverterMap();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.LayoutBase) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).instanceConverterMap = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).outputPatternAsHeader = i0;
        return;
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
                    o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).getDefaultConverterMap();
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
                    o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).instanceConverterMap;
                    ((api.java.util.Map) o0).putAll(o1);
                    return o0;
            }
        }
    }

    /** getInstanceConverterMap()Ljava/util/Map; */
    public static Object getInstanceConverterMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).instanceConverterMap;
        return o0;
    }

    /** getPattern()Ljava/lang/String; */
    public static Object getPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).pattern;
        return o0;
    }

    /** getPresentationHeader()Ljava/lang/String; */
    public static Object getPresentationHeader(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).outputPatternAsHeader;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).getPresentationHeaderPrefix();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).pattern;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.LayoutBase) self).$parent$getPresentationHeader();
                    return o0;
            }
        }
    }

    /** getPresentationHeaderPrefix()Ljava/lang/String; */
    public static Object getPresentationHeaderPrefix(Object self) throws Throwable {
        Object o0 = null;
        o0 = "";
        return o0;
    }

    /** isOutputPatternAsHeader()Z */
    public static int isOutputPatternAsHeader(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).outputPatternAsHeader;
        return i0;
    }

    /** setContextForConverters(Lch/qos/logback/core/pattern/Converter;)V */
    public static void setContextForConverters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.LayoutBase) self).getContext();
        api.ch.qos.logback.core.pattern.ConverterUtil.setContextForConverters(o0, arg1);
        return;
    }

    /** setOutputPatternAsHeader(Z)V */
    public static void setOutputPatternAsHeader(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).outputPatternAsHeader = arg1;
        return;
    }

    /** setPattern(Ljava/lang/String;)V */
    public static void setPattern(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).pattern = arg1;
        return;
    }

    /** setPostCompileProcessor(Lch/qos/logback/core/pattern/PostCompileProcessor;)V */
    public static void setPostCompileProcessor(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).postCompileProcessor = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).pattern;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    i0 = ((api.java.lang.String) o0).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    try {
                        o0 = api.ch.qos.logback.core.pattern.parser.Parser.$allocate();
                        o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).pattern;
                        ((api.ch.qos.logback.core.pattern.parser.Parser) o0).$init(o1);
                        o1 = ((api.ch.qos.logback.core.LayoutBase) self).getContext();
                        if (o1 == null) { block = 6; continue; }
                    } catch (caught.api.ch.qos.logback.core.spi.ScanException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.ch.qos.logback.core.LayoutBase) self).getContext();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                        block = 6; continue;
                    } catch (caught.api.ch.qos.logback.core.spi.ScanException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.ch.qos.logback.core.spi.ScanException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.ch.qos.logback.core.pattern.parser.Parser) o0).parse();
                        o2 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).getEffectiveConverterMap();
                        o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) o0).compile(o1, o2);
                        ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).head = o0;
                        o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).postCompileProcessor;
                        if (o1 == null) { block = 8; continue; }
                    } catch (caught.api.ch.qos.logback.core.spi.ScanException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.pattern.PostCompileProcessor) o1).process(o2, o0);
                    } catch (caught.api.ch.qos.logback.core.spi.ScanException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.ch.qos.logback.core.LayoutBase) self).getContext();
                        o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).head;
                        api.ch.qos.logback.core.pattern.ConverterUtil.setContextForConverters(o0, o1);
                        o0 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).head;
                        api.ch.qos.logback.core.pattern.ConverterUtil.startConverters(o0);
                        ((api.ch.qos.logback.core.LayoutBase) self).$parent$start();
                    } catch (caught.api.ch.qos.logback.core.spi.ScanException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = ((api.ch.qos.logback.core.LayoutBase) self).getContext();
                    o1 = ((api.ch.qos.logback.core.Context) o1).getStatusManager();
                    o2 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to parse pattern \"";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).getPattern();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = "\".";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o2).$init(o3, self, o0);
                    ((api.ch.qos.logback.core.status.StatusManager) o1).add(o2);
                case 11:
                    return;
                case 12:
                    o0 = "Empty or null pattern.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "(\"";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).getPattern();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** writeLoopOnConverters(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object writeLoopOnConverters(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 256;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) self).head;
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.ch.qos.logback.core.pattern.Converter) o1).write(o0, arg1);
                    o1 = ((api.ch.qos.logback.core.pattern.Converter) o1).getNext();
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }
}
