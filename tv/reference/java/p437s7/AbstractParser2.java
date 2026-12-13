package p437s7;

import java.io.IOException;
import java.io.InputStream;
import p437s7.MessageLite2;

/* JADX INFO: renamed from: s7.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractParser2<MessageType extends MessageLite2> implements Parser9<MessageType> {

    /* JADX INFO: renamed from: a */
    public static final ExtensionRegistryLite2 f20250a = ExtensionRegistryLite2.m24085c();

    /* JADX INFO: renamed from: e */
    public final MessageType m23923e(MessageType messagetype) throws InvalidProtocolBufferException2 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m23924f(messagetype).m24224a().m24162i(messagetype);
    }

    /* JADX INFO: renamed from: f */
    public final UninitializedMessageException2 m23924f(MessageType messagetype) {
        return messagetype instanceof AbstractMessageLite2 ? ((AbstractMessageLite2) messagetype).m23917g() : new UninitializedMessageException2(messagetype);
    }

    @Override // p437s7.Parser9
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageType mo23922d(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return (MessageType) m23923e(m23928j(inputStream, extensionRegistryLite2));
    }

    @Override // p437s7.Parser9
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageType mo23920a(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return (MessageType) m23923e(m23929k(inputStream, extensionRegistryLite2));
    }

    @Override // p437s7.Parser9
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageType mo23921c(ByteString4 byteString4, ExtensionRegistryLite2 extensionRegistryLite2) {
        return (MessageType) m23923e(m23930l(byteString4, extensionRegistryLite2));
    }

    /* JADX INFO: renamed from: j */
    public MessageType m23928j(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        try {
            int i9 = inputStream.read();
            if (i9 == -1) {
                return null;
            }
            return (MessageType) m23929k(new AbstractMessageLite2.a.C7875a(inputStream, CodedInputStream2.m23961B(i9, inputStream)), extensionRegistryLite2);
        } catch (IOException e9) {
            throw new InvalidProtocolBufferException2(e9.getMessage());
        }
    }

    /* JADX INFO: renamed from: k */
    public MessageType m23929k(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        CodedInputStream2 codedInputStream2M23964g = CodedInputStream2.m23964g(inputStream);
        MessageType messagetypeMo20071b = mo20071b(codedInputStream2M23964g, extensionRegistryLite2);
        try {
            codedInputStream2M23964g.m23985a(0);
            return messagetypeMo20071b;
        } catch (InvalidProtocolBufferException2 e9) {
            throw e9.m24162i(messagetypeMo20071b);
        }
    }

    /* JADX INFO: renamed from: l */
    public MessageType m23930l(ByteString4 byteString4, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        CodedInputStream2 codedInputStream2Mo23948q = byteString4.mo23948q();
        MessageType messagetypeMo20071b = mo20071b(codedInputStream2Mo23948q, extensionRegistryLite2);
        try {
            codedInputStream2Mo23948q.m23985a(0);
            return messagetypeMo20071b;
        } catch (InvalidProtocolBufferException2 e9) {
            throw e9.m24162i(messagetypeMo20071b);
        }
    }
}
