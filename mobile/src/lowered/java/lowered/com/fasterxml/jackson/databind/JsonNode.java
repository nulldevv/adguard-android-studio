package lowered.com.fasterxml.jackson.databind;

/** JsonNode.java (com.fasterxml.jackson.databind.JsonNode) */
public abstract class JsonNode {

    /** _at(Lcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object _at(Object arg1);

    /** asText()Ljava/lang/String; */
    public abstract String asText$();

    /** deepCopy()Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object deepCopy();

    /** equals(Ljava/lang/Object;)Z */
    public abstract boolean $equals$(Object arg1);

    /** findParent(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object findParent(String arg1);

    /** findParents(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public abstract Object findParents$(String arg1, Object arg2);

    /** findPath(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object findPath(String arg1);

    /** findValue(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object findValue(String arg1);

    /** findValues(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public abstract Object findValues$(String arg1, Object arg2);

    /** findValuesAsText(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public abstract Object findValuesAsText$(String arg1, Object arg2);

    /** get(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object get$(int arg1);

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public abstract Object getNodeType();

    /** path(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object path$(int arg1);

    /** path(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object path$$(String arg1);

    /** toString()Ljava/lang/String; */
    public abstract String $toString();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonSerializable$Base) self).$init();
        return;
    }

    /** _reportRequiredViolation(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _reportRequiredViolation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        arg1 = api.java.lang.String.format(arg1, arg2);
        ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** _this()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _this(Object self) throws Throwable {
        return self;
    }

    /** asBoolean()Z */
    public static int asBoolean(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).asBoolean(i0);
        return i0;
    }

    /** asBoolean(Z)Z */
    public static int asBoolean$2(Object self, int arg1) throws Throwable {
        return arg1;
    }

    /** asDouble()D */
    public static double asDouble(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.JsonNode) self).asDouble(Double.longBitsToDouble(l0)));
        return Double.longBitsToDouble(l0);
    }

    /** asDouble(D)D */
    public static double asDouble$2(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        return Double.longBitsToDouble(bits1);
    }

    /** asInt()I */
    public static int asInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).asInt(i0);
        return i0;
    }

    /** asInt(I)I */
    public static int asInt$2(Object self, int arg1) throws Throwable {
        return arg1;
    }

    /** asLong()J */
    public static long asLong(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).asLong(l0);
        return l0;
    }

    /** asLong(J)J */
    public static long asLong$2(Object self, long arg1) throws Throwable {
        return arg1;
    }

    /** asText(Ljava/lang/String;)Ljava/lang/String; */
    public static Object asText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).asText();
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

    /** at(Lcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object at(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).at(arg1);
        return arg1;
    }

    /** at(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object at$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).at$2(arg1);
        return arg1;
    }

    /** at(Lcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object at$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonPointer) arg1).matches();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._at(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.node.MissingNode.getInstance();
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonPointer) arg1).tail();
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).at(arg1);
                    return arg1;
            }
        }
    }

    /** at(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object at$4(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.core.JsonPointer.compile(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).at(arg1);
        return arg1;
    }

    /** bigIntegerValue()Ljava/math/BigInteger; */
    public static Object bigIntegerValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.math.BigInteger.ZERO;
        return o0;
    }

    /** binaryValue()[B */
    public static Object binaryValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** booleanValue()Z */
    public static int booleanValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canConvertToExactIntegral()Z */
    public static int canConvertToExactIntegral(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).isIntegralNumber();
        return i0;
    }

    /** canConvertToInt()Z */
    public static int canConvertToInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canConvertToLong()Z */
    public static int canConvertToLong(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** decimalValue()Ljava/math/BigDecimal; */
    public static Object decimalValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.math.BigDecimal.ZERO;
        return o0;
    }

    /** doubleValue()D */
    public static double doubleValue(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        return Double.longBitsToDouble(l0);
    }

    /** elements()Ljava/util/Iterator; */
    public static Object elements(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.emptyIterator();
        return o0;
    }

    /** equals(Ljava/util/Comparator;Lcom/fasterxml/jackson/databind/JsonNode;)Z */
    public static int $equals(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.Comparator) arg1).compare(self, arg2);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** fieldNames()Ljava/util/Iterator; */
    public static Object fieldNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.emptyIterator();
        return o0;
    }

    /** fields()Ljava/util/Iterator; */
    public static Object fields(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.emptyIterator();
        return o0;
    }

    /** findParents(Ljava/lang/String;)Ljava/util/List; */
    public static Object findParents(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).findParents(arg1, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.Collections.emptyList();
                case 2:
                    return arg1;
            }
        }
    }

    /** findValues(Ljava/lang/String;)Ljava/util/List; */
    public static Object findValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).findValues(arg1, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.Collections.emptyList();
                case 2:
                    return arg1;
            }
        }
    }

    /** findValuesAsText(Ljava/lang/String;)Ljava/util/List; */
    public static Object findValuesAsText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).findValuesAsText(arg1, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.Collections.emptyList();
                case 2:
                    return arg1;
            }
        }
    }

    /** floatValue()F */
    public static float floatValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return Float.intBitsToFloat(i0);
    }

    /** get(I)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).get(arg1);
        return oA1;
    }

    /** get(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).get(arg1);
        return arg1;
    }

    /** get(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object get$3(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** has(I)Z */
    public static int has(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).get(arg1);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** has(Ljava/lang/String;)Z */
    public static int has$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).get(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** hasNonNull(I)Z */
    public static int hasNonNull(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).get(arg1);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) oA1).isNull();
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** hasNonNull(Ljava/lang/String;)Z */
    public static int hasNonNull$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).get(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).isNull();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** intValue()I */
    public static int intValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isArray()Z */
    public static int isArray(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isBigDecimal()Z */
    public static int isBigDecimal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isBigInteger()Z */
    public static int isBigInteger(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isBinary()Z */
    public static int isBinary(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).getNodeType();
                    o1 = api.com.fasterxml.jackson.databind.node.JsonNodeType.BINARY;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isBoolean()Z */
    public static int isBoolean(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).getNodeType();
                    o1 = api.com.fasterxml.jackson.databind.node.JsonNodeType.BOOLEAN;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isContainerNode()Z */
    public static int isContainerNode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).getNodeType();
                    o1 = api.com.fasterxml.jackson.databind.node.JsonNodeType.OBJECT;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.node.JsonNodeType.ARRAY;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isDouble()Z */
    public static int isDouble(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isFloat()Z */
    public static int isFloat(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isFloatingPointNumber()Z */
    public static int isFloatingPointNumber(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isInt()Z */
    public static int isInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isIntegralNumber()Z */
    public static int isIntegralNumber(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isLong()Z */
    public static int isLong(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isMissingNode()Z */
    public static int isMissingNode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isNull()Z */
    public static int isNull(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).getNodeType();
                    o1 = api.com.fasterxml.jackson.databind.node.JsonNodeType.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isNumber()Z */
    public static int isNumber(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).getNodeType();
                    o1 = api.com.fasterxml.jackson.databind.node.JsonNodeType.NUMBER;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isObject()Z */
    public static int isObject(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isPojo()Z */
    public static int isPojo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).getNodeType();
                    o1 = api.com.fasterxml.jackson.databind.node.JsonNodeType.POJO;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isShort()Z */
    public static int isShort(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isTextual()Z */
    public static int isTextual(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).getNodeType();
                    o1 = api.com.fasterxml.jackson.databind.node.JsonNodeType.STRING;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isValueNode()Z */
    public static int isValueNode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.JsonNode$1.$SwitchMap$com$fasterxml$jackson$databind$node$JsonNodeType;
                    o1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).getNodeType();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    i2 = 3;
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).elements();
        return o0;
    }

    /** longValue()J */
    public static long longValue(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        return l0;
    }

    /** numberValue()Ljava/lang/Number; */
    public static Object numberValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** path(I)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object path(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).path(arg1);
        return oA1;
    }

    /** path(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object path$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).path(arg1);
        return arg1;
    }

    /** require()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object require(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._this();
        return o0;
    }

    /** requireNonNull()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object requireNonNull(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._this();
        return o0;
    }

    /** required(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object required(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = ((api.java.lang.Object) self).$getClass();
        oA1 = ((api.java.lang.Class) oA1).getName();
        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
        o0 = "Node of type `%s` has no indexed values";
        oA1 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o0, oA1);
        oA1 = bridge.Runtime.cast(oA1, api.com.fasterxml.jackson.databind.JsonNode.class);
        return oA1;
    }

    /** required(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object required$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.java.lang.Object) self).$getClass();
        arg1 = ((api.java.lang.Class) arg1).getName();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        o0 = "Node of type `%s` has no fields";
        arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
        return arg1;
    }

    /** requiredAt(Lcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object requiredAt(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.JsonPointer) o0).matches();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.JsonNode) o1)._at(o0);
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o2 = "No node at \'%s\' (unmatched part: \'%s\')";
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o0};
                    ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o2, o3);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) o0).tail();
                    block = 1; continue;
            }
        }
    }

    /** requiredAt(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object requiredAt$2(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.core.JsonPointer.compile(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).requiredAt(arg1);
        return arg1;
    }

    /** shortValue()S */
    public static int shortValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** textValue()Ljava/lang/String; */
    public static Object textValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** toPrettyString()Ljava/lang/String; */
    public static Object toPrettyString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).$toString();
        return o0;
    }

    /** with(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "JsonNode not of type ObjectNode (but ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "), cannot call with() on it";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** withArray(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object withArray(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "JsonNode not of type ObjectNode (but ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "), cannot call withArray() on it";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }
}
