package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMessageLite<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements MessageLite {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class a<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements MessageLite.a {
        /* JADX INFO: renamed from: m */
        public static UninitializedMessageException m25171m(MessageLite messageLite) {
            return new UninitializedMessageException(messageLite);
        }

        @Override // 
        /* JADX INFO: renamed from: i */
        public abstract BuilderType mo25172i();

        /* JADX INFO: renamed from: j */
        public abstract BuilderType mo25173j(MessageType messagetype);

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: k */
        public abstract BuilderType mo25174k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public BuilderType mo25066f0(MessageLite messageLite) {
            if (mo25068a().getClass().isInstance(messageLite)) {
                return (BuilderType) mo25173j((AbstractMessageLite) messageLite);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: g */
    public ByteString3 mo25063g() {
        try {
            ByteString3.h hVarM25301o = ByteString3.m25301o(mo25059c());
            mo25062f(hVarM25301o.m25323b());
            return hVarM25301o.m25322a();
        } catch (IOException e10) {
            throw new RuntimeException(m25168k("ByteString"), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: h */
    public byte[] mo25064h() {
        try {
            byte[] bArr = new byte[mo25059c()];
            CodedOutputStream codedOutputStreamM25485c0 = CodedOutputStream.m25485c0(bArr);
            mo25062f(codedOutputStreamM25485c0);
            codedOutputStreamM25485c0.m25528c();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(m25168k("byte array"), e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public int mo25166i() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: j */
    public int mo25167j(Schema schema) {
        int iMo25166i = mo25166i();
        if (iMo25166i != -1) {
            return iMo25166i;
        }
        int iMo25126h = schema.mo25126h(this);
        mo25170m(iMo25126h);
        return iMo25126h;
    }

    /* JADX INFO: renamed from: k */
    public final String m25168k(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* JADX INFO: renamed from: l */
    public UninitializedMessageException m25169l() {
        return new UninitializedMessageException(this);
    }

    /* JADX INFO: renamed from: m */
    public void mo25170m(int i10) {
        throw new UnsupportedOperationException();
    }
}
