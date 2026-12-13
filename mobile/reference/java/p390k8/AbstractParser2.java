package p390k8;

import java.io.IOException;
import java.io.InputStream;
import p390k8.MessageLite2;

/* JADX INFO: renamed from: k8.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractParser2<MessageType extends MessageLite2> implements InterfaceC9292s<MessageType> {

    /* JADX INFO: renamed from: a */
    public static final ExtensionRegistryLite2 f36571a = ExtensionRegistryLite2.m34025c();

    /* JADX INFO: renamed from: e */
    public final MessageType m33863e(MessageType messagetype) throws InvalidProtocolBufferException2 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m33864f(messagetype).m34164a().m34102i(messagetype);
    }

    /* JADX INFO: renamed from: f */
    public final UninitializedMessageException2 m33864f(MessageType messagetype) {
        return messagetype instanceof AbstractMessageLite2 ? ((AbstractMessageLite2) messagetype).m33857g() : new UninitializedMessageException2(messagetype);
    }

    @Override // p390k8.InterfaceC9292s
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageType mo33861b(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return (MessageType) m33863e(m33868j(inputStream, extensionRegistryLite2));
    }

    @Override // p390k8.InterfaceC9292s
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageType mo33862c(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return (MessageType) m33863e(m33869k(inputStream, extensionRegistryLite2));
    }

    @Override // p390k8.InterfaceC9292s
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageType mo33860a(ByteString4 byteString4, ExtensionRegistryLite2 extensionRegistryLite2) {
        return (MessageType) m33863e(m33870l(byteString4, extensionRegistryLite2));
    }

    /* JADX INFO: renamed from: j */
    public MessageType m33868j(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return (MessageType) m33869k(new AbstractMessageLite2.a.C11604a(inputStream, CodedInputStream2.m33901B(i10, inputStream)), extensionRegistryLite2);
        } catch (IOException e10) {
            throw new InvalidProtocolBufferException2(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: k */
    public MessageType m33869k(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        CodedInputStream2 codedInputStream2M33904g = CodedInputStream2.m33904g(inputStream);
        MessageType messagetypeMo26458d = mo26458d(codedInputStream2M33904g, extensionRegistryLite2);
        try {
            codedInputStream2M33904g.m33925a(0);
            return messagetypeMo26458d;
        } catch (InvalidProtocolBufferException2 e10) {
            throw e10.m34102i(messagetypeMo26458d);
        }
    }

    /* JADX INFO: renamed from: l */
    public MessageType m33870l(ByteString4 byteString4, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        CodedInputStream2 codedInputStream2Mo33888q = byteString4.mo33888q();
        MessageType messagetypeMo26458d = mo26458d(codedInputStream2Mo33888q, extensionRegistryLite2);
        try {
            codedInputStream2Mo33888q.m33925a(0);
            return messagetypeMo26458d;
        } catch (InvalidProtocolBufferException2 e10) {
            throw e10.m34102i(messagetypeMo26458d);
        }
    }
}
