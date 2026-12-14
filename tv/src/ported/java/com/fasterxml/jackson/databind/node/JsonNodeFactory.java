package com.fasterxml.jackson.databind.node;

/** JsonNodeFactory.java */
public class JsonNodeFactory implements java.io.Serializable, com.fasterxml.jackson.databind.node.JsonNodeCreator {
    private static final com.fasterxml.jackson.databind.node.JsonNodeFactory decimalsAsIs;
    private static final com.fasterxml.jackson.databind.node.JsonNodeFactory decimalsNormalized;
    public static final com.fasterxml.jackson.databind.node.JsonNodeFactory instance;
    private static final long serialVersionUID = 1L;
    private final boolean _cfgBigDecimalExact;

    static {
        com.fasterxml.jackson.databind.node.JsonNodeFactory jsonNodeFactory = new com.fasterxml.jackson.databind.node.JsonNodeFactory(false);
        decimalsNormalized = jsonNodeFactory;
        com.fasterxml.jackson.databind.node.JsonNodeFactory jsonNodeFactory2 = new com.fasterxml.jackson.databind.node.JsonNodeFactory(true);
        decimalsAsIs = jsonNodeFactory2;
        instance = jsonNodeFactory;
    }

    public JsonNodeFactory() {
        this(false);
    }

    public JsonNodeFactory(boolean flag) {
        this._cfgBigDecimalExact = flag;
    }

    public static com.fasterxml.jackson.databind.node.JsonNodeFactory withExactBigDecimals(boolean flag) {
        if (!flag) {
            return com.fasterxml.jackson.databind.node.JsonNodeFactory.decimalsNormalized;
        }
        com.fasterxml.jackson.databind.node.JsonNodeFactory jsonNodeFactory = com.fasterxml.jackson.databind.node.JsonNodeFactory.decimalsAsIs;
        return jsonNodeFactory;
    }

    public boolean _inIntRange(long value) {
        int value2 = (int) value;
        long value3 = (long) value2;
        int value4 = Long.compare(value3, value);
        if (value4 != 0) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.databind.node.ArrayNode arrayNode() {
        return new com.fasterxml.jackson.databind.node.ArrayNode(this);
    }

    public com.fasterxml.jackson.databind.node.ArrayNode arrayNode(int value) {
        return new com.fasterxml.jackson.databind.node.ArrayNode(this, value);
    }

    public com.fasterxml.jackson.databind.node.BinaryNode binaryNodeTyped(byte[] array) {
        return com.fasterxml.jackson.databind.node.BinaryNode.valueOf(array);
    }

    public com.fasterxml.jackson.databind.node.BinaryNode binaryNodeTyped(byte[] array, int value, int value2) {
        return com.fasterxml.jackson.databind.node.BinaryNode.valueOf(array, value, value2);
    }

    public com.fasterxml.jackson.databind.node.ValueNode binaryNode(byte[] array) {
        com.fasterxml.jackson.databind.node.BinaryNode binaryNode = this.binaryNodeTyped(array);
        return binaryNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode binaryNode(byte[] array, int value, int value2) {
        com.fasterxml.jackson.databind.node.BinaryNode binaryNode = this.binaryNodeTyped(array, value, value2);
        return binaryNode;
    }

    public com.fasterxml.jackson.databind.node.BooleanNode booleanNodeTyped(boolean flag) {
        if (!flag) {
            return com.fasterxml.jackson.databind.node.BooleanNode.getFalse();
        }
        com.fasterxml.jackson.databind.node.BooleanNode booleanNode = com.fasterxml.jackson.databind.node.BooleanNode.getTrue();
        return booleanNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode booleanNode(boolean flag) {
        com.fasterxml.jackson.databind.node.BooleanNode booleanNode = this.booleanNodeTyped(flag);
        return booleanNode;
    }

    public com.fasterxml.jackson.databind.JsonNode missingNode() {
        com.fasterxml.jackson.databind.node.MissingNode missingNode = com.fasterxml.jackson.databind.node.MissingNode.getInstance();
        return missingNode;
    }

    public com.fasterxml.jackson.databind.node.NullNode nullNodeTyped() {
        return com.fasterxml.jackson.databind.node.NullNode.getInstance();
    }

    public com.fasterxml.jackson.databind.node.ValueNode nullNode() {
        com.fasterxml.jackson.databind.node.NullNode nullNode = this.nullNodeTyped();
        return nullNode;
    }

    public com.fasterxml.jackson.databind.node.NumericNode numberNodeTyped(byte value) {
        com.fasterxml.jackson.databind.node.IntNode intNode = com.fasterxml.jackson.databind.node.IntNode.valueOf((int) value);
        return intNode;
    }

    public com.fasterxml.jackson.databind.node.NumericNode numberNodeTyped(double value) {
        com.fasterxml.jackson.databind.node.DoubleNode doubleNode = com.fasterxml.jackson.databind.node.DoubleNode.valueOf(value);
        return doubleNode;
    }

    public com.fasterxml.jackson.databind.node.NumericNode numberNodeTyped(float value) {
        com.fasterxml.jackson.databind.node.FloatNode floatNode = com.fasterxml.jackson.databind.node.FloatNode.valueOf(value);
        return floatNode;
    }

    public com.fasterxml.jackson.databind.node.NumericNode numberNodeTyped(int value) {
        com.fasterxml.jackson.databind.node.IntNode intNode = com.fasterxml.jackson.databind.node.IntNode.valueOf(value);
        return intNode;
    }

    public com.fasterxml.jackson.databind.node.NumericNode numberNodeTyped(long value) {
        com.fasterxml.jackson.databind.node.LongNode longNode = com.fasterxml.jackson.databind.node.LongNode.valueOf(value);
        return longNode;
    }

    public com.fasterxml.jackson.databind.node.NumericNode numberNodeTyped(short value) {
        com.fasterxml.jackson.databind.node.ShortNode shortNode = com.fasterxml.jackson.databind.node.ShortNode.valueOf(value);
        return shortNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(byte value) {
        com.fasterxml.jackson.databind.node.NumericNode numericNode = this.numberNodeTyped(value);
        return numericNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(double value) {
        com.fasterxml.jackson.databind.node.NumericNode numericNode = this.numberNodeTyped(value);
        return numericNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(float value) {
        com.fasterxml.jackson.databind.node.NumericNode numericNode = this.numberNodeTyped(value);
        return numericNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(int value) {
        com.fasterxml.jackson.databind.node.NumericNode numericNode = this.numberNodeTyped(value);
        return numericNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(long value) {
        com.fasterxml.jackson.databind.node.NumericNode numericNode = this.numberNodeTyped(value);
        return numericNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(Byte item) {
        if (item != null) {
            int value = item.intValue();
            com.fasterxml.jackson.databind.node.IntNode intNode = com.fasterxml.jackson.databind.node.IntNode.valueOf(value);
            return intNode;
        }
        com.fasterxml.jackson.databind.node.NullNode nullNode = this.nullNodeTyped();
        return nullNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(Double item) {
        if (item != null) {
            double value = item.doubleValue();
            com.fasterxml.jackson.databind.node.DoubleNode doubleNode = com.fasterxml.jackson.databind.node.DoubleNode.valueOf(value);
            return doubleNode;
        }
        com.fasterxml.jackson.databind.node.NullNode nullNode = this.nullNodeTyped();
        return nullNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(Float item) {
        if (item != null) {
            float value = item.floatValue();
            com.fasterxml.jackson.databind.node.FloatNode floatNode = com.fasterxml.jackson.databind.node.FloatNode.valueOf(value);
            return floatNode;
        }
        com.fasterxml.jackson.databind.node.NullNode nullNode = this.nullNodeTyped();
        return nullNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(Integer integer) {
        if (integer != null) {
            int value = integer.intValue();
            com.fasterxml.jackson.databind.node.IntNode intNode = com.fasterxml.jackson.databind.node.IntNode.valueOf(value);
            return intNode;
        }
        com.fasterxml.jackson.databind.node.NullNode nullNode = this.nullNodeTyped();
        return nullNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(Long item) {
        if (item != null) {
            long value = item.longValue();
            com.fasterxml.jackson.databind.node.LongNode longNode = com.fasterxml.jackson.databind.node.LongNode.valueOf(value);
            return longNode;
        }
        com.fasterxml.jackson.databind.node.NullNode nullNode = this.nullNodeTyped();
        return nullNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(Short item) {
        if (item != null) {
            short value = item.shortValue();
            com.fasterxml.jackson.databind.node.ShortNode shortNode = com.fasterxml.jackson.databind.node.ShortNode.valueOf(value);
            return shortNode;
        }
        com.fasterxml.jackson.databind.node.NullNode nullNode = this.nullNodeTyped();
        return nullNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(java.math.BigDecimal bigDecimal) {
        if (bigDecimal != null) {
            boolean flag = this._cfgBigDecimalExact;
            if (!flag) {
                java.math.BigDecimal bigDecimal2 = java.math.BigDecimal.ZERO;
                int value = bigDecimal.compareTo(bigDecimal2);
                if (value != 0) {
                    java.math.BigDecimal bigDecimal3 = com.fasterxml.jackson.databind.node.a.a(bigDecimal);
                    com.fasterxml.jackson.databind.node.DecimalNode decimalNode = com.fasterxml.jackson.databind.node.DecimalNode.valueOf(bigDecimal3);
                    return decimalNode;
                }
                com.fasterxml.jackson.databind.node.DecimalNode decimalNode2 = com.fasterxml.jackson.databind.node.DecimalNode.ZERO;
                return decimalNode2;
            }
            com.fasterxml.jackson.databind.node.DecimalNode decimalNode3 = com.fasterxml.jackson.databind.node.DecimalNode.valueOf(bigDecimal);
            return decimalNode3;
        }
        com.fasterxml.jackson.databind.node.NullNode nullNode = this.nullNodeTyped();
        return nullNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(java.math.BigInteger bigInteger) {
        if (bigInteger != null) {
            com.fasterxml.jackson.databind.node.BigIntegerNode bigIntegerNode = com.fasterxml.jackson.databind.node.BigIntegerNode.valueOf(bigInteger);
            return bigIntegerNode;
        }
        com.fasterxml.jackson.databind.node.NullNode nullNode = this.nullNodeTyped();
        return nullNode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode numberNode(short value) {
        com.fasterxml.jackson.databind.node.NumericNode numericNode = this.numberNodeTyped(value);
        return numericNode;
    }

    public com.fasterxml.jackson.databind.node.ObjectNode objectNode() {
        return new com.fasterxml.jackson.databind.node.ObjectNode(this);
    }

    public com.fasterxml.jackson.databind.node.ValueNode pojoNode(Object object) {
        com.fasterxml.jackson.databind.node.POJONode pOJONode = new com.fasterxml.jackson.databind.node.POJONode(object);
        return pOJONode;
    }

    public com.fasterxml.jackson.databind.node.ValueNode rawValueNode(com.fasterxml.jackson.databind.util.RawValue rawValue) {
        com.fasterxml.jackson.databind.node.POJONode pOJONode = new com.fasterxml.jackson.databind.node.POJONode((Object) rawValue);
        return pOJONode;
    }

    public com.fasterxml.jackson.databind.node.TextNode textNodeTyped(String text) {
        return com.fasterxml.jackson.databind.node.TextNode.valueOf(text);
    }

    public com.fasterxml.jackson.databind.node.ValueNode textNode(String text) {
        com.fasterxml.jackson.databind.node.TextNode textNode = this.textNodeTyped(text);
        return textNode;
    }
}
