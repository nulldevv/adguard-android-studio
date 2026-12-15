package lowered.com.fasterxml.jackson.databind.node;

/** ContainerNode.java (com.fasterxml.jackson.databind.node.ContainerNode) */
public abstract class ContainerNode {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeFactory; */
    public Object _nodeFactory;

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public abstract Object asToken();

    /** get(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object get$(int arg1);

    /** get(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object get$$(String arg1);

    /** removeAll()Lcom/fasterxml/jackson/databind/node/ContainerNode; */
    public abstract Object removeAll();

    /** size()I */
    public abstract int size();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.node.BaseJsonNode) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.BaseJsonNode) self).$init();
        ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory = arg1;
        return;
    }

    /** arrayNode()Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object arrayNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).arrayNode();
        return o0;
    }

    /** arrayNode(I)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object arrayNode$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        oA1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).arrayNode(arg1);
        return oA1;
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null;
        o0 = "";
        return o0;
    }

    /** binaryNode([B)Lcom/fasterxml/jackson/databind/node/BinaryNode; */
    public static Object binaryNode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).binaryNode(arg1);
        return arg1;
    }

    /** binaryNode([BII)Lcom/fasterxml/jackson/databind/node/BinaryNode; */
    public static Object binaryNode$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).binaryNode(arg1, arg2, arg3);
        return arg1;
    }

    /** binaryNode([B)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object binaryNode$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).binaryNode(arg1);
        return arg1;
    }

    /** binaryNode([BII)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object binaryNode$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).binaryNode(arg1, arg2, arg3);
        return arg1;
    }

    /** booleanNode(Z)Lcom/fasterxml/jackson/databind/node/BooleanNode; */
    public static Object booleanNode(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        oA1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).booleanNode(arg1);
        return oA1;
    }

    /** booleanNode(Z)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object booleanNode$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).booleanNode(arg1);
        return oA1;
    }

    /** get(I)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).get(arg1);
        return oA1;
    }

    /** get(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).get(arg1);
        return arg1;
    }

    /** missingNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object missingNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).missingNode();
        return o0;
    }

    /** nullNode()Lcom/fasterxml/jackson/databind/node/NullNode; */
    public static Object nullNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).nullNode();
        return o0;
    }

    /** nullNode()Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object nullNode$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
        return o0;
    }

    /** numberNode(B)Lcom/fasterxml/jackson/databind/node/NumericNode; */
    public static Object numberNode(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        oA1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode$2(arg1);
        return oA1;
    }

    /** numberNode(D)Lcom/fasterxml/jackson/databind/node/NumericNode; */
    public static Object numberNode$2(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        oA1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode(Double.longBitsToDouble(bits1));
        return oA1;
    }

    /** numberNode(F)Lcom/fasterxml/jackson/databind/node/NumericNode; */
    public static Object numberNode$3(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        oA1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode(Float.intBitsToFloat(bits1));
        return oA1;
    }

    /** numberNode(I)Lcom/fasterxml/jackson/databind/node/NumericNode; */
    public static Object numberNode$4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        oA1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode(arg1);
        return oA1;
    }

    /** numberNode(J)Lcom/fasterxml/jackson/databind/node/NumericNode; */
    public static Object numberNode$5(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        oA1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode(arg1);
        return oA1;
    }

    /** numberNode(S)Lcom/fasterxml/jackson/databind/node/NumericNode; */
    public static Object numberNode$6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        oA1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode$3(arg1);
        return oA1;
    }

    /** numberNode(B)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$7(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode$2(arg1);
        return oA1;
    }

    /** numberNode(D)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$8(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Double.longBitsToDouble(bits1));
        return oA1;
    }

    /** numberNode(F)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$9(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Float.intBitsToFloat(bits1));
        return oA1;
    }

    /** numberNode(I)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$10(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg1);
        return oA1;
    }

    /** numberNode(J)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$11(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg1);
        return oA1;
    }

    /** numberNode(Ljava/lang/Byte;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$12(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode$3(arg1);
        return arg1;
    }

    /** numberNode(Ljava/lang/Double;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$13(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode$4(arg1);
        return arg1;
    }

    /** numberNode(Ljava/lang/Float;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$14(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode$5(arg1);
        return arg1;
    }

    /** numberNode(Ljava/lang/Integer;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$15(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode$6(arg1);
        return arg1;
    }

    /** numberNode(Ljava/lang/Long;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$16(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode$7(arg1);
        return arg1;
    }

    /** numberNode(Ljava/lang/Short;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$17(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode$8(arg1);
        return arg1;
    }

    /** numberNode(Ljava/math/BigDecimal;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$18(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode(arg1);
        return arg1;
    }

    /** numberNode(Ljava/math/BigInteger;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$19(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).numberNode$2(arg1);
        return arg1;
    }

    /** numberNode(S)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object numberNode$20(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode$3(arg1);
        return oA1;
    }

    /** objectNode()Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object objectNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).objectNode();
        return o0;
    }

    /** pojoNode(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object pojoNode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).pojoNode(arg1);
        return arg1;
    }

    /** rawValueNode(Lcom/fasterxml/jackson/databind/util/RawValue;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object rawValueNode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).rawValueNode(arg1);
        return arg1;
    }

    /** textNode(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/TextNode; */
    public static Object textNode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).textNode(arg1);
        return arg1;
    }

    /** textNode(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ValueNode; */
    public static Object textNode$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).textNode(arg1);
        return arg1;
    }
}
