package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.x, reason: use source file name */
/* JADX INFO: compiled from: GeneratedMessageInfoFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class GeneratedMessageInfoFactory implements MessageInfoFactory {

    /* JADX INFO: renamed from: a */
    public static final GeneratedMessageInfoFactory f11962a = new GeneratedMessageInfoFactory();

    /* JADX INFO: renamed from: c */
    public static GeneratedMessageInfoFactory m13900c() {
        return f11962a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    /* JADX INFO: renamed from: a */
    public MessageInfo mo13046a(Class<?> cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (MessageInfo) GeneratedMessageLite.m13914y(cls.asSubclass(GeneratedMessageLite.class)).m13924n();
        } catch (Exception e9) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e9);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    /* JADX INFO: renamed from: b */
    public boolean mo13047b(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }
}
