package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.J, reason: use source file name */
/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ManifestSchemaFactory implements SchemaFactory {

    /* JADX INFO: renamed from: b */
    public static final MessageInfoFactory f26146b = new a();

    /* JADX INFO: renamed from: a */
    public final MessageInfoFactory f26147a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.J$a */
    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public class a implements MessageInfoFactory {
        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        /* JADX INFO: renamed from: a */
        public MessageInfo mo25025a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        /* JADX INFO: renamed from: b */
        public boolean mo25026b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.J$b */
    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public static class b implements MessageInfoFactory {

        /* JADX INFO: renamed from: a */
        public MessageInfoFactory[] f26148a;

        public b(MessageInfoFactory... messageInfoFactoryArr) {
            this.f26148a = messageInfoFactoryArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        /* JADX INFO: renamed from: a */
        public MessageInfo mo25025a(Class<?> cls) {
            for (MessageInfoFactory messageInfoFactory : this.f26148a) {
                if (messageInfoFactory.mo25026b(cls)) {
                    return messageInfoFactory.mo25025a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        /* JADX INFO: renamed from: b */
        public boolean mo25026b(Class<?> cls) {
            for (MessageInfoFactory messageInfoFactory : this.f26148a) {
                if (messageInfoFactory.mo25026b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public ManifestSchemaFactory() {
        this(m25020b());
    }

    /* JADX INFO: renamed from: b */
    public static MessageInfoFactory m25020b() {
        return new b(GeneratedMessageInfoFactory.m25879c(), m25021c());
    }

    /* JADX INFO: renamed from: c */
    public static MessageInfoFactory m25021c() {
        try {
            return (MessageInfoFactory) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f26146b;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m25022d(MessageInfo messageInfo) {
        return messageInfo.mo25057c() == ProtoSyntax.PROTO2;
    }

    /* JADX INFO: renamed from: e */
    public static <T> Schema<T> m25023e(Class<T> cls, MessageInfo messageInfo) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            return m25022d(messageInfo) ? MessageSchema.m25082U(cls, messageInfo, NewInstanceSchemas.m25164b(), ListFieldSchema.m25001b(), SchemaUtil.m25413M(), ExtensionSchemas.m25725b(), MapFieldSchemas.m25053b()) : MessageSchema.m25082U(cls, messageInfo, NewInstanceSchemas.m25164b(), ListFieldSchema.m25001b(), SchemaUtil.m25413M(), null, MapFieldSchemas.m25053b());
        }
        return m25022d(messageInfo) ? MessageSchema.m25082U(cls, messageInfo, NewInstanceSchemas.m25163a(), ListFieldSchema.m25000a(), SchemaUtil.m25408H(), ExtensionSchemas.m25724a(), MapFieldSchemas.m25052a()) : MessageSchema.m25082U(cls, messageInfo, NewInstanceSchemas.m25163a(), ListFieldSchema.m25000a(), SchemaUtil.m25409I(), null, MapFieldSchemas.m25052a());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.SchemaFactory
    /* JADX INFO: renamed from: a */
    public <T> Schema<T> mo25024a(Class<T> cls) {
        SchemaUtil.m25410J(cls);
        MessageInfo messageInfoMo25025a = this.f26147a.mo25025a(cls);
        if (messageInfoMo25025a.mo25055a()) {
            return GeneratedMessageLite.class.isAssignableFrom(cls) ? MessageSetSchema.m25159m(SchemaUtil.m25413M(), ExtensionSchemas.m25725b(), messageInfoMo25025a.mo25056b()) : MessageSetSchema.m25159m(SchemaUtil.m25408H(), ExtensionSchemas.m25724a(), messageInfoMo25025a.mo25056b());
        }
        return m25023e(cls, messageInfoMo25025a);
    }

    public ManifestSchemaFactory(MessageInfoFactory messageInfoFactory) {
        this.f26147a = (MessageInfoFactory) Internal2.m24955b(messageInfoFactory, "messageInfoFactory");
    }
}
