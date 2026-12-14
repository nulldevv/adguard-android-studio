package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.DefinePropertyAction */
public final class DefinePropertyAction {
    /** Lch/qos/logback/core/spi/PropertyDefiner; */
    public Object definer;
    public boolean inError;
    public String propertyName;
    /** Lch/qos/logback/core/joran/action/ActionUtil$Scope; */
    public Object scope;
    public String scopeStr;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).scopeStr = o0;
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).scope = o0;
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).propertyName = o0;
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).definer = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).inError = i0;
                    o0 = "name";
                    o0 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).propertyName = o0;
                    o0 = "scope";
                    o0 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).scopeStr = o0;
                    o0 = api.ch.qos.logback.core.joran.action.ActionUtil.stringToScope(o0);
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).scope = o0;
                    o0 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).propertyName;
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    o1 = "] line ";
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Missing property name for property definer. Near [";
                case 2:
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    iA1 = ((api.ch.qos.logback.core.joran.action.Action) self).getLineNumber(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).inError = i2;
                    return;
                case 3:
                    o0 = "class";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg3);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Missing class name for property definer. Near [";
                    block = 2; continue;
                case 5:
                    try {
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        o0 = "About to instantiate property definer of type [";
                        ((api.java.lang.StringBuilder) arg2).append(o0);
                        ((api.java.lang.StringBuilder) arg2).append(arg3);
                        o0 = "]";
                        ((api.java.lang.StringBuilder) arg2).append(o0);
                        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                        arg2 = api.ch.qos.logback.core.spi.PropertyDefiner.class;
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        arg2 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(arg3, arg2, o0);
                        arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.core.spi.PropertyDefiner.class);
                        ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).definer = arg2;
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.spi.ContextAware) arg2).setContext(o0);
                        arg2 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).definer;
                        i0 = (arg2 instanceof api.ch.qos.logback.core.spi.LifeCycle ? 1 : 0);
                        if (i0 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.core.spi.LifeCycle.class);
                        ((api.ch.qos.logback.core.spi.LifeCycle) arg2).start();
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).definer;
                        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    return;
                case 10:
                    ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).inError = i2;
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Could not create an PropertyDefiner of type [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = "].";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                    arg2 = api.ch.qos.logback.core.joran.spi.ActionException.$allocate();
                    ((api.ch.qos.logback.core.joran.spi.ActionException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).inError;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o0 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).definer;
                    if (arg2 == o0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "The object at the of the stack is not the property definer for property named [";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).propertyName;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = "] pushed earlier.";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 6; continue;
                case 4:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Popping property definer for property named [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).propertyName;
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = "] from the object stack";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                    arg2 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).definer;
                    arg2 = ((api.ch.qos.logback.core.spi.PropertyDefiner) arg2).getPropertyValue();
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).propertyName;
                    o1 = ((api.ch.qos.logback.core.joran.action.DefinePropertyAction) self).scope;
                    api.ch.qos.logback.core.joran.action.ActionUtil.setProperty(arg1, o0, arg2, o1);
                case 6:
                    return;
            }
        }
    }
}
