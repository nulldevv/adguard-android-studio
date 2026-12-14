package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.NestedComplexPropertyIA */
public final class NestedComplexPropertyIA {
    /** Ljava/util/Stack; */
    public Object actionDataStack;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.joran.action.ImplicitAction) self).$init();
        o0 = api.java.util.Stack.$allocate();
        ((api.java.util.Stack) o0).$init();
        ((api.ch.qos.logback.core.joran.action.NestedComplexPropertyIA) self).actionDataStack = o0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "]";
                    o1 = ((api.ch.qos.logback.core.joran.action.NestedComplexPropertyIA) self).actionDataStack;
                    o1 = ((api.java.util.Stack) o1).peek();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.joran.action.IADataForComplexProperty.class);
                    o2 = "class";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o2);
                    arg3 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg3);
                    i2 = 1;
                case 1:
                    try {
                        i3 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg3);
                        if (i3 != 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        o3 = api.ch.qos.logback.core.util.Loader.loadClass(arg3, o3);
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o1).parentBean;
                        o4 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o1).getComplexPropertyName();
                        o5 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o1).getAggregationType();
                        o6 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).getDefaultNestedComponentRegistry();
                        o3 = ((api.ch.qos.logback.core.joran.util.PropertySetter) o3).getClassNameViaImplicitRules(o4, o5, o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (o3 != null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o1).inError = i2;
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        o3 = "Could not find an appropriate class for property [";
                        ((api.java.lang.StringBuilder) arg1).append(o3);
                        ((api.java.lang.StringBuilder) arg1).append(arg2);
                        ((api.java.lang.StringBuilder) arg1).append(o0);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                        return;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        i4 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg3);
                        if (i4 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Assuming default type [";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o5 = ((api.java.lang.Class) o3).getName();
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o5 = "] for [";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(arg2);
                        o5 = "] property";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        i4 = 0;
                        o4 = null;
                        o3 = ((api.java.lang.Class) o3).getConstructor(o4);
                        o3 = ((api.java.lang.reflect.Constructor) o3).newInstance(o4);
                        ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o1).setNestedComplexProperty(o3);
                        o3 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o1).getNestedComplexProperty();
                        i3 = (o3 instanceof api.ch.qos.logback.core.spi.ContextAware ? 1 : 0);
                        if (i3 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o3 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o1).getNestedComplexProperty();
                        o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.core.spi.ContextAware.class);
                        o4 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.spi.ContextAware) o3).setContext(o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o3 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o1).getNestedComplexProperty();
                        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o1).inError = i2;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not create component [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "] of type [";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                case 14:
                    return;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.action.NestedComplexPropertyIA) self).actionDataStack;
                    o0 = ((api.java.util.Stack) o0).pop();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.joran.action.IADataForComplexProperty.class);
                    i1 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).inError;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.ch.qos.logback.core.joran.util.PropertySetter.$allocate();
                    o2 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).getNestedComplexProperty();
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) o1).$init(o2);
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).setContext(o2);
                    o2 = "parent";
                    o3 = ((api.ch.qos.logback.core.joran.util.PropertySetter) o1).computeAggregationType(o2);
                    o4 = api.ch.qos.logback.core.util.AggregationType.AS_COMPLEX_PROPERTY;
                    if (o3 != o4) { block = 4; continue; }
                case 3:
                    o3 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).parentBean;
                    o3 = ((api.ch.qos.logback.core.joran.util.PropertySetter) o3).getObj();
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) o1).setComplexProperty(o2, o3);
                case 4:
                    o1 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).getNestedComplexProperty();
                    i2 = (o1 instanceof api.ch.qos.logback.core.spi.LifeCycle ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    i2 = api.ch.qos.logback.core.joran.spi.NoAutoStartUtil.notMarkedWithNoAutoStart(o1);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.spi.LifeCycle.class);
                    ((api.ch.qos.logback.core.spi.LifeCycle) o1).start();
                case 7:
                    o1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o2 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).getNestedComplexProperty();
                    if (o1 == o2) { block = 10; continue; }
                case 8:
                    arg1 = "The object on the top the of the stack is not the component pushed earlier.";
                case 9:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    block = 15; continue;
                case 10:
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                    arg1 = api.ch.qos.logback.core.joran.action.NestedComplexPropertyIA$1.$SwitchMap$ch$qos$logback$core$util$AggregationType;
                    o1 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).aggregationType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    iA1 = ((int[]) arg1)[i1];
                    i1 = 4;
                    if (iA1 == i1) { block = 14; continue; }
                case 11:
                    i1 = 5;
                    if (iA1 == i1) { block = 13; continue; }
                case 12:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Unexpected aggregationType ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).aggregationType;
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 9; continue;
                case 13:
                    arg1 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).parentBean;
                    o0 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).getNestedComplexProperty();
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) arg1).setComplexProperty(arg2, o0);
                    block = 15; continue;
                case 14:
                    arg1 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).parentBean;
                    o0 = ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).getNestedComplexProperty();
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) arg1).addComplexProperty(arg2, o0);
                case 15:
                    return;
            }
        }
    }

    /** isApplicable(Lch/qos/logback/core/joran/spi/ElementPath;Lorg/xml/sax/Attributes;Lch/qos/logback/core/joran/spi/InterpretationContext;)Z */
    public static int isApplicable(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).peekLast();
                    iA2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg3).isEmpty();
                    i0 = 0;
                    o0 = null;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg3).peekObject();
                    arg3 = api.ch.qos.logback.core.joran.util.PropertySetter.$allocate();
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) arg3).$init(arg2);
                    arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) arg3).setContext(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.util.PropertySetter) arg3).computeAggregationType(arg1);
                    o1 = api.ch.qos.logback.core.joran.action.NestedComplexPropertyIA$1.$SwitchMap$ch$qos$logback$core$util$AggregationType;
                    i2 = ((api.java.lang.Enum) arg2).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 9; continue; }
                case 3:
                    i3 = 2;
                    if (i1 == i3) { block = 9; continue; }
                case 4:
                    i3 = 3;
                    if (i1 == i3) { block = 9; continue; }
                case 5:
                    i3 = 4;
                    if (i1 == i3) { block = 8; continue; }
                case 6:
                    i3 = 5;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "PropertySetter.computeAggregationType returned ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return i0;
                case 8:
                    o0 = api.ch.qos.logback.core.joran.action.IADataForComplexProperty.$allocate();
                    ((api.ch.qos.logback.core.joran.action.IADataForComplexProperty) o0).$init(arg3, arg2, arg1);
                    arg1 = ((api.ch.qos.logback.core.joran.action.NestedComplexPropertyIA) self).actionDataStack;
                    ((api.java.util.Stack) arg1).push(o0);
                    return i2;
                case 9:
                    return i0;
            }
        }
    }
}
