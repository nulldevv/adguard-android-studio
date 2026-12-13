package p293c6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p282b6.Aead;
import p282b6.KeyTemplate;
import p282b6.Mac;
import p282b6.Registry2;
import p344g6.TinkFipsUtil;
import p377j6.KeyTypeManager;
import p377j6.PrimitiveFactory;
import p388k6.HmacKeyManager;
import p432o6.AesCtrHmacAeadKey;
import p432o6.AesCtrHmacAeadKeyFormat;
import p432o6.AesCtrKey;
import p432o6.AesCtrKeyFormat;
import p432o6.AesCtrParams;
import p432o6.HashType;
import p432o6.HmacKey2;
import p432o6.HmacKeyFormat;
import p432o6.HmacParams;
import p432o6.KeyData;
import p454q6.EncryptThenAuthenticate;
import p454q6.IndCpaCipher;
import p454q6.Validators;

/* JADX INFO: renamed from: c6.e, reason: use source file name */
/* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesCtrHmacAeadKeyManager extends KeyTypeManager<AesCtrHmacAeadKey> {

    /* JADX INFO: renamed from: c6.e$a */
    /* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
    public class a extends PrimitiveFactory<Aead, AesCtrHmacAeadKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo16220a(AesCtrHmacAeadKey aesCtrHmacAeadKey) {
            return new EncryptThenAuthenticate((IndCpaCipher) new AesCtrKeyManager().m33079e(aesCtrHmacAeadKey.m36537Z(), IndCpaCipher.class), (Mac) new HmacKeyManager().m33079e(aesCtrHmacAeadKey.m36538a0(), Mac.class), aesCtrHmacAeadKey.m36538a0().m36324b0().m36349a0());
        }
    }

    /* JADX INFO: renamed from: c6.e$b */
    /* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
    public class b extends KeyTypeManager.a<AesCtrHmacAeadKeyFormat, AesCtrHmacAeadKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<AesCtrHmacAeadKeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES128_CTR_HMAC_SHA256", AesCtrHmacAeadKeyManager.m16261l(16, 16, 32, 16, hashType, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("AES128_CTR_HMAC_SHA256_RAW", AesCtrHmacAeadKeyManager.m16261l(16, 16, 32, 16, hashType, bVar2));
            map.put("AES256_CTR_HMAC_SHA256", AesCtrHmacAeadKeyManager.m16261l(32, 16, 32, 32, hashType, bVar));
            map.put("AES256_CTR_HMAC_SHA256_RAW", AesCtrHmacAeadKeyManager.m16261l(32, 16, 32, 32, hashType, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesCtrHmacAeadKey mo16222a(AesCtrHmacAeadKeyFormat aesCtrHmacAeadKeyFormat) {
            AesCtrKey aesCtrKey = (AesCtrKey) new AesCtrKeyManager().mo16213f().mo16222a(aesCtrHmacAeadKeyFormat.m36550Y());
            return AesCtrHmacAeadKey.m36534c0().m36543y(aesCtrKey).m36544z((HmacKey2) new HmacKeyManager().mo16213f().mo16222a(aesCtrHmacAeadKeyFormat.m36551Z())).m36542A(AesCtrHmacAeadKeyManager.this.m16265n()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesCtrHmacAeadKeyFormat mo16223d(ByteString3 byteString3) {
            return AesCtrHmacAeadKeyFormat.m36549b0(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(AesCtrHmacAeadKeyFormat aesCtrHmacAeadKeyFormat) throws InvalidAlgorithmParameterException {
            new AesCtrKeyManager().mo16213f().mo16224e(aesCtrHmacAeadKeyFormat.m36550Y());
            new HmacKeyManager().mo16213f().mo16224e(aesCtrHmacAeadKeyFormat.m36551Z());
            Validators.m37575a(aesCtrHmacAeadKeyFormat.m36550Y().m36625Z());
        }
    }

    public AesCtrHmacAeadKeyManager() {
        super(AesCtrHmacAeadKey.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: l */
    public static KeyTypeManager.a.C11596a<AesCtrHmacAeadKeyFormat> m16261l(int i10, int i11, int i12, int i13, HashType hashType, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C11596a<>(m16262m(i10, i11, i12, i13, hashType), bVar);
    }

    /* JADX INFO: renamed from: m */
    public static AesCtrHmacAeadKeyFormat m16262m(int i10, int i11, int i12, int i13, HashType hashType) {
        AesCtrKeyFormat aesCtrKeyFormatBuild = AesCtrKeyFormat.m36621b0().m36628z(AesCtrParams.m36632Z().m36635y(i11).build()).m36627y(i10).build();
        return AesCtrHmacAeadKeyFormat.m36548a0().m36554y(aesCtrKeyFormatBuild).m36555z(HmacKeyFormat.m36334b0().m36341z(HmacParams.m36346b0().m36351y(hashType).m36352z(i13).build()).m36340y(i12).build()).build();
    }

    /* JADX INFO: renamed from: p */
    public static void m16263p(boolean z9) {
        Registry2.m15668l(new AesCtrHmacAeadKeyManager(), z9);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: a */
    public TinkFipsUtil.b mo16264a() {
        return TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesCtrHmacAeadKeyFormat, AesCtrHmacAeadKey> mo16213f() {
        return new b(AesCtrHmacAeadKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m16265n() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AesCtrHmacAeadKey mo16215h(ByteString3 byteString3) {
        return AesCtrHmacAeadKey.m36535d0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo16216j(AesCtrHmacAeadKey aesCtrHmacAeadKey) throws GeneralSecurityException {
        Validators.m37577c(aesCtrHmacAeadKey.m36539b0(), m16265n());
        new AesCtrKeyManager().mo16216j(aesCtrHmacAeadKey.m36537Z());
        new HmacKeyManager().mo16216j(aesCtrHmacAeadKey.m36538a0());
    }
}
