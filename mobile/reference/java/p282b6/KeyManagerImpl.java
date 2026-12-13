package p282b6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import java.security.GeneralSecurityException;
import p377j6.KeyTypeManager;
import p432o6.KeyData;

/* JADX INFO: renamed from: b6.i, reason: use source file name */
/* JADX INFO: compiled from: KeyManagerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class KeyManagerImpl<PrimitiveT, KeyProtoT extends MessageLite> implements KeyManager<PrimitiveT> {

    /* JADX INFO: renamed from: a */
    public final KeyTypeManager<KeyProtoT> f14265a;

    /* JADX INFO: renamed from: b */
    public final Class<PrimitiveT> f14266b;

    /* JADX INFO: renamed from: b6.i$a */
    /* JADX INFO: compiled from: KeyManagerImpl.java */
    public static class a<KeyFormatProtoT extends MessageLite, KeyProtoT extends MessageLite> {

        /* JADX INFO: renamed from: a */
        public final KeyTypeManager.a<KeyFormatProtoT, KeyProtoT> f14267a;

        public a(KeyTypeManager.a<KeyFormatProtoT, KeyProtoT> aVar) {
            this.f14267a = aVar;
        }

        /* JADX INFO: renamed from: a */
        public KeyProtoT m15573a(ByteString3 byteString3) {
            return (KeyProtoT) m15574b(this.f14267a.mo16223d(byteString3));
        }

        /* JADX INFO: renamed from: b */
        public final KeyProtoT m15574b(KeyFormatProtoT keyformatprotot) {
            this.f14267a.mo16224e(keyformatprotot);
            return (KeyProtoT) this.f14267a.mo16222a(keyformatprotot);
        }
    }

    public KeyManagerImpl(KeyTypeManager<KeyProtoT> keyTypeManager, Class<PrimitiveT> cls) {
        if (!keyTypeManager.m33080i().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", keyTypeManager.toString(), cls.getName()));
        }
        this.f14265a = keyTypeManager;
        this.f14266b = cls;
    }

    @Override // p282b6.KeyManager
    /* JADX INFO: renamed from: a */
    public final MessageLite mo15567a(ByteString3 byteString3) throws GeneralSecurityException {
        try {
            return m15571e().m15573a(byteString3);
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f14265a.mo16213f().m33081b().getName(), e10);
        }
    }

    @Override // p282b6.KeyManager
    /* JADX INFO: renamed from: b */
    public final KeyData mo15568b(ByteString3 byteString3) throws GeneralSecurityException {
        try {
            return KeyData.m36358d0().m36367z(mo15569c()).m36365A(m15571e().m15573a(byteString3).mo25063g()).m36366y(this.f14265a.mo16214g()).build();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Unexpected proto", e10);
        }
    }

    @Override // p282b6.KeyManager
    /* JADX INFO: renamed from: c */
    public final String mo15569c() {
        return this.f14265a.mo16212d();
    }

    @Override // p282b6.KeyManager
    /* JADX INFO: renamed from: d */
    public final PrimitiveT mo15570d(ByteString3 byteString3) throws GeneralSecurityException {
        try {
            return m15572f(this.f14265a.mo16215h(byteString3));
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f14265a.m33078c().getName(), e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final a<?, KeyProtoT> m15571e() {
        return new a<>(this.f14265a.mo16213f());
    }

    /* JADX INFO: renamed from: f */
    public final PrimitiveT m15572f(KeyProtoT keyprotot) throws GeneralSecurityException {
        if (Void.class.equals(this.f14266b)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.f14265a.mo16216j(keyprotot);
        return (PrimitiveT) this.f14265a.m33079e(keyprotot, this.f14266b);
    }
}
