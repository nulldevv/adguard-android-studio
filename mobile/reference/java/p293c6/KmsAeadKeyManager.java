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
import p432o6.KmsAeadKey;
import p432o6.KmsAeadKeyFormat;
import p454q6.Validators;

/* JADX INFO: renamed from: c6.D, reason: use source file name */
/* JADX INFO: compiled from: KmsAeadKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class KmsAeadKeyManager extends KeyTypeManager<KmsAeadKey> {

    /* JADX INFO: renamed from: c6.D$a */
    /* JADX INFO: compiled from: KmsAeadKeyManager.java */
    public class a extends PrimitiveFactory<Aead, KmsAeadKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo16220a(KmsAeadKey kmsAeadKey) {
            String strM36462X = kmsAeadKey.m36454Y().m36462X();
            return KmsClients.m15627a(strM36462X).mo15626b(strM36462X);
        }
    }

    public KmsAeadKeyManager() {
        super(KmsAeadKey.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: m */
    public static void m16211m(boolean z9) {
        Registry2.m15668l(new KmsAeadKeyManager(), z9);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<KmsAeadKeyFormat, KmsAeadKey> mo16213f() {
        return new b(KmsAeadKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.REMOTE;
    }

    /* JADX INFO: renamed from: k */
    public int m16217k() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public KmsAeadKey mo16215h(ByteString3 byteString3) {
        return KmsAeadKey.m36452b0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo16216j(KmsAeadKey kmsAeadKey) throws GeneralSecurityException {
        Validators.m37577c(kmsAeadKey.m36455Z(), m16217k());
    }

    /* JADX INFO: renamed from: c6.D$b */
    /* JADX INFO: compiled from: KmsAeadKeyManager.java */
    public class b extends KeyTypeManager.a<KmsAeadKeyFormat, KmsAeadKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public KmsAeadKey mo16222a(KmsAeadKeyFormat kmsAeadKeyFormat) {
            return KmsAeadKey.m36451a0().m36457y(kmsAeadKeyFormat).m36458z(KmsAeadKeyManager.this.m16217k()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public KmsAeadKeyFormat mo16223d(ByteString3 byteString3) {
            return KmsAeadKeyFormat.m36461Y(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(KmsAeadKeyFormat kmsAeadKeyFormat) {
        }
    }
}
