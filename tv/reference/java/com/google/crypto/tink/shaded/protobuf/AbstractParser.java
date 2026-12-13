package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.MessageLite;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractParser<MessageType extends MessageLite> implements Parser2<MessageType> {

    /* JADX INFO: renamed from: a */
    public static final ExtensionRegistryLite f11792a = ExtensionRegistryLite.m13692b();

    /* JADX INFO: renamed from: c */
    public final MessageType m13199c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m13200d(messagetype).m13668a().m13002k(messagetype);
    }

    /* JADX INFO: renamed from: d */
    public final UninitializedMessageException m13200d(MessageType messagetype) {
        return messagetype instanceof AbstractMessageLite ? ((AbstractMessageLite) messagetype).m13190l() : new UninitializedMessageException(messagetype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Parser2
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType mo13197a(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (MessageType) m13199c(m13202f(byteString, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: f */
    public MessageType m13202f(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamMo13332r = byteString.mo13332r();
        MessageType messagetypeMo13198b = mo13198b(codedInputStreamMo13332r, extensionRegistryLite);
        try {
            codedInputStreamMo13332r.mo13358a(0);
            return messagetypeMo13198b;
        } catch (InvalidProtocolBufferException e9) {
            throw e9.m13002k(messagetypeMo13198b);
        }
    }
}
