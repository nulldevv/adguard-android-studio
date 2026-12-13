package p365l5;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p212X4.KeyTemplate;
import p212X4.Registry2;
import p212X4.StreamingAead;
import p305f5.KeyTypeManager;
import p305f5.PrimitiveFactory;
import p355k5.AesCtrHmacStreamingKey;
import p355k5.AesCtrHmacStreamingKeyFormat;
import p355k5.AesCtrHmacStreamingParams;
import p355k5.HashType;
import p355k5.HmacParams;
import p355k5.KeyData;
import p375m5.AesCtrHmacStreaming;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: l5.a, reason: use source file name */
/* JADX INFO: compiled from: AesCtrHmacStreamingKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesCtrHmacStreamingKeyManager extends KeyTypeManager<AesCtrHmacStreamingKey> {

    /* JADX INFO: renamed from: l5.a$a */
    /* JADX INFO: compiled from: AesCtrHmacStreamingKeyManager.java */
    public class a extends PrimitiveFactory<StreamingAead, AesCtrHmacStreamingKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public StreamingAead mo8124a(AesCtrHmacStreamingKey aesCtrHmacStreamingKey) {
            return new AesCtrHmacStreaming(aesCtrHmacStreamingKey.m19530Z().m13336w(), StreamingAeadUtil.m20030a(aesCtrHmacStreamingKey.m19531a0().m19557d0()), aesCtrHmacStreamingKey.m19531a0().m19556c0(), StreamingAeadUtil.m20030a(aesCtrHmacStreamingKey.m19531a0().m19558e0().m19314Z()), aesCtrHmacStreamingKey.m19531a0().m19558e0().m19315a0(), aesCtrHmacStreamingKey.m19531a0().m19555a0(), 0);
        }
    }

    /* JADX INFO: renamed from: l5.a$b */
    /* JADX INFO: compiled from: AesCtrHmacStreamingKeyManager.java */
    public class b extends KeyTypeManager.a<AesCtrHmacStreamingKeyFormat, AesCtrHmacStreamingKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<AesCtrHmacStreamingKeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            AesCtrHmacStreamingKeyFormat aesCtrHmacStreamingKeyFormatM20003m = AesCtrHmacStreamingKeyManager.m20003m(16, hashType, 16, hashType, 32, 4096);
            KeyTemplate.b bVar = KeyTemplate.b.RAW;
            map.put("AES128_CTR_HMAC_SHA256_4KB", new KeyTypeManager.a.C7799a(aesCtrHmacStreamingKeyFormatM20003m, bVar));
            map.put("AES128_CTR_HMAC_SHA256_1MB", new KeyTypeManager.a.C7799a(AesCtrHmacStreamingKeyManager.m20003m(16, hashType, 16, hashType, 32, 1048576), bVar));
            map.put("AES256_CTR_HMAC_SHA256_4KB", new KeyTypeManager.a.C7799a(AesCtrHmacStreamingKeyManager.m20003m(32, hashType, 32, hashType, 32, 4096), bVar));
            map.put("AES256_CTR_HMAC_SHA256_1MB", new KeyTypeManager.a.C7799a(AesCtrHmacStreamingKeyManager.m20003m(32, hashType, 32, hashType, 32, 1048576), bVar));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesCtrHmacStreamingKey mo8126a(AesCtrHmacStreamingKeyFormat aesCtrHmacStreamingKeyFormat) {
            return AesCtrHmacStreamingKey.m19526c0().m19535y(ByteString.m13319e(Random4.m21562c(aesCtrHmacStreamingKeyFormat.m19544Y()))).m19536z(aesCtrHmacStreamingKeyFormat.m19545Z()).m19534A(AesCtrHmacStreamingKeyManager.this.m20007n()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesCtrHmacStreamingKeyFormat mo8127d(ByteString byteString) {
            return AesCtrHmacStreamingKeyFormat.m19541b0(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(AesCtrHmacStreamingKeyFormat aesCtrHmacStreamingKeyFormat) throws GeneralSecurityException {
            if (aesCtrHmacStreamingKeyFormat.m19544Y() < 16) {
                throw new GeneralSecurityException("key_size must be at least 16 bytes");
            }
            AesCtrHmacStreamingKeyManager.m20006s(aesCtrHmacStreamingKeyFormat.m19545Z());
        }
    }

    /* JADX INFO: renamed from: l5.a$c */
    /* JADX INFO: compiled from: AesCtrHmacStreamingKeyManager.java */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17542a;

        static {
            int[] iArr = new int[HashType.values().length];
            f17542a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17542a[HashType.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17542a[HashType.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AesCtrHmacStreamingKeyManager() {
        super(AesCtrHmacStreamingKey.class, new a(StreamingAead.class));
    }

    /* JADX INFO: renamed from: m */
    public static AesCtrHmacStreamingKeyFormat m20003m(int i9, HashType hashType, int i10, HashType hashType2, int i11, int i12) {
        return AesCtrHmacStreamingKeyFormat.m19540a0().m19547z(AesCtrHmacStreamingParams.m19554f0().m19565y(i12).m19566z(i10).m19563A(hashType).m19564B(HmacParams.m19312b0().m19317y(hashType2).m19318z(i11).build()).build()).m19546y(i9).build();
    }

    /* JADX INFO: renamed from: p */
    public static void m20004p(boolean z9) {
        Registry2.m7660l(new AesCtrHmacStreamingKeyManager(), z9);
    }

    /* JADX INFO: renamed from: q */
    public static void m20005q(HmacParams hmacParams) throws GeneralSecurityException {
        if (hmacParams.m19315a0() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i9 = c.f17542a[hmacParams.m19314Z().ordinal()];
        if (i9 == 1) {
            if (hmacParams.m19315a0() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i9 == 2) {
            if (hmacParams.m19315a0() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i9 != 3) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (hmacParams.m19315a0() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m20006s(AesCtrHmacStreamingParams aesCtrHmacStreamingParams) throws GeneralSecurityException {
        Validators.m21570a(aesCtrHmacStreamingParams.m19556c0());
        if (aesCtrHmacStreamingParams.m19557d0() != HashType.SHA1 && aesCtrHmacStreamingParams.m19557d0() != HashType.SHA256 && aesCtrHmacStreamingParams.m19557d0() != HashType.SHA512) {
            throw new GeneralSecurityException("Invalid HKDF hash type: " + aesCtrHmacStreamingParams.m19557d0().getNumber());
        }
        if (aesCtrHmacStreamingParams.m19558e0().m19314Z() == HashType.UNKNOWN_HASH) {
            throw new GeneralSecurityException("unknown HMAC hash type");
        }
        m20005q(aesCtrHmacStreamingParams.m19558e0());
        if (aesCtrHmacStreamingParams.m19555a0() < aesCtrHmacStreamingParams.m19556c0() + aesCtrHmacStreamingParams.m19558e0().m19315a0() + 9) {
            throw new GeneralSecurityException("ciphertext_segment_size must be at least (derived_key_size + tag_size + NONCE_PREFIX_IN_BYTES + 2)");
        }
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesCtrHmacStreamingKeyFormat, AesCtrHmacStreamingKey> mo8117f() {
        return new b(AesCtrHmacStreamingKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m20007n() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AesCtrHmacStreamingKey mo8119h(ByteString byteString) {
        return AesCtrHmacStreamingKey.m19527d0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo8120j(AesCtrHmacStreamingKey aesCtrHmacStreamingKey) throws GeneralSecurityException {
        Validators.m21572c(aesCtrHmacStreamingKey.m19532b0(), m20007n());
        if (aesCtrHmacStreamingKey.m19530Z().size() < 16) {
            throw new GeneralSecurityException("key_value must have at least 16 bytes");
        }
        if (aesCtrHmacStreamingKey.m19530Z().size() < aesCtrHmacStreamingKey.m19531a0().m19556c0()) {
            throw new GeneralSecurityException("key_value must have at least as many bits as derived keys");
        }
        m20006s(aesCtrHmacStreamingKey.m19531a0());
    }
}
