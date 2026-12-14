package lowered.ch.qos.logback.core.subst;

/** ch.qos.logback.core.subst.NodeToStringTransformer */
public final class NodeToStringTransformer {
    /** Lch/qos/logback/core/subst/Node; */
    public Object node;
    /** Lch/qos/logback/core/spi/PropertyContainer; */
    public Object propertyContainer0;
    /** Lch/qos/logback/core/spi/PropertyContainer; */
    public Object propertyContainer1;

    /** <init>(Lch/qos/logback/core/subst/Node;Lch/qos/logback/core/spi/PropertyContainer;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lch/qos/logback/core/subst/Node;Lch/qos/logback/core/spi/PropertyContainer;Lch/qos/logback/core/spi/PropertyContainer;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).node = arg1;
        ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).propertyContainer0 = arg2;
        ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).propertyContainer1 = arg3;
        return;
    }

    /** compileNode(Lch/qos/logback/core/subst/Node;Ljava/lang/StringBuilder;Ljava/util/Stack;)V */
    public static void compileNode(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.subst.NodeToStringTransformer$1.$SwitchMap$ch$qos$logback$core$subst$Node$Type;
                    o1 = ((api.ch.qos.logback.core.subst.Node) arg1).type;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).handleVariable(arg1, arg2, arg3);
                    block = 6; continue;
                case 5:
                    ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).handleLiteral(arg1, arg2);
                case 6:
                    arg1 = ((api.ch.qos.logback.core.subst.Node) arg1).next;
                    block = 0; continue;
                case 7:
                    return;
            }
        }
    }

    /** constructRecursionErrorMessage(Ljava/util/Stack;)Ljava/lang/String; */
    public static Object constructRecursionErrorMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "Circular variable reference detected while parsing input [";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    o1 = ((api.java.util.AbstractCollection) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.subst.Node.class);
                    o3 = "${";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).variableNodeValue(o2);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = "}";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = ((api.java.util.Vector) arg1).lastElement();
                    if (o3 == o2) { block = 1; continue; }
                case 3:
                    o2 = " --> ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 4:
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** equalNodes(Lch/qos/logback/core/subst/Node;Lch/qos/logback/core/subst/Node;)Z */
    public static int equalNodes(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.subst.Node) arg1).type;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.ch.qos.logback.core.subst.Node) arg2).type;
                    i0 = ((api.java.lang.Object) o0).$equals(o2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    o0 = ((api.ch.qos.logback.core.subst.Node) arg1).payload;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o2 = ((api.ch.qos.logback.core.subst.Node) arg2).payload;
                    i0 = ((api.java.lang.Object) o0).$equals(o2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = ((api.ch.qos.logback.core.subst.Node) arg1).defaultPart;
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    arg2 = ((api.ch.qos.logback.core.subst.Node) arg2).defaultPart;
                    iA1 = ((api.java.lang.Object) arg1).$equals(arg2);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** handleLiteral(Lch/qos/logback/core/subst/Node;Ljava/lang/StringBuilder;)V */
    public static void handleLiteral(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.ch.qos.logback.core.subst.Node) arg1).payload;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.java.lang.StringBuilder) arg2).append(arg1);
        return;
    }

    /** handleVariable(Lch/qos/logback/core/subst/Node;Ljava/lang/StringBuilder;Ljava/util/Stack;)V */
    public static void handleVariable(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).haveVisitedNodeAlready(arg1, arg3);
                    ((api.java.util.Stack) arg3).push(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.subst.Node) arg1).payload;
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.subst.Node.class);
                    ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).compileNode(o1, o0, arg3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).lookupKey(o0);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.ch.qos.logback.core.subst.NodeToStringTransformer.tokenizeAndParseString(o1);
                    ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).compileNode(arg1, arg2, arg3);
                    ((api.java.util.Stack) arg3).pop();
                    return;
                case 3:
                    arg1 = ((api.ch.qos.logback.core.subst.Node) arg1).defaultPart;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = "_IS_UNDEFINED";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    ((api.java.util.Stack) arg3).pop();
                    return;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.subst.Node.class);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).compileNode(arg1, o0, arg3);
                    ((api.java.util.Stack) arg3).pop();
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    return;
                case 6:
                    arg1 = ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).constructRecursionErrorMessage(arg3);
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** haveVisitedNodeAlready(Lch/qos/logback/core/subst/Node;Ljava/util/Stack;)Z */
    public static int haveVisitedNodeAlready(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.AbstractCollection) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.subst.Node.class);
                    i0 = ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).equalNodes(arg1, o0);
                    if (i0 == 0) { block = 1; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** lookupKey(Ljava/lang/String;)Ljava/lang/String; */
    public static Object lookupKey(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).propertyContainer0;
                    o0 = ((api.ch.qos.logback.core.spi.PropertyContainer) o0).getProperty(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).propertyContainer1;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.ch.qos.logback.core.spi.PropertyContainer) o0).getProperty(arg1);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    i0 = 0;
                    o0 = null;
                    o1 = api.ch.qos.logback.core.util.OptionHelper.getSystemProperty(arg1, o0);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    arg1 = api.ch.qos.logback.core.util.OptionHelper.getEnv(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    return arg1;
                case 9:
                    return o0;
            }
        }
    }

    /** substituteVariable(Ljava/lang/String;Lch/qos/logback/core/spi/PropertyContainer;Lch/qos/logback/core/spi/PropertyContainer;)Ljava/lang/String; */
    public static Object substituteVariable(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        arg1 = api.ch.qos.logback.core.subst.NodeToStringTransformer.tokenizeAndParseString(arg1);
        o0 = api.ch.qos.logback.core.subst.NodeToStringTransformer.$allocate();
        ((api.ch.qos.logback.core.subst.NodeToStringTransformer) o0).$init(arg1, arg2, arg3);
        arg1 = ((api.ch.qos.logback.core.subst.NodeToStringTransformer) o0).transform();
        return arg1;
    }

    /** tokenizeAndParseString(Ljava/lang/String;)Lch/qos/logback/core/subst/Node; */
    public static Object tokenizeAndParseString(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.subst.Tokenizer.$allocate();
        ((api.ch.qos.logback.core.subst.Tokenizer) o0).$init(arg1);
        arg1 = ((api.ch.qos.logback.core.subst.Tokenizer) o0).tokenize();
        o0 = api.ch.qos.logback.core.subst.Parser.$allocate();
        ((api.ch.qos.logback.core.subst.Parser) o0).$init(arg1);
        arg1 = ((api.ch.qos.logback.core.subst.Parser) o0).parse();
        return arg1;
    }

    /** variableNodeValue(Lch/qos/logback/core/subst/Node;)Ljava/lang/String; */
    public static Object variableNodeValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.core.subst.Node) arg1).payload;
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.subst.Node.class);
        arg1 = ((api.ch.qos.logback.core.subst.Node) arg1).payload;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** transform()Ljava/lang/String; */
    public static Object transform(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).node;
        o2 = api.java.util.Stack.$allocate();
        ((api.java.util.Stack) o2).$init();
        ((api.ch.qos.logback.core.subst.NodeToStringTransformer) self).compileNode(o1, o0, o2);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
