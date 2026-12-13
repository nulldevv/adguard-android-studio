package p293c6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import p377j6.KeyTypeManager;
import p377j6.PrimitiveFactory;
import p432o6.AesCtrKey;
import p432o6.AesCtrKeyFormat;
import p432o6.AesCtrParams;
import p432o6.KeyData;
import p454q6.AesCtrJceCipher;
import p454q6.IndCpaCipher;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: c6.f, reason: use source file name */
/* JADX INFO: compiled from: AesCtrKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class AesCtrKeyManager extends KeyTypeManager<AesCtrKey> {

    /* JADX INFO: renamed from: c6.f$a */
    /* JADX INFO: compiled from: AesCtrKeyManager.java */
    public class a extends PrimitiveFactory<IndCpaCipher, AesCtrKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public IndCpaCipher mo16220a(AesCtrKey aesCtrKey) {
            return new AesCtrJceCipher(aesCtrKey.m36610a0().m25315w(), aesCtrKey.m36611b0().m36633Y());
        }
    }

    /* JADX INFO: renamed from: c6.f$b */
    /* JADX INFO: compiled from: AesCtrKeyManager.java */
    public class b extends KeyTypeManager.a<AesCtrKeyFormat, AesCtrKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesCtrKey mo16222a(AesCtrKeyFormat aesCtrKeyFormat) {
            return AesCtrKey.m36606d0().m36616z(aesCtrKeyFormat.m36626a0()).m36615y(ByteString3.m25298e(Random2.m37567c(aesCtrKeyFormat.m36625Z()))).m36614A(AesCtrKeyManager.this.m16273l()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesCtrKeyFormat mo16223d(ByteString3 byteString3) {
            return AesCtrKeyFormat.m36622c0(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(AesCtrKeyFormat aesCtrKeyFormat) throws GeneralSecurityException {
            Validators.m37575a(aesCtrKeyFormat.m36625Z());
            AesCtrKeyManager.this.m16276o(aesCtrKeyFormat.m36626a0());
        }
    }

    public AesCtrKeyManager() {
        super(AesCtrKey.class, new a(IndCpaCipher.class));
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesCtrKeyFormat, AesCtrKey> mo16213f() {
        return new b(AesCtrKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: l */
    public int m16273l() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AesCtrKey mo16215h(ByteString3 byteString3) {
        return AesCtrKey.m36607e0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo16216j(AesCtrKey aesCtrKey) {
        Validators.m37577c(aesCtrKey.m36612c0(), m16273l());
        Validators.m37575a(aesCtrKey.m36610a0().size());
        m16276o(aesCtrKey.m36611b0());
    }

    /* JADX INFO: renamed from: o */
    public final void m16276o(AesCtrParams aesCtrParams) throws GeneralSecurityException {
        if (aesCtrParams.m36633Y() < 12 || aesCtrParams.m36633Y() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }
}
