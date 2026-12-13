package com.fasterxml.jackson.core;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public interface TreeNode {
    JsonToken asToken();

    /* JADX INFO: renamed from: at */
    TreeNode mo24678at(JsonPointer jsonPointer);

    /* JADX INFO: renamed from: at */
    TreeNode mo24679at(String str);

    Iterator<String> fieldNames();

    TreeNode get(int i10);

    TreeNode get(String str);

    boolean isArray();

    boolean isContainerNode();

    boolean isMissingNode();

    boolean isObject();

    boolean isValueNode();

    JsonParser.NumberType numberType();

    TreeNode path(int i10);

    TreeNode path(String str);

    int size();

    JsonParser traverse();

    JsonParser traverse(ObjectCodec objectCodec);
}
