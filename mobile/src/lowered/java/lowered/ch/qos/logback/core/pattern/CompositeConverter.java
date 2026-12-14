package lowered.ch.qos.logback.core.pattern;

/** ch.qos.logback.core.pattern.CompositeConverter */
public abstract class CompositeConverter {
    /** Lch/qos/logback/core/pattern/Converter; */
    public Object childConverter;

    /** transform(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String; */
    public abstract String transform(Object arg1, String arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.pattern.DynamicConverter) self).$init();
        return;
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.pattern.CompositeConverter) self).childConverter;
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.ch.qos.logback.core.pattern.Converter) o1).write(o0, arg1);
                    o1 = ((api.ch.qos.logback.core.pattern.Converter) o1).next;
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.ch.qos.logback.core.pattern.CompositeConverter) self).transform(arg1, o0);
                    return arg1;
            }
        }
    }

    /** getChildConverter()Lch/qos/logback/core/pattern/Converter; */
    public static Object getChildConverter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.CompositeConverter) self).childConverter;
        return o0;
    }

    /** setChildConverter(Lch/qos/logback/core/pattern/Converter;)V */
    public static void setChildConverter(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.CompositeConverter) self).childConverter = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "CompositeConverter<";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.pattern.FormattingConverter) self).formattingInfo;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                case 2:
                    o1 = ((api.ch.qos.logback.core.pattern.CompositeConverter) self).childConverter;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ", children: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.pattern.CompositeConverter) self).childConverter;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                case 4:
                    o1 = ">";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
