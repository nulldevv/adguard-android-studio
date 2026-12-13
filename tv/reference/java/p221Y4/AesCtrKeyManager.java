package p221Y4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import p305f5.KeyTypeManager;
import p305f5.PrimitiveFactory;
import p355k5.AesCtrKey;
import p355k5.AesCtrKeyFormat;
import p355k5.AesCtrParams;
import p355k5.KeyData;
import p375m5.AesCtrJceCipher;
import p375m5.IndCpaCipher;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: Y4.f, reason: use source file name */
/* JADX INFO: compiled from: AesCtrKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class AesCtrKeyManager extends KeyTypeManager<AesCtrKey> {

    /* JADX INFO: renamed from: Y4.f$a */
    /* JADX INFO: compiled from: AesCtrKeyManager.java */
    public class a extends PrimitiveFactory<IndCpaCipher, AesCtrKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public IndCpaCipher mo8124a(AesCtrKey aesCtrKey) {
            return new AesCtrJceCipher(aesCtrKey.m19576a0().m13336w(), aesCtrKey.m19577b0().m19599Y());
        }
    }

    /* JADX INFO: renamed from: Y4.f$b */
    /* JADX INFO: compiled from: AesCtrKeyManager.java */
    public class b extends KeyTypeManager.a<AesCtrKeyFormat, AesCtrKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesCtrKey mo8126a(AesCtrKeyFormat aesCtrKeyFormat) {
            return AesCtrKey.m19572d0().m19582z(aesCtrKeyFormat.m19592a0()).m19581y(ByteString.m13319e(Random4.m21562c(aesCtrKeyFormat.m19591Z()))).m19580A(AesCtrKeyManager.this.m8177l()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesCtrKeyFormat mo8127d(ByteString byteString) {
            return AesCtrKeyFormat.m19588c0(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(AesCtrKeyFormat aesCtrKeyFormat) throws GeneralSecurityException {
            Validators.m21570a(aesCtrKeyFormat.m19591Z());
            AesCtrKeyManager.this.m8180o(aesCtrKeyFormat.m19592a0());
        }
    }

    public AesCtrKeyManager() {
        super(AesCtrKey.class, new a(IndCpaCipher.class));
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesCtrKeyFormat, AesCtrKey> mo8117f() {
        return new b(AesCtrKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: l */
    public int m8177l() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AesCtrKey mo8119h(ByteString byteString) {
        return AesCtrKey.m19573e0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo8120j(AesCtrKey aesCtrKey) {
        Validators.m21572c(aesCtrKey.m19578c0(), m8177l());
        Validators.m21570a(aesCtrKey.m19576a0().size());
        m8180o(aesCtrKey.m19577b0());
    }

    /* JADX INFO: renamed from: o */
    public final void m8180o(AesCtrParams aesCtrParams) throws GeneralSecurityException {
        if (aesCtrParams.m19599Y() < 12 || aesCtrParams.m19599Y() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }
}
