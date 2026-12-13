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
import p355k5.KmsAeadKey;
import p355k5.KmsAeadKeyFormat;
import p375m5.Validators;

/* JADX INFO: renamed from: Y4.D, reason: use source file name */
/* JADX INFO: compiled from: KmsAeadKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class KmsAeadKeyManager extends KeyTypeManager<KmsAeadKey> {

    /* JADX INFO: renamed from: Y4.D$a */
    /* JADX INFO: compiled from: KmsAeadKeyManager.java */
    public class a extends PrimitiveFactory<Aead, KmsAeadKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo8124a(KmsAeadKey kmsAeadKey) {
            String strM19428X = kmsAeadKey.m19420Y().m19428X();
            return KmsClients.m7619a(strM19428X).mo7618b(strM19428X);
        }
    }

    public KmsAeadKeyManager() {
        super(KmsAeadKey.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: m */
    public static void m8115m(boolean z9) {
        Registry2.m7660l(new KmsAeadKeyManager(), z9);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<KmsAeadKeyFormat, KmsAeadKey> mo8117f() {
        return new b(KmsAeadKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.REMOTE;
    }

    /* JADX INFO: renamed from: k */
    public int m8121k() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public KmsAeadKey mo8119h(ByteString byteString) {
        return KmsAeadKey.m19418b0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo8120j(KmsAeadKey kmsAeadKey) throws GeneralSecurityException {
        Validators.m21572c(kmsAeadKey.m19421Z(), m8121k());
    }

    /* JADX INFO: renamed from: Y4.D$b */
    /* JADX INFO: compiled from: KmsAeadKeyManager.java */
    public class b extends KeyTypeManager.a<KmsAeadKeyFormat, KmsAeadKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public KmsAeadKey mo8126a(KmsAeadKeyFormat kmsAeadKeyFormat) {
            return KmsAeadKey.m19417a0().m19423y(kmsAeadKeyFormat).m19424z(KmsAeadKeyManager.this.m8121k()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public KmsAeadKeyFormat mo8127d(ByteString byteString) {
            return KmsAeadKeyFormat.m19427Y(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(KmsAeadKeyFormat kmsAeadKeyFormat) {
        }
    }
}
