package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.MessageLite;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractParser<MessageType extends MessageLite> implements InterfaceC7789a0<MessageType> {

    /* JADX INFO: renamed from: a */
    public static final ExtensionRegistryLite f26179a = ExtensionRegistryLite.m25671b();

    /* JADX INFO: renamed from: c */
    public final MessageType m25178c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m25179d(messagetype).m25647a().m24981k(messagetype);
    }

    /* JADX INFO: renamed from: d */
    public final UninitializedMessageException m25179d(MessageType messagetype) {
        return messagetype instanceof AbstractMessageLite ? ((AbstractMessageLite) messagetype).m25169l() : new UninitializedMessageException(messagetype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC7789a0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType mo25176a(ByteString3 byteString3, ExtensionRegistryLite extensionRegistryLite) {
        return (MessageType) m25178c(m25181f(byteString3, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: f */
    public MessageType m25181f(ByteString3 byteString3, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamMo25311q = byteString3.mo25311q();
        MessageType messagetypeMo25177b = mo25177b(codedInputStreamMo25311q, extensionRegistryLite);
        try {
            codedInputStreamMo25311q.mo25337a(0);
            return messagetypeMo25177b;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.m24981k(messagetypeMo25177b);
        }
    }
}
