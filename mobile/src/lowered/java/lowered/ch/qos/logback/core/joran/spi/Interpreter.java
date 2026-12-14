package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.Interpreter */
public final class Interpreter {
    /** Ljava/util/List; */
    public static Object EMPTY_LIST;
    /** Ljava/util/Stack; */
    public Object actionListStack;
    /** Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport; */
    public Object cai;
    /** Lch/qos/logback/core/joran/spi/ElementPath; */
    public Object elementPath;
    /** Lch/qos/logback/core/joran/spi/EventPlayer; */
    public Object eventPlayer;
    /** Ljava/util/ArrayList; */
    public Object implicitActions;
    /** Lch/qos/logback/core/joran/spi/InterpretationContext; */
    public Object interpretationContext;
    /** Lorg/xml/sax/Locator; */
    public Object locator;
    /** Lch/qos/logback/core/joran/spi/RuleStore; */
    public Object ruleStore;
    /** Lch/qos/logback/core/joran/spi/ElementPath; */
    public Object skip;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.util.Vector.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.Vector) o0).$init(i1);
        api.ch.qos.logback.core.joran.spi.Interpreter.EMPTY_LIST = o0;
        return;
    }

    /** <init>(Lch/qos/logback/core/Context;Lch/qos/logback/core/joran/spi/RuleStore;Lch/qos/logback/core/joran/spi/ElementPath;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).skip = o0;
        o0 = api.ch.qos.logback.core.joran.spi.CAI_WithLocatorSupport.$allocate();
        ((api.ch.qos.logback.core.joran.spi.CAI_WithLocatorSupport) o0).$init(arg1, self);
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).cai = o0;
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).ruleStore = arg2;
        arg2 = api.ch.qos.logback.core.joran.spi.InterpretationContext.$allocate();
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg2).$init(arg1, self);
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).interpretationContext = arg2;
        arg1 = api.java.util.ArrayList.$allocate();
        iA2 = 3;
        ((api.java.util.ArrayList) arg1).$init(iA2);
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).implicitActions = arg1;
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).elementPath = arg3;
        arg1 = api.java.util.Stack.$allocate();
        ((api.java.util.Stack) arg1).$init();
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).actionListStack = arg1;
        arg1 = api.ch.qos.logback.core.joran.spi.EventPlayer.$allocate();
        ((api.ch.qos.logback.core.joran.spi.EventPlayer) arg1).$init(self);
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).eventPlayer = arg1;
        return;
    }

    /** callBodyAction(Ljava/util/List;Ljava/lang/String;)V */
    public static void callBodyAction(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.joran.action.Action.class);
                case 5:
                    try {
                        o1 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).interpretationContext;
                        ((api.ch.qos.logback.core.joran.action.Action) o0).body(o1, arg2);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.ActionException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 3; continue;
                case 7:
                    o1 = caughtError;
                    o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).cai;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Exception in end() methd for action [";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareImpl) o2).addError(o0, o1);
                    block = 3; continue;
                case 8:
                    return;
            }
        }
    }

    /** callEndAction(Ljava/util/List;Ljava/lang/String;)V */
    public static void callEndAction(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "]";
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.joran.action.Action.class);
                case 5:
                    try {
                        o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).interpretationContext;
                        ((api.ch.qos.logback.core.joran.action.Action) o1).end(o2, arg2);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.ActionException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 3; continue;
                case 7:
                    o1 = caughtError;
                    block = 9; continue;
                case 8:
                    o1 = caughtError;
                    block = 11; continue;
                case 9:
                    o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).cai;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "RuntimeException in Action for tag [";
                case 10:
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareImpl) o2).addError(o3, o1);
                    block = 3; continue;
                case 11:
                    o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).cai;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "ActionException in Action for tag [";
                    block = 10; continue;
                case 12:
                    return;
            }
        }
    }

    /** endElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void endElement(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).actionListStack;
                    arg1 = ((api.java.util.Stack) arg1).pop();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).skip;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).elementPath;
                    iA1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o0).$equals(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) self).skip = arg1;
                    block = 5; continue;
                case 3:
                    o0 = api.ch.qos.logback.core.joran.spi.Interpreter.EMPTY_LIST;
                    if (arg1 == o0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).getTagName(arg2, arg3);
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) self).callEndAction(arg1, arg2);
                case 5:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).elementPath;
                    ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).pop();
                    return;
            }
        }
    }

    /** pushEmptyActionList()V */
    public static void pushEmptyActionList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).actionListStack;
        o1 = api.ch.qos.logback.core.joran.spi.Interpreter.EMPTY_LIST;
        ((api.java.util.AbstractCollection) o0).add(o1);
        return;
    }

    /** startElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void startElement(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).getTagName(arg2, arg3);
                    arg2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).elementPath;
                    ((api.ch.qos.logback.core.joran.spi.ElementPath) arg2).push(arg1);
                    arg2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).skip;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) self).pushEmptyActionList();
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).elementPath;
                    arg2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).getApplicableActionList(arg2, arg4);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg3 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).actionListStack;
                    ((api.java.util.AbstractCollection) arg3).add(arg2);
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) self).callBeginAction(arg2, arg1, arg4);
                    block = 5; continue;
                case 4:
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) self).pushEmptyActionList();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "no applicable action for [";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = "], current ElementPath  is [";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).elementPath;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).cai;
                    ((api.ch.qos.logback.core.spi.ContextAwareImpl) arg2).addError(arg1);
                case 5:
                    return;
            }
        }
    }

    /** addImplicitAction(Lch/qos/logback/core/joran/action/ImplicitAction;)V */
    public static void addImplicitAction(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).implicitActions;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** callBeginAction(Ljava/util/List;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void callBeginAction(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "]";
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.joran.action.Action.class);
                case 5:
                    try {
                        o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).interpretationContext;
                        ((api.ch.qos.logback.core.joran.action.Action) o1).begin(o2, arg2, arg3);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.ActionException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 3; continue;
                case 7:
                    o1 = caughtError;
                    block = 9; continue;
                case 8:
                    o1 = caughtError;
                    block = 11; continue;
                case 9:
                    o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).elementPath;
                    o2 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o2).duplicate();
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) self).skip = o2;
                    o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).cai;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "RuntimeException in Action for tag [";
                case 10:
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareImpl) o2).addError(o3, o1);
                    block = 3; continue;
                case 11:
                    o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).elementPath;
                    o2 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o2).duplicate();
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) self).skip = o2;
                    o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).cai;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "ActionException in Action for tag [";
                    block = 10; continue;
                case 12:
                    return;
            }
        }
    }

    /** characters(Lch/qos/logback/core/joran/event/BodyEvent;)V */
    public static void characters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).locator;
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) self).setDocumentLocator(o0);
                    arg1 = ((api.ch.qos.logback.core.joran.event.BodyEvent) arg1).getText();
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).actionListStack;
                    o0 = ((api.java.util.Stack) o0).peek();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) self).callBodyAction(o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** endElement(Lch/qos/logback/core/joran/event/EndEvent;)V */
    public static void endElement$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).locator;
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).setDocumentLocator(o0);
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).namespaceURI;
        o1 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).localName;
        arg1 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).qName;
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).endElement(o0, o1, arg1);
        return;
    }

    /** getApplicableActionList(Lch/qos/logback/core/joran/spi/ElementPath;Lorg/xml/sax/Attributes;)Ljava/util/List; */
    public static Object getApplicableActionList(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).ruleStore;
                    o0 = ((api.ch.qos.logback.core.joran.spi.RuleStore) o0).matchActions(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).interpretationContext;
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).lookupImplicitAction(arg1, arg2, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getEventPlayer()Lch/qos/logback/core/joran/spi/EventPlayer; */
    public static Object getEventPlayer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).eventPlayer;
        return o0;
    }

    /** getExecutionContext()Lch/qos/logback/core/joran/spi/InterpretationContext; */
    public static Object getExecutionContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).getInterpretationContext();
        return o0;
    }

    /** getInterpretationContext()Lch/qos/logback/core/joran/spi/InterpretationContext; */
    public static Object getInterpretationContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).interpretationContext;
        return o0;
    }

    /** getLocator()Lorg/xml/sax/Locator; */
    public static Object getLocator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).locator;
        return o0;
    }

    /** getRuleStore()Lch/qos/logback/core/joran/spi/RuleStore; */
    public static Object getRuleStore(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).ruleStore;
        return o0;
    }

    /** getTagName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object getTagName(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    arg1 = arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** lookupImplicitAction(Lch/qos/logback/core/joran/spi/ElementPath;Lorg/xml/sax/Attributes;Lch/qos/logback/core/joran/spi/InterpretationContext;)Ljava/util/List; */
    public static Object lookupImplicitAction(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).implicitActions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).implicitActions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.joran.action.ImplicitAction.class);
                    i3 = ((api.ch.qos.logback.core.joran.action.ImplicitAction) o2).isApplicable(arg1, arg2, arg3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA2 = 1;
                    ((api.java.util.ArrayList) arg1).$init(iA2);
                    ((api.java.util.List) arg1).add(o2);
                    return arg1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** setDocumentLocator(Lorg/xml/sax/Locator;)V */
    public static void setDocumentLocator(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).locator = arg1;
        return;
    }

    /** setInterpretationContextPropertiesMap(Ljava/util/Map;)V */
    public static void setInterpretationContextPropertiesMap(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) self).interpretationContext;
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) o0).setPropertiesMap(arg1);
        return;
    }

    /** startDocument()V */
    public static void startDocument(Object self) throws Throwable {
        return;
    }

    /** startElement(Lch/qos/logback/core/joran/event/StartEvent;)V */
    public static void startElement$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).getLocator();
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).setDocumentLocator(o0);
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).namespaceURI;
        o1 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).localName;
        o2 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).qName;
        arg1 = ((api.ch.qos.logback.core.joran.event.StartEvent) arg1).attributes;
        ((api.ch.qos.logback.core.joran.spi.Interpreter) self).startElement(o0, o1, o2, arg1);
        return;
    }
}
