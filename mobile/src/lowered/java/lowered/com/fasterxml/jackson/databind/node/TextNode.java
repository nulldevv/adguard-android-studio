package lowered.com.fasterxml.jackson.databind.node;

/** TextNode.java (com.fasterxml.jackson.databind.node.TextNode) */
public final class TextNode {
    /** Lcom/fasterxml/jackson/databind/node/TextNode; */
    public static Object EMPTY_STRING_NODE;
    public static final long serialVersionUID = 2L;
    public String _value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.node.TextNode.$allocate();
        o1 = "";
        ((api.com.fasterxml.jackson.databind.node.TextNode) o0).$init(o1);
        api.com.fasterxml.jackson.databind.node.TextNode.EMPTY_STRING_NODE = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ValueNode) self).$init();
        ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value = arg1;
        return;
    }

    /** appendQuoted(Ljava/lang/StringBuilder;Ljava/lang/String;)V */
    public static void appendQuoted(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 34;
        ((api.java.lang.StringBuilder) arg1).append$3(i0);
        api.com.fasterxml.jackson.core.io.CharTypes.appendQuoted(arg1, arg2);
        ((api.java.lang.StringBuilder) arg1).append$3(i0);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/TextNode; */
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
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.node.TextNode.EMPTY_STRING_NODE;
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.node.TextNode.$allocate();
                    ((api.com.fasterxml.jackson.databind.node.TextNode) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** asBoolean(Z)Z */
    public static int asBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.java.lang.String) o0).trim();
                    o1 = "true";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    return arg1;
                case 3:
                    o1 = "false";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** asDouble(D)D */
    public static double asDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
        bits1 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.core.io.NumberInput.parseAsDouble(o0, Double.longBitsToDouble(bits1)));
        return Double.longBitsToDouble(bits1);
    }

    /** asInt(I)I */
    public static int asInt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
        arg1 = api.com.fasterxml.jackson.core.io.NumberInput.parseAsInt(o0, arg1);
        return arg1;
    }

    /** asLong(J)J */
    public static long asLong(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
        arg1 = api.com.fasterxml.jackson.core.io.NumberInput.parseAsLong(o0, arg1);
        return arg1;
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
        return o0;
    }

    /** asText(Ljava/lang/String;)Ljava/lang/String; */
    public static Object asText$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        return o0;
    }

    /** binaryValue()[B */
    public static Object binaryValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
        o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self).getBinaryValue(o0);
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
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.TextNode ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.TextNode.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.TextNode) arg1)._value;
                    o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    return iA1;
                case 6:
                    return i0;
            }
        }
    }

    /** getBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public static Object getBinaryValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
                    o0 = ((api.java.lang.String) o0).trim();
                    i1 = ((api.java.lang.String) o0).length();
                    i1 = i1 >> 2;
                    i1 = i1 * 3;
                    i1 = i1 + 4;
                    o2 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.$allocate();
                    i3 = 0x10000;
                    i1 = api.java.lang.Math.min(i3, i1);
                    i3 = 16;
                    i1 = api.java.lang.Math.max(i3, i1);
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o2).$init(i1);
                case 1:
                    try {
                        ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decode(o0, o2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o2).toByteArray();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "Cannot access contents of TextNode as binary due to broken Base64 encoding: %s";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    o1 = byte[].class;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.com.fasterxml.jackson.databind.exc.InvalidFormatException.from(o2, arg1, o0, o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object getNodeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.STRING;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNull();
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeString(arg2);
                case 3:
                    return;
            }
        }
    }

    /** textValue()Ljava/lang/String; */
    public static Object textValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TextNode) self)._value;
        return o0;
    }
}
