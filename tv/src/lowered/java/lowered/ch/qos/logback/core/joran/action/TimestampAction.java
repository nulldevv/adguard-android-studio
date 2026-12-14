package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.TimestampAction */
public final class TimestampAction {
    public static String CONTEXT_BIRTH;
    public static String DATE_PATTERN_ATTRIBUTE;
    public static String TIME_REFERENCE_ATTRIBUTE;
    public boolean inError;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.action.TimestampAction) self).inError = i0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "key";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "Attribute named [key] cannot be empty";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    ((api.ch.qos.logback.core.joran.action.TimestampAction) self).inError = i1;
                case 2:
                    o0 = api.ch.qos.logback.core.joran.action.TimestampAction.DATE_PATTERN_ATTRIBUTE;
                    o0 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    i2 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Attribute named [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = api.ch.qos.logback.core.joran.action.TimestampAction.DATE_PATTERN_ATTRIBUTE;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "] cannot be empty";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o2);
                    ((api.ch.qos.logback.core.joran.action.TimestampAction) self).inError = i1;
                case 4:
                    o1 = api.ch.qos.logback.core.joran.action.TimestampAction.TIME_REFERENCE_ATTRIBUTE;
                    o1 = ((api.org.xml.sax.Attributes) arg3).getValue(o1);
                    o2 = api.ch.qos.logback.core.joran.action.TimestampAction.CONTEXT_BIRTH;
                    i1 = ((api.java.lang.String) o2).equalsIgnoreCase(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = "Using context birth as time reference.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    l1 = ((api.ch.qos.logback.core.Context) o1).getBirthTime();
                    block = 7; continue;
                case 6:
                    l1 = api.java.lang.System.currentTimeMillis();
                    o3 = "Using current interpretation time, i.e. now, as time reference.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o3);
                case 7:
                    i3 = ((api.ch.qos.logback.core.joran.action.TimestampAction) self).inError;
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o3 = "scope";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o3);
                    arg3 = api.ch.qos.logback.core.joran.action.ActionUtil.stringToScope(arg3);
                    o3 = api.ch.qos.logback.core.util.CachingDateFormatter.$allocate();
                    ((api.ch.qos.logback.core.util.CachingDateFormatter) o3).$init(o0);
                    o0 = ((api.ch.qos.logback.core.util.CachingDateFormatter) o3).format(l1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Adding property to the context with key=\"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o2 = "\" and value=\"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "\" to the ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    o2 = " scope";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    api.ch.qos.logback.core.joran.action.ActionUtil.setProperty(arg1, arg2, o0, arg3);
                    return;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }
}
