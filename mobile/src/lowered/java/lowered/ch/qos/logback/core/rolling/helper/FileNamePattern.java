package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.FileNamePattern */
public final class FileNamePattern {
    /** Ljava/util/Map; */
    public static Object CONVERTER_MAP;
    /** Lch/qos/logback/core/pattern/Converter; */
    public Object headTokenConverter;
    public String pattern;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.ch.qos.logback.core.rolling.helper.FileNamePattern.CONVERTER_MAP = o0;
        o1 = api.ch.qos.logback.core.rolling.helper.IntegerTokenConverter.class;
        o1 = ((api.java.lang.Class) o1).getName();
        o2 = "i";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.ch.qos.logback.core.rolling.helper.DateTokenConverter.class;
        o1 = ((api.java.lang.Class) o1).getName();
        o2 = "d";
        ((api.java.util.Map) o0).put(o2, o1);
        return;
    }

    /** <init>(Ljava/lang/String;Lch/qos/logback/core/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        arg1 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.slashify(arg1);
        ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).setPattern(arg1);
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).setContext(arg2);
        ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).parse();
        arg1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).headTokenConverter;
        api.ch.qos.logback.core.pattern.ConverterUtil.startConverters(arg1);
        return;
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).headTokenConverter;
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.ch.qos.logback.core.pattern.Converter) o1).convert(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.ch.qos.logback.core.pattern.Converter) o1).getNext();
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** convertInt(I)Ljava/lang/String; */
    public static Object convertInt(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        oA1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).convert(oA1);
        return oA1;
    }

    /** convertMultipleArguments([Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convertMultipleArguments(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).headTokenConverter;
                case 1:
                    if (o1 == null) { block = 10; continue; }
                case 2:
                    i2 = (o1 instanceof api.ch.qos.logback.core.rolling.helper.MonoTypedConverter ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 3:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.rolling.helper.MonoTypedConverter.class);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i4 = 0;
                    o4 = null;
                case 4:
                    if (i4 >= i3) { block = 9; continue; }
                case 5:
                    o5 = ((Object[]) arg1)[i4];
                    i6 = ((api.ch.qos.logback.core.rolling.helper.MonoTypedConverter) o2).isApplicable(o5);
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.ch.qos.logback.core.pattern.Converter) o1).convert(o5);
                    ((api.java.lang.StringBuilder) o0).append(o5);
                case 7:
                    i4 = i4 + 1;
                    block = 4; continue;
                case 8:
                    o2 = ((api.ch.qos.logback.core.pattern.Converter) o1).convert(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 9:
                    o1 = ((api.ch.qos.logback.core.pattern.Converter) o1).getNext();
                    block = 1; continue;
                case 10:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.lang.Object) self).$getClass();
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.rolling.helper.FileNamePattern.class);
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).pattern;
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) arg1).pattern;
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    return i1;
                case 9:
                    iA1 = ((api.java.lang.String) o2).$equals(arg1);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    return i0;
            }
        }
    }

    /** escapeRightParantesis(Ljava/lang/String;)Ljava/lang/String; */
    public static Object escapeRightParantesis(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).pattern;
        o0 = ")";
        o1 = "\\)";
        arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
        return arg1;
    }

    /** getIntegerTokenConverter()Lch/qos/logback/core/rolling/helper/IntegerTokenConverter; */
    public static Object getIntegerTokenConverter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).headTokenConverter;
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i1 = (o0 instanceof api.ch.qos.logback.core.rolling.helper.IntegerTokenConverter ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.rolling.helper.IntegerTokenConverter.class);
                    return o0;
                case 4:
                    o0 = ((api.ch.qos.logback.core.pattern.Converter) o0).getNext();
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getPattern()Ljava/lang/String; */
    public static Object getPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).pattern;
        return o0;
    }

    /** getPrimaryDateTokenConverter()Lch/qos/logback/core/rolling/helper/DateTokenConverter; */
    public static Object getPrimaryDateTokenConverter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).headTokenConverter;
                case 1:
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i1 = (o0 instanceof api.ch.qos.logback.core.rolling.helper.DateTokenConverter ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.rolling.helper.DateTokenConverter.class);
                    i2 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o1).isPrimary();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = ((api.ch.qos.logback.core.pattern.Converter) o0).getNext();
                    block = 1; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** hasIntegerTokenCOnverter()Z */
    public static int hasIntegerTokenCOnverter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).getIntegerTokenConverter();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).pattern;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i1 = 31;
                    i1 = i1 + i0;
                    return i1;
            }
        }
    }

    /** parse()V */
    public static void parse(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).pattern;
                        o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).escapeRightParantesis(o0);
                        o1 = api.ch.qos.logback.core.pattern.parser.Parser.$allocate();
                        o2 = api.ch.qos.logback.core.pattern.util.AlmostAsIsEscapeUtil.$allocate();
                        ((api.ch.qos.logback.core.pattern.util.AlmostAsIsEscapeUtil) o2).$init();
                        ((api.ch.qos.logback.core.pattern.parser.Parser) o1).$init(o0, o2);
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).setContext(o0);
                        o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) o1).parse();
                        o2 = api.ch.qos.logback.core.rolling.helper.FileNamePattern.CONVERTER_MAP;
                        o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) o1).compile(o0, o2);
                        ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).headTokenConverter = o0;
                    } catch (caught.api.ch.qos.logback.core.spi.ScanException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to parse pattern \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).pattern;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "\".";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                case 3:
                    return;
            }
        }
    }

    /** setPattern(Ljava/lang/String;)V */
    public static void setPattern(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    o0 = "//";
                    o1 = "/";
                    arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
                    ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).pattern = arg1;
                case 2:
                    return;
            }
        }
    }

    /** toRegex()Ljava/lang/String; */
    public static Object toRegex(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).toRegex(i0, i0);
        return o0;
    }

    /** toRegex(ZZ)Ljava/lang/String; */
    public static Object toRegex$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).headTokenConverter;
                case 1:
                    if (o1 == null) { block = 16; continue; }
                case 2:
                    i2 = (o1 instanceof api.ch.qos.logback.core.pattern.LiteralConverter ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    o2 = ((api.ch.qos.logback.core.pattern.Converter) o1).convert(o2);
                case 4:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 15; continue;
                case 5:
                    i2 = (o1 instanceof api.ch.qos.logback.core.rolling.helper.IntegerTokenConverter ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 6:
                    if (arg2 == 0) { block = 9; continue; }
                case 7:
                    o2 = "(\\d+)";
                case 8:
                    o2 = api.ch.qos.logback.core.rolling.helper.FileFinder.regexEscapePath(o2);
                    block = 4; continue;
                case 9:
                    o2 = "\\d+";
                    block = 8; continue;
                case 10:
                    i2 = (o1 instanceof api.ch.qos.logback.core.rolling.helper.DateTokenConverter ? 1 : 0);
                    if (i2 == 0) { block = 15; continue; }
                case 11:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.rolling.helper.DateTokenConverter.class);
                    if (arg1 == 0) { block = 14; continue; }
                case 12:
                    i3 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o2).isPrimary();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "(";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o2 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o2).toRegex();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 8; continue;
                case 14:
                    o2 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o2).toRegex();
                    block = 8; continue;
                case 15:
                    o1 = ((api.ch.qos.logback.core.pattern.Converter) o1).getNext();
                    block = 1; continue;
                case 16:
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA1;
            }
        }
    }

    /** toRegexForFixedDate(Ljava/util/Date;)Ljava/lang/String; */
    public static Object toRegexForFixedDate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).headTokenConverter;
                case 1:
                    if (o1 == null) { block = 13; continue; }
                case 2:
                    i2 = (o1 instanceof api.ch.qos.logback.core.pattern.LiteralConverter ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    o2 = ((api.ch.qos.logback.core.pattern.Converter) o1).convert(o2);
                case 4:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 12; continue;
                case 5:
                    i2 = (o1 instanceof api.ch.qos.logback.core.rolling.helper.IntegerTokenConverter ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = "(\\d+)";
                case 7:
                    o2 = api.ch.qos.logback.core.rolling.helper.FileFinder.regexEscapePath(o2);
                    block = 4; continue;
                case 8:
                    i2 = (o1 instanceof api.ch.qos.logback.core.rolling.helper.DateTokenConverter ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.rolling.helper.DateTokenConverter.class);
                    i3 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o2).isPrimary();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.ch.qos.logback.core.pattern.Converter) o1).convert(arg1);
                    block = 4; continue;
                case 11:
                    o2 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o2).toRegex();
                    block = 7; continue;
                case 12:
                    o1 = ((api.ch.qos.logback.core.pattern.Converter) o1).getNext();
                    block = 1; continue;
                case 13:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) self).pattern;
        return o0;
    }
}
