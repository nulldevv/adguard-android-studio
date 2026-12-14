package lowered.ch.qos.logback.core.pattern.parser;

/** ch.qos.logback.core.pattern.parser.Compiler */
public final class Compiler {
    /** Ljava/util/Map; */
    public Object converterMap;
    /** Lch/qos/logback/core/pattern/Converter; */
    public Object head;
    /** Lch/qos/logback/core/pattern/Converter; */
    public Object tail;
    /** Lch/qos/logback/core/pattern/parser/Node; */
    public Object top;

    /** <init>(Lch/qos/logback/core/pattern/parser/Node;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        ((api.ch.qos.logback.core.pattern.parser.Compiler) self).top = arg1;
        ((api.ch.qos.logback.core.pattern.parser.Compiler) self).converterMap = arg2;
        return;
    }

    /** addToList(Lch/qos/logback/core/pattern/Converter;)V */
    public static void addToList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Compiler) self).head;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.pattern.parser.Compiler) self).tail = arg1;
                    ((api.ch.qos.logback.core.pattern.parser.Compiler) self).head = arg1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Compiler) self).tail;
                    ((api.ch.qos.logback.core.pattern.Converter) o0).setNext(arg1);
                    ((api.ch.qos.logback.core.pattern.parser.Compiler) self).tail = arg1;
                case 3:
                    return;
            }
        }
    }

    /** compile()Lch/qos/logback/core/pattern/Converter; */
    public static Object compile(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.pattern.parser.Compiler) self).tail = o0;
                    ((api.ch.qos.logback.core.pattern.parser.Compiler) self).head = o0;
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Compiler) self).top;
                case 1:
                    if (o0 == null) { block = 15; continue; }
                case 2:
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Node) o0).type;
                    if (i1 == 0) { block = 13; continue; }
                case 3:
                    i2 = 1;
                    o3 = "]";
                    o4 = "%PARSER_ERROR[";
                    if (i1 == i2) { block = 10; continue; }
                case 4:
                    i2 = 2;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    block = 14; continue;
                case 6:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.pattern.parser.CompositeNode.class);
                    o2 = ((api.ch.qos.logback.core.pattern.parser.Compiler) self).createCompositeConverter(o1);
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o5 = "Failed to create converter for [%";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o5 = ((api.ch.qos.logback.core.pattern.parser.Node) o1).getValue();
                    ((api.java.lang.StringBuilder) o2).append$2(o5);
                    o5 = "] keyword";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o2);
                    o2 = api.ch.qos.logback.core.pattern.LiteralConverter.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Node) o1).getValue();
                    ((api.java.lang.StringBuilder) o5).append$2(o1);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.ch.qos.logback.core.pattern.LiteralConverter) o2).$init(o1);
                case 8:
                    ((api.ch.qos.logback.core.pattern.parser.Compiler) self).addToList(o2);
                    block = 14; continue;
                case 9:
                    o3 = ((api.ch.qos.logback.core.pattern.parser.FormattingNode) o1).getFormatInfo();
                    ((api.ch.qos.logback.core.pattern.FormattingConverter) o2).setFormattingInfo(o3);
                    o3 = ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) o1).getOptions();
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) o2).setOptionList(o3);
                    o3 = api.ch.qos.logback.core.pattern.parser.Compiler.$allocate();
                    o1 = ((api.ch.qos.logback.core.pattern.parser.CompositeNode) o1).getChildNode();
                    o4 = ((api.ch.qos.logback.core.pattern.parser.Compiler) self).converterMap;
                    ((api.ch.qos.logback.core.pattern.parser.Compiler) o3).$init(o1, o4);
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o3).setContext(o1);
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Compiler) o3).compile();
                    ((api.ch.qos.logback.core.pattern.CompositeConverter) o2).setChildConverter(o1);
                    block = 8; continue;
                case 10:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode.class);
                    o2 = ((api.ch.qos.logback.core.pattern.parser.Compiler) self).createConverter(o1);
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    o3 = ((api.ch.qos.logback.core.pattern.parser.FormattingNode) o1).getFormatInfo();
                    ((api.ch.qos.logback.core.pattern.FormattingConverter) o2).setFormattingInfo(o3);
                    o1 = ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) o1).getOptions();
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) o2).setOptionList(o1);
                    block = 8; continue;
                case 12:
                    o2 = api.ch.qos.logback.core.pattern.LiteralConverter.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.ch.qos.logback.core.pattern.parser.Node) o1).getValue();
                    ((api.java.lang.StringBuilder) o5).append$2(o4);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.ch.qos.logback.core.pattern.LiteralConverter) o2).$init(o3);
                    o3 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "[";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Node) o1).getValue();
                    ((api.java.lang.StringBuilder) o4).append$2(o1);
                    o1 = "] is not a valid conversion word";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o3).$init(o1, self);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(o3);
                    block = 8; continue;
                case 13:
                    o1 = api.ch.qos.logback.core.pattern.LiteralConverter.$allocate();
                    o2 = ((api.ch.qos.logback.core.pattern.parser.Node) o0).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.ch.qos.logback.core.pattern.LiteralConverter) o1).$init(o2);
                    ((api.ch.qos.logback.core.pattern.parser.Compiler) self).addToList(o1);
                case 14:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Node) o0).next;
                    block = 1; continue;
                case 15:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Compiler) self).head;
                    return o0;
            }
        }
    }

    /** createCompositeConverter(Lch/qos/logback/core/pattern/parser/CompositeNode;)Lch/qos/logback/core/pattern/CompositeConverter; */
    public static Object createCompositeConverter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.Node) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Compiler) self).converterMap;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 0;
                    o1 = null;
                    o2 = "]";
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o3 = api.ch.qos.logback.core.pattern.CompositeConverter.class;
                        o4 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        o3 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(o0, o3, o4);
                        o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.core.pattern.CompositeConverter.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o3;
                case 3:
                    o3 = caughtError;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Failed to instantiate converter class [";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = "] as a composite converter for keyword [";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, o3);
                    return o1;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "There is no conversion class registered for composite conversion word [";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return o1;
            }
        }
    }

    /** createConverter(Lch/qos/logback/core/pattern/parser/SimpleKeywordNode;)Lch/qos/logback/core/pattern/DynamicConverter; */
    public static Object createConverter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.Node) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Compiler) self).converterMap;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 0;
                    o1 = null;
                    o2 = "]";
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o3 = api.ch.qos.logback.core.pattern.DynamicConverter.class;
                        o4 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        o3 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(o0, o3, o4);
                        o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.core.pattern.DynamicConverter.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o3;
                case 3:
                    o3 = caughtError;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Failed to instantiate converter class [";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = "] for keyword [";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, o3);
                    return o1;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "There is no conversion class registered for conversion word [";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return o1;
            }
        }
    }
}
