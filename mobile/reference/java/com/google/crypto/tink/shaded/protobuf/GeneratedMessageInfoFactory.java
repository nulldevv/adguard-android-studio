package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.x, reason: use source file name */
/* JADX INFO: compiled from: GeneratedMessageInfoFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class GeneratedMessageInfoFactory implements MessageInfoFactory {

    /* JADX INFO: renamed from: a */
    public static final GeneratedMessageInfoFactory f26349a = new GeneratedMessageInfoFactory();

    /* JADX INFO: renamed from: c */
    public static GeneratedMessageInfoFactory m25879c() {
        return f26349a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    /* JADX INFO: renamed from: a */
    public MessageInfo mo25025a(Class<?> cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (MessageInfo) GeneratedMessageLite.m25893y(cls.asSubclass(GeneratedMessageLite.class)).m25903n();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    /* JADX INFO: renamed from: b */
    public boolean mo25026b(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }
}
