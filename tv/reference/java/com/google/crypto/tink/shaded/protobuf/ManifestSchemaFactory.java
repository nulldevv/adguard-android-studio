package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.J, reason: use source file name */
/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ManifestSchemaFactory implements SchemaFactory {

    /* JADX INFO: renamed from: b */
    public static final MessageInfoFactory f11759b = new a();

    /* JADX INFO: renamed from: a */
    public final MessageInfoFactory f11760a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.J$a */
    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public class a implements MessageInfoFactory {
        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        /* JADX INFO: renamed from: a */
        public MessageInfo mo13046a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        /* JADX INFO: renamed from: b */
        public boolean mo13047b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.J$b */
    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public static class b implements MessageInfoFactory {

        /* JADX INFO: renamed from: a */
        public MessageInfoFactory[] f11761a;

        public b(MessageInfoFactory... messageInfoFactoryArr) {
            this.f11761a = messageInfoFactoryArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        /* JADX INFO: renamed from: a */
        public MessageInfo mo13046a(Class<?> cls) {
            for (MessageInfoFactory messageInfoFactory : this.f11761a) {
                if (messageInfoFactory.mo13047b(cls)) {
                    return messageInfoFactory.mo13046a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        /* JADX INFO: renamed from: b */
        public boolean mo13047b(Class<?> cls) {
            for (MessageInfoFactory messageInfoFactory : this.f11761a) {
                if (messageInfoFactory.mo13047b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public ManifestSchemaFactory() {
        this(m13041b());
    }

    /* JADX INFO: renamed from: b */
    public static MessageInfoFactory m13041b() {
        return new b(GeneratedMessageInfoFactory.m13900c(), m13042c());
    }

    /* JADX INFO: renamed from: c */
    public static MessageInfoFactory m13042c() {
        try {
            return (MessageInfoFactory) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f11759b;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m13043d(MessageInfo messageInfo) {
        return messageInfo.mo13078c() == ProtoSyntax.PROTO2;
    }

    /* JADX INFO: renamed from: e */
    public static <T> Schema<T> m13044e(Class<T> cls, MessageInfo messageInfo) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            return m13043d(messageInfo) ? MessageSchema.m13103U(cls, messageInfo, NewInstanceSchemas.m13185b(), ListFieldSchema.m13022b(), SchemaUtil.m13434M(), ExtensionSchemas.m13746b(), MapFieldSchemas.m13074b()) : MessageSchema.m13103U(cls, messageInfo, NewInstanceSchemas.m13185b(), ListFieldSchema.m13022b(), SchemaUtil.m13434M(), null, MapFieldSchemas.m13074b());
        }
        return m13043d(messageInfo) ? MessageSchema.m13103U(cls, messageInfo, NewInstanceSchemas.m13184a(), ListFieldSchema.m13021a(), SchemaUtil.m13429H(), ExtensionSchemas.m13745a(), MapFieldSchemas.m13073a()) : MessageSchema.m13103U(cls, messageInfo, NewInstanceSchemas.m13184a(), ListFieldSchema.m13021a(), SchemaUtil.m13430I(), null, MapFieldSchemas.m13073a());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.SchemaFactory
    /* JADX INFO: renamed from: a */
    public <T> Schema<T> mo13045a(Class<T> cls) {
        SchemaUtil.m13431J(cls);
        MessageInfo messageInfoMo13046a = this.f11760a.mo13046a(cls);
        if (messageInfoMo13046a.mo13076a()) {
            return GeneratedMessageLite.class.isAssignableFrom(cls) ? MessageSetSchema.m13180m(SchemaUtil.m13434M(), ExtensionSchemas.m13746b(), messageInfoMo13046a.mo13077b()) : MessageSetSchema.m13180m(SchemaUtil.m13429H(), ExtensionSchemas.m13745a(), messageInfoMo13046a.mo13077b());
        }
        return m13044e(cls, messageInfoMo13046a);
    }

    public ManifestSchemaFactory(MessageInfoFactory messageInfoFactory) {
        this.f11760a = (MessageInfoFactory) Internal2.m12976b(messageInfoFactory, "messageInfoFactory");
    }
}
