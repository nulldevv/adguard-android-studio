package p443p6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p282b6.KeyTemplate;
import p282b6.Registry2;
import p282b6.StreamingAead;
import p377j6.KeyTypeManager;
import p377j6.PrimitiveFactory;
import p432o6.AesGcmHkdfStreamingKey;
import p432o6.AesGcmHkdfStreamingKeyFormat;
import p432o6.AesGcmHkdfStreamingParams;
import p432o6.HashType;
import p432o6.KeyData;
import p454q6.AesGcmHkdfStreaming;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: p6.b, reason: use source file name */
/* JADX INFO: compiled from: AesGcmHkdfStreamingKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmHkdfStreamingKeyManager extends KeyTypeManager<AesGcmHkdfStreamingKey> {

    /* JADX INFO: renamed from: p6.b$a */
    /* JADX INFO: compiled from: AesGcmHkdfStreamingKeyManager.java */
    public class a extends PrimitiveFactory<StreamingAead, AesGcmHkdfStreamingKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public StreamingAead mo16220a(AesGcmHkdfStreamingKey aesGcmHkdfStreamingKey) {
            return new AesGcmHkdfStreaming(aesGcmHkdfStreamingKey.m36677Z().m25315w(), StreamingAeadUtil.m37292a(aesGcmHkdfStreamingKey.m36678a0().m36706c0()), aesGcmHkdfStreamingKey.m36678a0().m36705b0(), aesGcmHkdfStreamingKey.m36678a0().m36704Z(), 0);
        }
    }

    /* JADX INFO: renamed from: p6.b$b */
    /* JADX INFO: compiled from: AesGcmHkdfStreamingKeyManager.java */
    public class b extends KeyTypeManager.a<AesGcmHkdfStreamingKeyFormat, AesGcmHkdfStreamingKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<AesGcmHkdfStreamingKeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            AesGcmHkdfStreamingKeyFormat aesGcmHkdfStreamingKeyFormatM37278m = AesGcmHkdfStreamingKeyManager.m37278m(16, hashType, 16, 4096);
            KeyTemplate.b bVar = KeyTemplate.b.RAW;
            map.put("AES128_GCM_HKDF_4KB", new KeyTypeManager.a.C11596a(aesGcmHkdfStreamingKeyFormatM37278m, bVar));
            map.put("AES128_GCM_HKDF_1MB", new KeyTypeManager.a.C11596a(AesGcmHkdfStreamingKeyManager.m37278m(16, hashType, 16, 1048576), bVar));
            map.put("AES256_GCM_HKDF_4KB", new KeyTypeManager.a.C11596a(AesGcmHkdfStreamingKeyManager.m37278m(32, hashType, 32, 4096), bVar));
            map.put("AES256_GCM_HKDF_1MB", new KeyTypeManager.a.C11596a(AesGcmHkdfStreamingKeyManager.m37278m(32, hashType, 32, 1048576), bVar));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesGcmHkdfStreamingKey mo16222a(AesGcmHkdfStreamingKeyFormat aesGcmHkdfStreamingKeyFormat) {
            return AesGcmHkdfStreamingKey.m36673c0().m36682y(ByteString3.m25298e(Random2.m37567c(aesGcmHkdfStreamingKeyFormat.m36691Y()))).m36683z(aesGcmHkdfStreamingKeyFormat.m36692Z()).m36681A(AesGcmHkdfStreamingKeyManager.this.m37281n()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesGcmHkdfStreamingKeyFormat mo16223d(ByteString3 byteString3) {
            return AesGcmHkdfStreamingKeyFormat.m36688b0(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(AesGcmHkdfStreamingKeyFormat aesGcmHkdfStreamingKeyFormat) throws GeneralSecurityException {
            if (aesGcmHkdfStreamingKeyFormat.m36691Y() < 16) {
                throw new GeneralSecurityException("key_size must be at least 16 bytes");
            }
            AesGcmHkdfStreamingKeyManager.m37280r(aesGcmHkdfStreamingKeyFormat.m36692Z());
        }
    }

    public AesGcmHkdfStreamingKeyManager() {
        super(AesGcmHkdfStreamingKey.class, new a(StreamingAead.class));
    }

    /* JADX INFO: renamed from: m */
    public static AesGcmHkdfStreamingKeyFormat m37278m(int i10, HashType hashType, int i11, int i12) {
        return AesGcmHkdfStreamingKeyFormat.m36687a0().m36693y(i10).m36694z(AesGcmHkdfStreamingParams.m36700d0().m36708y(i12).m36709z(i11).m36707A(hashType).build()).build();
    }

    /* JADX INFO: renamed from: p */
    public static void m37279p(boolean z9) {
        Registry2.m15668l(new AesGcmHkdfStreamingKeyManager(), z9);
    }

    /* JADX INFO: renamed from: r */
    public static void m37280r(AesGcmHkdfStreamingParams aesGcmHkdfStreamingParams) throws GeneralSecurityException {
        Validators.m37575a(aesGcmHkdfStreamingParams.m36705b0());
        if (aesGcmHkdfStreamingParams.m36706c0() == HashType.UNKNOWN_HASH) {
            throw new GeneralSecurityException("unknown HKDF hash type");
        }
        if (aesGcmHkdfStreamingParams.m36704Z() < aesGcmHkdfStreamingParams.m36705b0() + 25) {
            throw new GeneralSecurityException("ciphertext_segment_size must be at least (derived_key_size + NONCE_PREFIX_IN_BYTES + TAG_SIZE_IN_BYTES + 2)");
        }
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesGcmHkdfStreamingKeyFormat, AesGcmHkdfStreamingKey> mo16213f() {
        return new b(AesGcmHkdfStreamingKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m37281n() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AesGcmHkdfStreamingKey mo16215h(ByteString3 byteString3) {
        return AesGcmHkdfStreamingKey.m36674d0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo16216j(AesGcmHkdfStreamingKey aesGcmHkdfStreamingKey) throws GeneralSecurityException {
        Validators.m37577c(aesGcmHkdfStreamingKey.m36679b0(), m37281n());
        m37280r(aesGcmHkdfStreamingKey.m36678a0());
    }
}
