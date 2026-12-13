package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractMessageLite<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements MessageLite {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class a<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements MessageLite.a {
        /* JADX INFO: renamed from: m */
        public static UninitializedMessageException m13192m(MessageLite messageLite) {
            return new UninitializedMessageException(messageLite);
        }

        @Override // 
        /* JADX INFO: renamed from: i */
        public abstract BuilderType mo13193i();

        /* JADX INFO: renamed from: j */
        public abstract BuilderType mo13194j(MessageType messagetype);

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: k */
        public abstract BuilderType mo13195k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public BuilderType mo13087g0(MessageLite messageLite) {
            if (mo13089a().getClass().isInstance(messageLite)) {
                return (BuilderType) mo13194j((AbstractMessageLite) messageLite);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: g */
    public ByteString mo13084g() {
        try {
            ByteString.h hVarM13322q = ByteString.m13322q(mo13080c());
            mo13083f(hVarM13322q.m13344b());
            return hVarM13322q.m13343a();
        } catch (IOException e9) {
            throw new RuntimeException(m13189k("ByteString"), e9);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: h */
    public byte[] mo13085h() {
        try {
            byte[] bArr = new byte[mo13080c()];
            CodedOutputStream codedOutputStreamM13506c0 = CodedOutputStream.m13506c0(bArr);
            mo13083f(codedOutputStreamM13506c0);
            codedOutputStreamM13506c0.m13549c();
            return bArr;
        } catch (IOException e9) {
            throw new RuntimeException(m13189k("byte array"), e9);
        }
    }

    /* JADX INFO: renamed from: i */
    public int mo13187i() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: j */
    public int mo13188j(Schema schema) {
        int iMo13187i = mo13187i();
        if (iMo13187i != -1) {
            return iMo13187i;
        }
        int iMo13147h = schema.mo13147h(this);
        mo13191m(iMo13147h);
        return iMo13147h;
    }

    /* JADX INFO: renamed from: k */
    public final String m13189k(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* JADX INFO: renamed from: l */
    public UninitializedMessageException m13190l() {
        return new UninitializedMessageException(this);
    }

    /* JADX INFO: renamed from: m */
    public void mo13191m(int i9) {
        throw new UnsupportedOperationException();
    }
}
