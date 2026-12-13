package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.util.RawValue;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public interface JsonNodeCreator {
    ArrayNode arrayNode();

    ArrayNode arrayNode(int i9);

    ValueNode binaryNode(byte[] bArr);

    ValueNode binaryNode(byte[] bArr, int i9, int i10);

    ValueNode booleanNode(boolean z9);

    ValueNode nullNode();

    ValueNode numberNode(byte b9);

    ValueNode numberNode(double d9);

    ValueNode numberNode(float f9);

    ValueNode numberNode(int i9);

    ValueNode numberNode(long j9);

    ValueNode numberNode(Byte b9);

    ValueNode numberNode(Double d9);

    ValueNode numberNode(Float f9);

    ValueNode numberNode(Integer num);

    ValueNode numberNode(Long l9);

    ValueNode numberNode(Short sh);

    ValueNode numberNode(BigDecimal bigDecimal);

    ValueNode numberNode(BigInteger bigInteger);

    ValueNode numberNode(short s9);

    ObjectNode objectNode();

    ValueNode pojoNode(Object obj);

    ValueNode rawValueNode(RawValue rawValue);

    ValueNode textNode(String str);
}
