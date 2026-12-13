package p212X4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import java.security.GeneralSecurityException;
import p305f5.KeyTypeManager;
import p355k5.KeyData;

/* JADX INFO: renamed from: X4.i, reason: use source file name */
/* JADX INFO: compiled from: KeyManagerImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class KeyManagerImpl<PrimitiveT, KeyProtoT extends MessageLite> implements KeyManager<PrimitiveT> {

    /* JADX INFO: renamed from: a */
    public final KeyTypeManager<KeyProtoT> f6292a;

    /* JADX INFO: renamed from: b */
    public final Class<PrimitiveT> f6293b;

    /* JADX INFO: renamed from: X4.i$a */
    /* JADX INFO: compiled from: KeyManagerImpl.java */
    public static class a<KeyFormatProtoT extends MessageLite, KeyProtoT extends MessageLite> {

        /* JADX INFO: renamed from: a */
        public final KeyTypeManager.a<KeyFormatProtoT, KeyProtoT> f6294a;

        public a(KeyTypeManager.a<KeyFormatProtoT, KeyProtoT> aVar) {
            this.f6294a = aVar;
        }

        /* JADX INFO: renamed from: a */
        public KeyProtoT m7565a(ByteString byteString) {
            return (KeyProtoT) m7566b(this.f6294a.mo8127d(byteString));
        }

        /* JADX INFO: renamed from: b */
        public final KeyProtoT m7566b(KeyFormatProtoT keyformatprotot) {
            this.f6294a.mo8128e(keyformatprotot);
            return (KeyProtoT) this.f6294a.mo8126a(keyformatprotot);
        }
    }

    public KeyManagerImpl(KeyTypeManager<KeyProtoT> keyTypeManager, Class<PrimitiveT> cls) {
        if (!keyTypeManager.m14850i().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", keyTypeManager.toString(), cls.getName()));
        }
        this.f6292a = keyTypeManager;
        this.f6293b = cls;
    }

    @Override // p212X4.KeyManager
    /* JADX INFO: renamed from: a */
    public final MessageLite mo7559a(ByteString byteString) throws GeneralSecurityException {
        try {
            return m7563e().m7565a(byteString);
        } catch (InvalidProtocolBufferException e9) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f6292a.mo8117f().m14851b().getName(), e9);
        }
    }

    @Override // p212X4.KeyManager
    /* JADX INFO: renamed from: b */
    public final KeyData mo7560b(ByteString byteString) throws GeneralSecurityException {
        try {
            return KeyData.m19324d0().m19333z(mo7561c()).m19331A(m7563e().m7565a(byteString).mo13084g()).m19332y(this.f6292a.mo8118g()).build();
        } catch (InvalidProtocolBufferException e9) {
            throw new GeneralSecurityException("Unexpected proto", e9);
        }
    }

    @Override // p212X4.KeyManager
    /* JADX INFO: renamed from: c */
    public final String mo7561c() {
        return this.f6292a.mo8116d();
    }

    @Override // p212X4.KeyManager
    /* JADX INFO: renamed from: d */
    public final PrimitiveT mo7562d(ByteString byteString) throws GeneralSecurityException {
        try {
            return m7564f(this.f6292a.mo8119h(byteString));
        } catch (InvalidProtocolBufferException e9) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f6292a.m14848c().getName(), e9);
        }
    }

    /* JADX INFO: renamed from: e */
    public final a<?, KeyProtoT> m7563e() {
        return new a<>(this.f6292a.mo8117f());
    }

    /* JADX INFO: renamed from: f */
    public final PrimitiveT m7564f(KeyProtoT keyprotot) throws GeneralSecurityException {
        if (Void.class.equals(this.f6293b)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.f6292a.mo8120j(keyprotot);
        return (PrimitiveT) this.f6292a.m14849e(keyprotot, this.f6293b);
    }
}
