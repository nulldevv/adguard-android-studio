package com.fasterxml.jackson.databind.node;

/** JsonNodeCreator.java */
public interface JsonNodeCreator {
    com.fasterxml.jackson.databind.node.ArrayNode arrayNode();

    com.fasterxml.jackson.databind.node.ArrayNode arrayNode(int value);

    com.fasterxml.jackson.databind.node.ValueNode binaryNode(byte[] array);

    com.fasterxml.jackson.databind.node.ValueNode binaryNode(byte[] array, int value, int value2);

    com.fasterxml.jackson.databind.node.ValueNode booleanNode(boolean flag);

    com.fasterxml.jackson.databind.node.ValueNode nullNode();

    com.fasterxml.jackson.databind.node.ValueNode numberNode(byte value);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(double value);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(float value);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(int value);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(long value);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(Byte item);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(Double item);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(Float item);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(Integer integer);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(Long item);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(Short item);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(java.math.BigDecimal bigDecimal);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(java.math.BigInteger bigInteger);

    com.fasterxml.jackson.databind.node.ValueNode numberNode(short value);

    com.fasterxml.jackson.databind.node.ObjectNode objectNode();

    com.fasterxml.jackson.databind.node.ValueNode pojoNode(Object object);

    com.fasterxml.jackson.databind.node.ValueNode rawValueNode(com.fasterxml.jackson.databind.util.RawValue rawValue);

    com.fasterxml.jackson.databind.node.ValueNode textNode(String text);
}
