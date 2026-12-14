package com.fasterxml.jackson.core;

/** TreeNode.java */
public interface TreeNode {
    com.fasterxml.jackson.core.JsonToken asToken();

    com.fasterxml.jackson.core.TreeNode at(com.fasterxml.jackson.core.JsonPointer jsonPointer);

    com.fasterxml.jackson.core.TreeNode at(String text);

    java.util.Iterator fieldNames();

    com.fasterxml.jackson.core.TreeNode get(int value);

    com.fasterxml.jackson.core.TreeNode get(String text);

    boolean isArray();

    boolean isContainerNode();

    boolean isMissingNode();

    boolean isObject();

    boolean isValueNode();

    com.fasterxml.jackson.core.JsonParser$NumberType numberType();

    com.fasterxml.jackson.core.TreeNode path(int value);

    com.fasterxml.jackson.core.TreeNode path(String text);

    int size();

    com.fasterxml.jackson.core.JsonParser traverse();

    com.fasterxml.jackson.core.JsonParser traverse(com.fasterxml.jackson.core.ObjectCodec objectCodec);
}
