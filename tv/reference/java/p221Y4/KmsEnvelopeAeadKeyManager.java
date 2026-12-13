package p221Y4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import p212X4.Aead;
import p212X4.KmsClients;
import p212X4.Registry2;
import p305f5.KeyTypeManager;
import p305f5.PrimitiveFactory;
import p355k5.KeyData;
import p355k5.KmsEnvelopeAeadKey;
import p355k5.KmsEnvelopeAeadKeyFormat;
import p375m5.Validators;

/* JADX INFO: renamed from: Y4.F, reason: use source file name */
/* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class KmsEnvelopeAeadKeyManager extends KeyTypeManager<KmsEnvelopeAeadKey> {

    /* JADX INFO: renamed from: Y4.F$a */
    /* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
    public class a extends PrimitiveFactory<Aead, KmsEnvelopeAeadKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo8124a(KmsEnvelopeAeadKey kmsEnvelopeAeadKey) {
            String strM19444Y = kmsEnvelopeAeadKey.m19435Y().m19444Y();
            return new KmsEnvelopeAead(kmsEnvelopeAeadKey.m19435Y().m19443X(), KmsClients.m7619a(strM19444Y).mo7618b(strM19444Y));
        }
    }

    /* JADX INFO: renamed from: Y4.F$b */
    /* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
    public class b extends KeyTypeManager.a<KmsEnvelopeAeadKeyFormat, KmsEnvelopeAeadKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public KmsEnvelopeAeadKey mo8126a(KmsEnvelopeAeadKeyFormat kmsEnvelopeAeadKeyFormat) {
            return KmsEnvelopeAeadKey.m19432a0().m19438y(kmsEnvelopeAeadKeyFormat).m19439z(KmsEnvelopeAeadKeyManager.this.m8134k()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public KmsEnvelopeAeadKeyFormat mo8127d(ByteString byteString) {
            return KmsEnvelopeAeadKeyFormat.m19442a0(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(KmsEnvelopeAeadKeyFormat kmsEnvelopeAeadKeyFormat) throws GeneralSecurityException {
            if (kmsEnvelopeAeadKeyFormat.m19444Y().isEmpty() || !kmsEnvelopeAeadKeyFormat.m19445Z()) {
                throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
            }
        }
    }

    public KmsEnvelopeAeadKeyManager() {
        super(KmsEnvelopeAeadKey.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: m */
    public static void m8133m(boolean z9) {
        Registry2.m7660l(new KmsEnvelopeAeadKeyManager(), z9);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<KmsEnvelopeAeadKeyFormat, KmsEnvelopeAeadKey> mo8117f() {
        return new b(KmsEnvelopeAeadKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.REMOTE;
    }

    /* JADX INFO: renamed from: k */
    public int m8134k() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public KmsEnvelopeAeadKey mo8119h(ByteString byteString) {
        return KmsEnvelopeAeadKey.m19433b0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo8120j(KmsEnvelopeAeadKey kmsEnvelopeAeadKey) throws GeneralSecurityException {
        Validators.m21572c(kmsEnvelopeAeadKey.m19436Z(), m8134k());
    }
}
