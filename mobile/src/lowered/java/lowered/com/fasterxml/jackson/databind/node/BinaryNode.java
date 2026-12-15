package lowered.com.fasterxml.jackson.databind.node;

/** BinaryNode.java (com.fasterxml.jackson.databind.node.BinaryNode) */
public final class BinaryNode {
    /** Lcom/fasterxml/jackson/databind/node/BinaryNode; */
    public static Object EMPTY_BINARY_NODE;
    public static final long serialVersionUID = 2L;
    /** [B */
    public byte[] _data;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.node.BinaryNode.$allocate();
        i1 = 0;
        o1 = null;
        o1 = new byte[i1];
        ((api.com.fasterxml.jackson.databind.node.BinaryNode) o0).$init(o1);
        api.com.fasterxml.jackson.databind.node.BinaryNode.EMPTY_BINARY_NODE = o0;
        return;
    }

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ValueNode) self).$init();
        ((api.com.fasterxml.jackson.databind.node.BinaryNode) self)._data = arg1;
        return;
    }

    /** <init>([BII)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.node.ValueNode) self).$init();
                    if (arg2 != 0) { block = 3; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (arg3 != i0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.node.BinaryNode) self)._data = arg1;
                    block = 4; continue;
                case 3:
                    o0 = new byte[arg3];
                    ((api.com.fasterxml.jackson.databind.node.BinaryNode) self)._data = o0;
                    i1 = 0;
                    o1 = null;
                    api.java.lang.System.arraycopy(arg1, arg2, o0, i1, arg3);
                case 4:
                    return;
            }
        }
    }

    /** valueOf([B)Lcom/fasterxml/jackson/databind/node/BinaryNode; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.node.BinaryNode.EMPTY_BINARY_NODE;
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.node.BinaryNode.$allocate();
                    ((api.com.fasterxml.jackson.databind.node.BinaryNode) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** valueOf([BII)Lcom/fasterxml/jackson/databind/node/BinaryNode; */
    public static Object valueOf$2(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.node.BinaryNode.EMPTY_BINARY_NODE;
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.node.BinaryNode.$allocate();
                    ((api.com.fasterxml.jackson.databind.node.BinaryNode) o0).$init(arg1, arg2, arg3);
                    return o0;
            }
        }
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
        o1 = ((api.com.fasterxml.jackson.databind.node.BinaryNode) self)._data;
        i2 = 0;
        o2 = null;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) o0).encode(o1, i2);
        return o0;
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
        return o0;
    }

    /** binaryValue()[B */
    public static Object binaryValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.BinaryNode) self)._data;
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
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.BinaryNode ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.BinaryNode.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.BinaryNode) arg1)._data;
                    o0 = ((api.com.fasterxml.jackson.databind.node.BinaryNode) self)._data;
                    iA1 = api.java.util.Arrays.$equals$4(arg1, o0);
                    return iA1;
            }
        }
    }

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object getNodeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.BINARY;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.BinaryNode) self)._data;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                case 3:
                    return i0;
            }
        }
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).getConfig();
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getBase64Variant();
        o0 = ((api.com.fasterxml.jackson.databind.node.BinaryNode) self)._data;
        i1 = 0;
        o1 = null;
        i2 = java.lang.reflect.Array.getLength(o0);
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeBinary(arg2, o0, i1, i2);
        return;
    }
}
