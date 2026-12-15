package lowered.com.fasterxml.jackson.databind.node;

/** ArrayNode.java (com.fasterxml.jackson.databind.node.ArrayNode) */
public final class ArrayNode {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/List; */
    public Object _children;

    /** <init>(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).$init(arg1);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).$init(arg1);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init(arg2);
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;Ljava/util/List;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children = arg2;
        return;
    }

    /** _add(Lcom/fasterxml/jackson/databind/JsonNode;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object _add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
        ((api.java.util.List) o0).add(arg1);
        return self;
    }

    /** _at(Lcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _at(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.fasterxml.jackson.core.JsonPointer) arg1).getMatchingIndex();
        arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).get(iA1);
        return arg1;
    }

    /** _childrenEqual(Lcom/fasterxml/jackson/databind/node/ArrayNode;)Z */
    public static int _childrenEqual(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
        arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg1)._children;
        iA1 = ((api.java.util.List) o0).$equals(arg1);
        return iA1;
    }

    /** _insert(ILcom/fasterxml/jackson/databind/JsonNode;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object _insert(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.List) oA1).add(i0, arg2);
                    block = 5; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 < i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    ((api.java.util.List) oA1).add(arg2);
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    ((api.java.util.List) o0).add(arg1, arg2);
                case 5:
                    return self;
            }
        }
    }

    /** add(D)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Double.longBitsToDouble(bits1));
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(oA1);
        return oA1;
    }

    /** add(F)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(oA1);
        return oA1;
    }

    /** add(I)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$3(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg1);
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(oA1);
        return self;
    }

    /** add(J)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$4(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg1);
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(oA1);
        return oA1;
    }

    /** add(Lcom/fasterxml/jackson/databind/JsonNode;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$5(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                case 2:
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return self;
            }
        }
    }

    /** add(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$6(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    return arg1;
                case 2:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).booleanNode(iA1);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return arg1;
            }
        }
    }

    /** add(Ljava/lang/Double;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$7(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    return arg1;
                case 2:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Double.longBitsToDouble(l0));
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return arg1;
            }
        }
    }

    /** add(Ljava/lang/Float;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$8(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    return arg1;
                case 2:
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Float.intBitsToFloat(iA1));
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return arg1;
            }
        }
    }

    /** add(Ljava/lang/Integer;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$9(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    return arg1;
                case 2:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(iA1);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return arg1;
            }
        }
    }

    /** add(Ljava/lang/Long;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$10(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    return arg1;
                case 2:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(l0);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return arg1;
            }
        }
    }

    /** add(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$11(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).textNode(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return arg1;
            }
        }
    }

    /** add(Ljava/math/BigDecimal;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$12(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return arg1;
            }
        }
    }

    /** add(Ljava/math/BigInteger;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$13(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode$2(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return arg1;
            }
        }
    }

    /** add(Z)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$14(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).booleanNode(arg1);
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(oA1);
        return oA1;
    }

    /** add([B)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object add$15(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).binaryNode(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                    return arg1;
            }
        }
    }

    /** addAll(Lcom/fasterxml/jackson/databind/node/ArrayNode;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
        arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg1)._children;
        ((api.java.util.List) o0).addAll(arg1);
        return self;
    }

    /** addAll(Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object addAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).add(o0);
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** addArray()Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object addArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).arrayNode();
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(o0);
        return o0;
    }

    /** addNull()Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object addNull(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(o0);
        return self;
    }

    /** addObject()Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object addObject(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).objectNode();
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(o0);
        return o0;
    }

    /** addPOJO(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object addPOJO(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).pojoNode(arg1);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                case 3:
                    return self;
            }
        }
    }

    /** addRawValue(Lcom/fasterxml/jackson/databind/util/RawValue;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object addRawValue(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).addNull();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).rawValueNode(arg1);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._add(arg1);
                case 3:
                    return self;
            }
        }
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        return o0;
    }

    /** deepCopy()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object deepCopy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).deepCopy();
        return o0;
    }

    /** deepCopy()Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object deepCopy$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.node.ArrayNode.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).$init(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o3 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0)._children;
                    o2 = ((api.com.fasterxml.jackson.databind.JsonNode) o2).deepCopy();
                    ((api.java.util.List) o3).add(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** elements()Ljava/util/Iterator; */
    public static Object elements(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
        o0 = ((api.java.util.List) o0).iterator();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.ArrayNode ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.ArrayNode.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg1)._children;
                    iA1 = ((api.java.util.List) o0).$equals(arg1);
                    return iA1;
                case 6:
                    return i0;
            }
        }
    }

    /** equals(Ljava/util/Comparator;Lcom/fasterxml/jackson/databind/JsonNode;)Z */
    public static int $equals$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.fasterxml.jackson.databind.node.ArrayNode ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.node.ArrayNode.class);
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i0 = ((api.java.util.List) o0).size();
                    i2 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg2).size();
                    if (i2 == i0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg2)._children;
                    i3 = i1;
                case 5:
                    if (i3 >= i0) { block = 9; continue; }
                case 6:
                    o4 = ((api.java.util.List) o2).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o5 = ((api.java.util.List) arg2).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.JsonNode.class);
                    i4 = ((api.com.fasterxml.jackson.databind.JsonNode) o4).$equals(arg1, o5);
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 9:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** findParent(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object findParent(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).findParent(arg1);
        return arg1;
    }

    /** findParent(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object findParent$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findParent(arg1);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.node.ObjectNode.class);
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findParents(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object findParents(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findParents(arg1, arg2);
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** findValue(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object findValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findValue(arg1);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findValues(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object findValues(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findValues(arg1, arg2);
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** findValuesAsText(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object findValuesAsText(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findValuesAsText(arg1, arg2);
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** get(I)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).get(arg1);
        return oA1;
    }

    /** get(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).get(arg1);
        return arg1;
    }

    /** get(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object get$3(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    oA1 = ((api.java.util.List) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return oA1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** get(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object get$4(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object getNodeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.ARRAY;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
        i0 = ((api.java.util.List) o0).$hashCode();
        return i0;
    }

    /** insert(ID)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object oA1 = null, oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Double.longBitsToDouble(bits2));
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, oA2);
        return oA1;
    }

    /** insert(IF)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$2(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null, oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Float.intBitsToFloat(bits2));
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, oA2);
        return oA1;
    }

    /** insert(II)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$3(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg2);
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, oA2);
        return self;
    }

    /** insert(IJ)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$4(Object self, int arg1, long arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg2);
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, oA2);
        return oA1;
    }

    /** insert(ILcom/fasterxml/jackson/databind/JsonNode;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$5(Object self, int arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                case 2:
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return self;
            }
        }
    }

    /** insert(ILjava/lang/Boolean;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$6(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    return oA1;
                case 2:
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).booleanNode(iA2);
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** insert(ILjava/lang/Double;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$7(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    return oA1;
                case 2:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg2).doubleValue());
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Double.longBitsToDouble(l0));
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** insert(ILjava/lang/Float;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$8(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    return oA1;
                case 2:
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Float.intBitsToFloat(iA2));
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** insert(ILjava/lang/Integer;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$9(Object self, int arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    block = 3; continue;
                case 2:
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(iA2);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                case 3:
                    return self;
            }
        }
    }

    /** insert(ILjava/lang/Long;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$10(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    return oA1;
                case 2:
                    l0 = ((api.java.lang.Long) arg2).longValue();
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(l0);
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** insert(ILjava/lang/String;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$11(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    return oA1;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).textNode(arg2);
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** insert(ILjava/math/BigDecimal;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$12(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    return oA1;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg2);
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** insert(ILjava/math/BigInteger;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$13(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    return oA1;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode$2(arg2);
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** insert(IZ)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$14(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).booleanNode(arg2);
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, oA2);
        return oA1;
    }

    /** insert(I[B)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insert$15(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    return oA1;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).binaryNode(arg2);
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** insertArray(I)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insertArray(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).arrayNode();
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, o0);
        return o0;
    }

    /** insertNull(I)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insertNull(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, o0);
        return self;
    }

    /** insertObject(I)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object insertObject(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).objectNode();
        ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, o0);
        return o0;
    }

    /** insertPOJO(ILjava/lang/Object;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object insertPOJO(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).insertNull(arg1);
                    return oA1;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).pojoNode(arg2);
                    oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._insert(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** isArray()Z */
    public static int isArray(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
        i0 = ((api.java.util.List) o0).isEmpty();
        return i0;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int isEmpty$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
        iA1 = ((api.java.util.List) arg1).isEmpty();
        return iA1;
    }

    /** path(I)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object path(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).path(arg1);
        return oA1;
    }

    /** path(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object path$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).path(arg1);
        return arg1;
    }

    /** path(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object path$3(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    oA1 = ((api.java.util.List) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return oA1;
                case 3:
                    oA1 = api.com.fasterxml.jackson.databind.node.MissingNode.getInstance();
                    return oA1;
            }
        }
    }

    /** path(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object path$4(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.node.MissingNode.getInstance();
        return arg1;
    }

    /** remove(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object remove(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    oA1 = ((api.java.util.List) o0).remove(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return oA1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** removeAll()Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object removeAll(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
        ((api.java.util.List) o0).clear();
        return self;
    }

    /** removeAll()Lcom/fasterxml/jackson/databind/node/ContainerNode; */
    public static Object removeAll$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).removeAll();
        return o0;
    }

    /** required(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object required(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    oA1 = ((api.java.util.List) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return oA1;
                case 3:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i0 = ((api.java.util.List) o0).size();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1, (api.java.lang.Object) o0};
                    o0 = "No value at index #%d [0, %d) of `ArrayNode`";
                    oA1 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o0, oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return oA1;
            }
        }
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i1 = ((api.java.util.List) o0).size();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartArray(self, i1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.node.BaseJsonNode.class);
                    ((api.com.fasterxml.jackson.databind.node.BaseJsonNode) o3).serialize(arg1, arg2);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeEndArray();
                    return;
            }
        }
    }

    /** serializeWithType(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).typeId(self, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).writeTypePrefix(arg1, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.node.BaseJsonNode.class);
                    ((api.com.fasterxml.jackson.databind.node.BaseJsonNode) o2).serialize(arg1, arg2);
                    block = 1; continue;
                case 3:
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).writeTypeSuffix(arg1, o0);
                    return;
            }
        }
    }

    /** set(ILcom/fasterxml/jackson/databind/JsonNode;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object set(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                case 2:
                    if (arg1 < 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 >= i0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
                    oA1 = ((api.java.util.List) o0).set(arg1, arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return oA1;
                case 5:
                    arg2 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Illegal index ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ", array size ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self).size();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg2).$init(oA1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.ArrayNode) self)._children;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }
}
