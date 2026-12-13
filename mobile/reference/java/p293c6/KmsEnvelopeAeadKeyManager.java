package p293c6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import p282b6.Aead;
import p282b6.KmsClients;
import p282b6.Registry2;
import p377j6.KeyTypeManager;
import p377j6.PrimitiveFactory;
import p432o6.KeyData;
import p432o6.KmsEnvelopeAeadKey;
import p432o6.KmsEnvelopeAeadKeyFormat;
import p454q6.Validators;

/* JADX INFO: renamed from: c6.F, reason: use source file name */
/* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class KmsEnvelopeAeadKeyManager extends KeyTypeManager<KmsEnvelopeAeadKey> {

    /* JADX INFO: renamed from: c6.F$a */
    /* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
    public class a extends PrimitiveFactory<Aead, KmsEnvelopeAeadKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo16220a(KmsEnvelopeAeadKey kmsEnvelopeAeadKey) {
            String strM36478Y = kmsEnvelopeAeadKey.m36469Y().m36478Y();
            return new KmsEnvelopeAead(kmsEnvelopeAeadKey.m36469Y().m36477X(), KmsClients.m15627a(strM36478Y).mo15626b(strM36478Y));
        }
    }

    /* JADX INFO: renamed from: c6.F$b */
    /* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
    public class b extends KeyTypeManager.a<KmsEnvelopeAeadKeyFormat, KmsEnvelopeAeadKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public KmsEnvelopeAeadKey mo16222a(KmsEnvelopeAeadKeyFormat kmsEnvelopeAeadKeyFormat) {
            return KmsEnvelopeAeadKey.m36466a0().m36472y(kmsEnvelopeAeadKeyFormat).m36473z(KmsEnvelopeAeadKeyManager.this.m16230k()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public KmsEnvelopeAeadKeyFormat mo16223d(ByteString3 byteString3) {
            return KmsEnvelopeAeadKeyFormat.m36476a0(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(KmsEnvelopeAeadKeyFormat kmsEnvelopeAeadKeyFormat) throws GeneralSecurityException {
            if (kmsEnvelopeAeadKeyFormat.m36478Y().isEmpty() || !kmsEnvelopeAeadKeyFormat.m36479Z()) {
                throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
            }
        }
    }

    public KmsEnvelopeAeadKeyManager() {
        super(KmsEnvelopeAeadKey.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: m */
    public static void m16229m(boolean z9) {
        Registry2.m15668l(new KmsEnvelopeAeadKeyManager(), z9);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<KmsEnvelopeAeadKeyFormat, KmsEnvelopeAeadKey> mo16213f() {
        return new b(KmsEnvelopeAeadKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.REMOTE;
    }

    /* JADX INFO: renamed from: k */
    public int m16230k() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public KmsEnvelopeAeadKey mo16215h(ByteString3 byteString3) {
        return KmsEnvelopeAeadKey.m36467b0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo16216j(KmsEnvelopeAeadKey kmsEnvelopeAeadKey) throws GeneralSecurityException {
        Validators.m37577c(kmsEnvelopeAeadKey.m36470Z(), m16230k());
    }
}
