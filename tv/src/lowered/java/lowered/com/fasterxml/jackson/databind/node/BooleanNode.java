package lowered.com.fasterxml.jackson.databind.node;

/** BooleanNode.java (com.fasterxml.jackson.databind.node.BooleanNode) */
public final class BooleanNode {
    /** Lcom/fasterxml/jackson/databind/node/BooleanNode; */
    public static Object FALSE;
    /** Lcom/fasterxml/jackson/databind/node/BooleanNode; */
    public static Object TRUE;
    public static final long serialVersionUID = 2L;
    public boolean _value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.node.BooleanNode.$allocate();
        i1 = 1;
        ((api.com.fasterxml.jackson.databind.node.BooleanNode) o0).$init(i1);
        api.com.fasterxml.jackson.databind.node.BooleanNode.TRUE = o0;
        o0 = api.com.fasterxml.jackson.databind.node.BooleanNode.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.node.BooleanNode) o0).$init(i1);
        api.com.fasterxml.jackson.databind.node.BooleanNode.FALSE = o0;
        return;
    }

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ValueNode) self).$init();
        ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value = arg1;
        return;
    }

    /** getFalse()Lcom/fasterxml/jackson/databind/node/BooleanNode; */
    public static Object getFalse() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.BooleanNode.FALSE;
        return o0;
    }

    /** getTrue()Lcom/fasterxml/jackson/databind/node/BooleanNode; */
    public static Object getTrue() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.BooleanNode.TRUE;
        return o0;
    }

    /** valueOf(Z)Lcom/fasterxml/jackson/databind/node/BooleanNode; */
    public static Object valueOf(int arg1) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA0 = api.com.fasterxml.jackson.databind.node.BooleanNode.TRUE;
                    block = 3; continue;
                case 2:
                    oA0 = api.com.fasterxml.jackson.databind.node.BooleanNode.FALSE;
                case 3:
                    return oA0;
            }
        }
    }

    /** asBoolean()Z */
    public static int asBoolean(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
        return i0;
    }

    /** asBoolean(Z)Z */
    public static int asBoolean$2(Object self, int arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
        return arg1;
    }

    /** asDouble(D)D */
    public static double asDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    bits1 = 4607182418800017408L;
                    block = 3; continue;
                case 2:
                    bits1 = 0L;
                case 3:
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** asInt(I)I */
    public static int asInt(Object self, int arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
        return arg1;
    }

    /** asLong(J)J */
    public static long asLong(Object self, long arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1L;
                    block = 3; continue;
                case 2:
                    arg1 = 0L;
                case 3:
                    return arg1;
            }
        }
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "true";
                    block = 3; continue;
                case 2:
                    o0 = "false";
                case 3:
                    return o0;
            }
        }
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                case 3:
                    return o0;
            }
        }
    }

    /** booleanValue()Z */
    public static int booleanValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.BooleanNode ? 1 : 0);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.BooleanNode.class);
                    iA1 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) arg1)._value;
                    if (i2 != iA1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
            }
        }
    }

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object getNodeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.BOOLEAN;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.node.BooleanNode.TRUE;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.node.BooleanNode.FALSE;
                case 3:
                    return o0;
            }
        }
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        iA2 = ((api.com.fasterxml.jackson.databind.node.BooleanNode) self)._value;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeBoolean(iA2);
        return;
    }
}
