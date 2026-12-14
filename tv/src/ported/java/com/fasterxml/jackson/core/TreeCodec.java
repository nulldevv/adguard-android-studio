package com.fasterxml.jackson.core;

/** TreeCodec.java */
public abstract class TreeCodec {
    public TreeCodec() {}

    public abstract com.fasterxml.jackson.core.TreeNode createArrayNode();

    public abstract com.fasterxml.jackson.core.TreeNode createObjectNode();

    public com.fasterxml.jackson.core.TreeNode missingNode() {
        return null;
    }

    public com.fasterxml.jackson.core.TreeNode nullNode() {
        return null;
    }

    public abstract com.fasterxml.jackson.core.TreeNode readTree(com.fasterxml.jackson.core.JsonParser jsonParser);

    public abstract com.fasterxml.jackson.core.JsonParser treeAsTokens(com.fasterxml.jackson.core.TreeNode treeNode);

    public abstract void writeTree(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.core.TreeNode treeNode);
}
