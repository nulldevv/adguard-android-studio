package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.InterpretationContext */
public final class InterpretationContext {
    /** Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry; */
    public Object defaultNestedComponentRegistry;
    /** Lch/qos/logback/core/joran/spi/Interpreter; */
    public Object joranInterpreter;
    /** Ljava/util/List; */
    public Object listenerList;
    /** Ljava/util/Map; */
    public Object objectMap;
    /** Ljava/util/Stack; */
    public Object objectStack;
    /** Ljava/util/Map; */
    public Object propertiesMap;

    /** <init>(Lch/qos/logback/core/Context;Lch/qos/logback/core/joran/spi/Interpreter;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).listenerList = o0;
        o0 = api.ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry.$allocate();
        ((api.ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry) o0).$init();
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).defaultNestedComponentRegistry = o0;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context = arg1;
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).joranInterpreter = arg2;
        arg1 = api.java.util.Stack.$allocate();
        ((api.java.util.Stack) arg1).$init();
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).objectStack = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        iA2 = 5;
        ((api.java.util.HashMap) arg1).$init(iA2);
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).objectMap = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init(iA2);
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).propertiesMap = arg1;
        return;
    }

    /** addInPlayListener(Lch/qos/logback/core/joran/event/InPlayListener;)V */
    public static void addInPlayListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).listenerList;
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "InPlayListener ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " has been already registered";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).listenerList;
                    ((api.java.util.List) o0).add(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addSubstitutionProperties(Ljava/util/Properties;)V */
    public static void addSubstitutionProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.Properties) arg1).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.java.util.Properties) arg1).getProperty(o1);
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).addSubstitutionProperty(o1, o2);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** addSubstitutionProperty(Ljava/lang/String;Ljava/lang/String;)V */
    public static void addSubstitutionProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = ((api.java.lang.String) arg2).trim();
                    o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).propertiesMap;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** fireInPlay(Lch/qos/logback/core/joran/event/SaxEvent;)V */
    public static void fireInPlay(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).listenerList;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.joran.event.InPlayListener.class);
                    ((api.ch.qos.logback.core.joran.event.InPlayListener) o1).inPlay(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getCopyOfPropertyMap()Ljava/util/Map; */
    public static Object getCopyOfPropertyMap(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.HashMap.$allocate();
        o1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).propertiesMap;
        ((api.java.util.HashMap) o0).$init(o1);
        return o0;
    }

    /** getDefaultNestedComponentRegistry()Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry; */
    public static Object getDefaultNestedComponentRegistry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).defaultNestedComponentRegistry;
        return o0;
    }

    /** getJoranInterpreter()Lch/qos/logback/core/joran/spi/Interpreter; */
    public static Object getJoranInterpreter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).joranInterpreter;
        return o0;
    }

    /** getLocator()Lorg/xml/sax/Locator; */
    public static Object getLocator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).joranInterpreter;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) o0).getLocator();
        return o0;
    }

    /** getObject(I)Ljava/lang/Object; */
    public static Object getObject(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).objectStack;
        oA1 = ((api.java.util.AbstractList) o0).get(arg1);
        return oA1;
    }

    /** getObjectMap()Ljava/util/Map; */
    public static Object getObjectMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).objectMap;
        return o0;
    }

    /** getObjectStack()Ljava/util/Stack; */
    public static Object getObjectStack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).objectStack;
        return o0;
    }

    /** getProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).propertiesMap;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    arg1 = ((api.ch.qos.logback.core.Context) o0).getProperty(arg1);
                    return arg1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).objectStack;
        i0 = ((api.java.util.AbstractCollection) o0).isEmpty();
        return i0;
    }

    /** isListenerListEmpty()Z */
    public static int isListenerListEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).listenerList;
        i0 = ((api.java.util.List) o0).isEmpty();
        return i0;
    }

    /** peekObject()Ljava/lang/Object; */
    public static Object peekObject(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).objectStack;
        o0 = ((api.java.util.Stack) o0).peek();
        return o0;
    }

    /** popObject()Ljava/lang/Object; */
    public static Object popObject(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).objectStack;
        o0 = ((api.java.util.Stack) o0).pop();
        return o0;
    }

    /** pushObject(Ljava/lang/Object;)V */
    public static void pushObject(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).objectStack;
        ((api.java.util.Stack) o0).push(arg1);
        return;
    }

    /** removeInPlayListener(Lch/qos/logback/core/joran/event/InPlayListener;)Z */
    public static int removeInPlayListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).listenerList;
        iA1 = ((api.java.util.List) o0).remove(arg1);
        return iA1;
    }

    /** setPropertiesMap(Ljava/util/Map;)V */
    public static void setPropertiesMap(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).propertiesMap = arg1;
        return;
    }

    /** subst(Ljava/lang/String;)Ljava/lang/String; */
    public static Object subst(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    arg1 = api.ch.qos.logback.core.util.OptionHelper.substVars(arg1, self, o0);
                    return arg1;
            }
        }
    }

    /** updateLocationInfo(Ljava/lang/String;)Ljava/lang/String; */
    public static Object updateLocationInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) self).joranInterpreter;
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) o0).getLocator();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    iA1 = ((api.org.xml.sax.Locator) o0).getLineNumber();
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ":";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    iA1 = ((api.org.xml.sax.Locator) o0).getColumnNumber();
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 2:
                    return arg1;
            }
        }
    }
}
