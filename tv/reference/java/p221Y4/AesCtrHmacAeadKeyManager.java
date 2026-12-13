package p221Y4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p212X4.Aead;
import p212X4.KeyTemplate;
import p212X4.Mac;
import p212X4.Registry2;
import p264c5.TinkFipsUtil;
import p305f5.KeyTypeManager;
import p305f5.PrimitiveFactory;
import p315g5.HmacKeyManager;
import p355k5.AesCtrHmacAeadKey;
import p355k5.AesCtrHmacAeadKeyFormat;
import p355k5.AesCtrKey;
import p355k5.AesCtrKeyFormat;
import p355k5.AesCtrParams;
import p355k5.HashType;
import p355k5.HmacKey2;
import p355k5.HmacKeyFormat;
import p355k5.HmacParams;
import p355k5.KeyData;
import p375m5.EncryptThenAuthenticate;
import p375m5.IndCpaCipher;
import p375m5.Validators;

/* JADX INFO: renamed from: Y4.e, reason: use source file name */
/* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesCtrHmacAeadKeyManager extends KeyTypeManager<AesCtrHmacAeadKey> {

    /* JADX INFO: renamed from: Y4.e$a */
    /* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
    public class a extends PrimitiveFactory<Aead, AesCtrHmacAeadKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo8124a(AesCtrHmacAeadKey aesCtrHmacAeadKey) {
            return new EncryptThenAuthenticate((IndCpaCipher) new AesCtrKeyManager().m14849e(aesCtrHmacAeadKey.m19503Z(), IndCpaCipher.class), (Mac) new HmacKeyManager().m14849e(aesCtrHmacAeadKey.m19504a0(), Mac.class), aesCtrHmacAeadKey.m19504a0().m19290b0().m19315a0());
        }
    }

    /* JADX INFO: renamed from: Y4.e$b */
    /* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
    public class b extends KeyTypeManager.a<AesCtrHmacAeadKeyFormat, AesCtrHmacAeadKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<AesCtrHmacAeadKeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES128_CTR_HMAC_SHA256", AesCtrHmacAeadKeyManager.m8165l(16, 16, 32, 16, hashType, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("AES128_CTR_HMAC_SHA256_RAW", AesCtrHmacAeadKeyManager.m8165l(16, 16, 32, 16, hashType, bVar2));
            map.put("AES256_CTR_HMAC_SHA256", AesCtrHmacAeadKeyManager.m8165l(32, 16, 32, 32, hashType, bVar));
            map.put("AES256_CTR_HMAC_SHA256_RAW", AesCtrHmacAeadKeyManager.m8165l(32, 16, 32, 32, hashType, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesCtrHmacAeadKey mo8126a(AesCtrHmacAeadKeyFormat aesCtrHmacAeadKeyFormat) {
            AesCtrKey aesCtrKey = (AesCtrKey) new AesCtrKeyManager().mo8117f().mo8126a(aesCtrHmacAeadKeyFormat.m19516Y());
            return AesCtrHmacAeadKey.m19500c0().m19509y(aesCtrKey).m19510z((HmacKey2) new HmacKeyManager().mo8117f().mo8126a(aesCtrHmacAeadKeyFormat.m19517Z())).m19508A(AesCtrHmacAeadKeyManager.this.m8169n()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesCtrHmacAeadKeyFormat mo8127d(ByteString byteString) {
            return AesCtrHmacAeadKeyFormat.m19515b0(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(AesCtrHmacAeadKeyFormat aesCtrHmacAeadKeyFormat) throws InvalidAlgorithmParameterException {
            new AesCtrKeyManager().mo8117f().mo8128e(aesCtrHmacAeadKeyFormat.m19516Y());
            new HmacKeyManager().mo8117f().mo8128e(aesCtrHmacAeadKeyFormat.m19517Z());
            Validators.m21570a(aesCtrHmacAeadKeyFormat.m19516Y().m19591Z());
        }
    }

    public AesCtrHmacAeadKeyManager() {
        super(AesCtrHmacAeadKey.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: l */
    public static KeyTypeManager.a.C7799a<AesCtrHmacAeadKeyFormat> m8165l(int i9, int i10, int i11, int i12, HashType hashType, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C7799a<>(m8166m(i9, i10, i11, i12, hashType), bVar);
    }

    /* JADX INFO: renamed from: m */
    public static AesCtrHmacAeadKeyFormat m8166m(int i9, int i10, int i11, int i12, HashType hashType) {
        AesCtrKeyFormat aesCtrKeyFormatBuild = AesCtrKeyFormat.m19587b0().m19594z(AesCtrParams.m19598Z().m19601y(i10).build()).m19593y(i9).build();
        return AesCtrHmacAeadKeyFormat.m19514a0().m19520y(aesCtrKeyFormatBuild).m19521z(HmacKeyFormat.m19300b0().m19307z(HmacParams.m19312b0().m19317y(hashType).m19318z(i12).build()).m19306y(i11).build()).build();
    }

    /* JADX INFO: renamed from: p */
    public static void m8167p(boolean z9) {
        Registry2.m7660l(new AesCtrHmacAeadKeyManager(), z9);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: a */
    public TinkFipsUtil.b mo8168a() {
        return TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesCtrHmacAeadKeyFormat, AesCtrHmacAeadKey> mo8117f() {
        return new b(AesCtrHmacAeadKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m8169n() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AesCtrHmacAeadKey mo8119h(ByteString byteString) {
        return AesCtrHmacAeadKey.m19501d0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo8120j(AesCtrHmacAeadKey aesCtrHmacAeadKey) throws GeneralSecurityException {
        Validators.m21572c(aesCtrHmacAeadKey.m19505b0(), m8169n());
        new AesCtrKeyManager().mo8120j(aesCtrHmacAeadKey.m19503Z());
        new HmacKeyManager().mo8120j(aesCtrHmacAeadKey.m19504a0());
    }
}
