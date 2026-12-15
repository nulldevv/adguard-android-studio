package lowered.com.fasterxml.jackson.databind.node;

/** TreeTraversingParser.java (com.fasterxml.jackson.databind.node.TreeTraversingParser) */
public final class TreeTraversingParser {
    public boolean _closed;
    /** Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public Object _nodeCursor;
    /** Lcom/fasterxml/jackson/core/ObjectCodec; */
    public Object _objectCodec;

    /** <init>(Lcom/fasterxml/jackson/databind/JsonNode;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JsonNode;Lcom/fasterxml/jackson/core/ObjectCodec;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).$init(i0);
        ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._objectCodec = arg2;
        arg2 = api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor.$allocate();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) arg2).$init(arg1, o0);
        ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor = arg2;
        return;
    }

    /** _handleEOF()V */
    public static void _handleEOF(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._closed;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._closed = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor = o0;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                case 2:
                    return;
            }
        }
    }

    /** currentNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object currentNode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._closed;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).currentNode();
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** currentNumericNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object currentNumericNode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNode();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).isNumber();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return o0;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.TreeNode) o0).asToken();
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Current token (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ") not numeric, cannot use numeric value accessors";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** getBigIntegerValue()Ljava/math/BigInteger; */
    public static Object getBigIntegerValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNumericNode();
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).bigIntegerValue();
        return o0;
    }

    /** getBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public static Object getBinaryValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNode();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.node.TextNode ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.TextNode.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.TextNode) o0).getBinaryValue(arg1);
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).binaryValue();
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getCodec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public static Object getCodec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._objectCodec;
        return o0;
    }

    /** getCurrentLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getCurrentLocation(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonLocation.NA;
        return o0;
    }

    /** getCurrentName()Ljava/lang/String; */
    public static Object getCurrentName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).getParent();
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).getCurrentName();
                case 6:
                    return o0;
            }
        }
    }

    /** getDecimalValue()Ljava/math/BigDecimal; */
    public static Object getDecimalValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNumericNode();
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).decimalValue();
        return o0;
    }

    /** getDoubleValue()D */
    public static double getDoubleValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNumericNode();
        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.JsonNode) o0).doubleValue());
        return Double.longBitsToDouble(l0);
    }

    /** getEmbeddedObject()Ljava/lang/Object; */
    public static Object getEmbeddedObject(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._closed;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNode();
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).isPojo();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.POJONode.class);
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) o0).getPojo();
                    return o0;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).isBinary();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.BinaryNode.class);
                    o0 = ((api.com.fasterxml.jackson.databind.node.BinaryNode) o0).binaryValue();
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getFloatValue()F */
    public static float getFloatValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNumericNode();
        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.JsonNode) o0).doubleValue());
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(i0);
    }

    /** getIntValue()I */
    public static int getIntValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNumericNode();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.NumericNode.class);
                    i1 = ((api.com.fasterxml.jackson.databind.node.NumericNode) o0).canConvertToInt();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.node.NumericNode) o0).intValue();
                    return i0;
            }
        }
    }

    /** getLongValue()J */
    public static long getLongValue(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNumericNode();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.NumericNode.class);
                    i1 = ((api.com.fasterxml.jackson.databind.node.NumericNode) o0).canConvertToLong();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong();
                case 2:
                    l0 = ((api.com.fasterxml.jackson.databind.node.NumericNode) o0).longValue();
                    return l0;
            }
        }
    }

    /** getNumberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object getNumberType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNumericNode();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.TreeNode) o0).numberType();
                case 3:
                    return o0;
            }
        }
    }

    /** getNumberValue()Ljava/lang/Number; */
    public static Object getNumberValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNumericNode();
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).numberValue();
        return o0;
    }

    /** getParsingContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParsingContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
        return o0;
    }

    /** getReadCapabilities()Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object getReadCapabilities(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser.DEFAULT_READ_CAPABILITIES;
        return o0;
    }

    /** getText()Ljava/lang/String; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._closed;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.node.TreeTraversingParser$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i0 = ((int[]) o0)[i2];
                    switch (i0) {
                        case 5: block = 13; continue;
                        case 6: block = 12; continue;
                        case 7: block = 11; continue;
                        case 8: block = 11; continue;
                        case 9: block = 4; continue;
                    }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNode();
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).isBinary();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).asText();
                    return o0;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).asString();
                case 10:
                    return o1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNode();
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).numberValue();
                    o0 = api.java.lang.String.valueOf(o0);
                    return o0;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNode();
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).textValue();
                    return o0;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).getCurrentName();
                    return o0;
            }
        }
    }

    /** getTextCharacters()[C */
    public static Object getTextCharacters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).getText();
        o0 = ((api.java.lang.String) o0).toCharArray();
        return o0;
    }

    /** getTextLength()I */
    public static int getTextLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).getText();
        i0 = ((api.java.lang.String) o0).length();
        return i0;
    }

    /** getTextOffset()I */
    public static int getTextOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getTokenLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getTokenLocation(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonLocation.NA;
        return o0;
    }

    /** hasTextCharacters()Z */
    public static int hasTextCharacters(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isClosed()Z */
    public static int isClosed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._closed;
        return i0;
    }

    /** isNaN()Z */
    public static int isNaN(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._closed;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).currentNode();
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.node.NumericNode ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.NumericNode.class);
                    i0 = ((api.com.fasterxml.jackson.databind.node.NumericNode) o0).isNaN();
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextToken(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).nextToken();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._closed = i1;
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o2 = api.com.fasterxml.jackson.databind.node.TreeTraversingParser$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                    if (i0 == i1) { block = 9; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i1 = 3;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    i1 = 4;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).getParent();
                    ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor = o0;
                    block = 10; continue;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).startArray();
                    ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor = o0;
                    block = 10; continue;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).startObject();
                    ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor = o0;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return o0;
            }
        }
    }

    /** overrideCurrentName(Ljava/lang/String;)V */
    public static void overrideCurrentName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).getParent();
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).overrideCurrentName(arg1);
                case 5:
                    return;
            }
        }
    }

    /** readBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/OutputStream;)I */
    public static int readBinaryValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self).getBinaryValue(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.io.OutputStream) arg2).write(arg1, i0, i1);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    return iA1;
                case 2:
                    return i0;
            }
        }
    }

    /** setCodec(Lcom/fasterxml/jackson/core/ObjectCodec;)V */
    public static void setCodec(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._objectCodec = arg1;
        return;
    }

    /** skipChildren()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object skipChildren(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).getParent();
                    ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor = o0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    block = 4; continue;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) o0).getParent();
                    ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) self)._nodeCursor = o0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                case 4:
                    return self;
            }
        }
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION;
        return o0;
    }
}
