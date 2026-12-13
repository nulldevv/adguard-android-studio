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
import p432o6.AesCtrHmacStreamingKey;
import p432o6.AesCtrHmacStreamingKeyFormat;
import p432o6.AesCtrHmacStreamingParams;
import p432o6.HashType;
import p432o6.HmacParams;
import p432o6.KeyData;
import p454q6.AesCtrHmacStreaming;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: p6.a, reason: use source file name */
/* JADX INFO: compiled from: AesCtrHmacStreamingKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesCtrHmacStreamingKeyManager extends KeyTypeManager<AesCtrHmacStreamingKey> {

    /* JADX INFO: renamed from: p6.a$a */
    /* JADX INFO: compiled from: AesCtrHmacStreamingKeyManager.java */
    public class a extends PrimitiveFactory<StreamingAead, AesCtrHmacStreamingKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public StreamingAead mo16220a(AesCtrHmacStreamingKey aesCtrHmacStreamingKey) {
            return new AesCtrHmacStreaming(aesCtrHmacStreamingKey.m36564Z().m25315w(), StreamingAeadUtil.m37292a(aesCtrHmacStreamingKey.m36565a0().m36591d0()), aesCtrHmacStreamingKey.m36565a0().m36590c0(), StreamingAeadUtil.m37292a(aesCtrHmacStreamingKey.m36565a0().m36592e0().m36348Z()), aesCtrHmacStreamingKey.m36565a0().m36592e0().m36349a0(), aesCtrHmacStreamingKey.m36565a0().m36589a0(), 0);
        }
    }

    /* JADX INFO: renamed from: p6.a$b */
    /* JADX INFO: compiled from: AesCtrHmacStreamingKeyManager.java */
    public class b extends KeyTypeManager.a<AesCtrHmacStreamingKeyFormat, AesCtrHmacStreamingKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<AesCtrHmacStreamingKeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            AesCtrHmacStreamingKeyFormat aesCtrHmacStreamingKeyFormatM37265m = AesCtrHmacStreamingKeyManager.m37265m(16, hashType, 16, hashType, 32, 4096);
            KeyTemplate.b bVar = KeyTemplate.b.RAW;
            map.put("AES128_CTR_HMAC_SHA256_4KB", new KeyTypeManager.a.C11596a(aesCtrHmacStreamingKeyFormatM37265m, bVar));
            map.put("AES128_CTR_HMAC_SHA256_1MB", new KeyTypeManager.a.C11596a(AesCtrHmacStreamingKeyManager.m37265m(16, hashType, 16, hashType, 32, 1048576), bVar));
            map.put("AES256_CTR_HMAC_SHA256_4KB", new KeyTypeManager.a.C11596a(AesCtrHmacStreamingKeyManager.m37265m(32, hashType, 32, hashType, 32, 4096), bVar));
            map.put("AES256_CTR_HMAC_SHA256_1MB", new KeyTypeManager.a.C11596a(AesCtrHmacStreamingKeyManager.m37265m(32, hashType, 32, hashType, 32, 1048576), bVar));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesCtrHmacStreamingKey mo16222a(AesCtrHmacStreamingKeyFormat aesCtrHmacStreamingKeyFormat) {
            return AesCtrHmacStreamingKey.m36560c0().m36569y(ByteString3.m25298e(Random2.m37567c(aesCtrHmacStreamingKeyFormat.m36578Y()))).m36570z(aesCtrHmacStreamingKeyFormat.m36579Z()).m36568A(AesCtrHmacStreamingKeyManager.this.m37269n()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesCtrHmacStreamingKeyFormat mo16223d(ByteString3 byteString3) {
            return AesCtrHmacStreamingKeyFormat.m36575b0(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(AesCtrHmacStreamingKeyFormat aesCtrHmacStreamingKeyFormat) throws GeneralSecurityException {
            if (aesCtrHmacStreamingKeyFormat.m36578Y() < 16) {
                throw new GeneralSecurityException("key_size must be at least 16 bytes");
            }
            AesCtrHmacStreamingKeyManager.m37268s(aesCtrHmacStreamingKeyFormat.m36579Z());
        }
    }

    /* JADX INFO: renamed from: p6.a$c */
    /* JADX INFO: compiled from: AesCtrHmacStreamingKeyManager.java */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39134a;

        static {
            int[] iArr = new int[HashType.values().length];
            f39134a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39134a[HashType.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39134a[HashType.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AesCtrHmacStreamingKeyManager() {
        super(AesCtrHmacStreamingKey.class, new a(StreamingAead.class));
    }

    /* JADX INFO: renamed from: m */
    public static AesCtrHmacStreamingKeyFormat m37265m(int i10, HashType hashType, int i11, HashType hashType2, int i12, int i13) {
        return AesCtrHmacStreamingKeyFormat.m36574a0().m36581z(AesCtrHmacStreamingParams.m36588g0().m36599y(i13).m36600z(i11).m36597A(hashType).m36598B(HmacParams.m36346b0().m36351y(hashType2).m36352z(i12).build()).build()).m36580y(i10).build();
    }

    /* JADX INFO: renamed from: p */
    public static void m37266p(boolean z9) {
        Registry2.m15668l(new AesCtrHmacStreamingKeyManager(), z9);
    }

    /* JADX INFO: renamed from: q */
    public static void m37267q(HmacParams hmacParams) throws GeneralSecurityException {
        if (hmacParams.m36349a0() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i10 = c.f39134a[hmacParams.m36348Z().ordinal()];
        if (i10 == 1) {
            if (hmacParams.m36349a0() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i10 == 2) {
            if (hmacParams.m36349a0() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i10 != 3) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (hmacParams.m36349a0() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m37268s(AesCtrHmacStreamingParams aesCtrHmacStreamingParams) throws GeneralSecurityException {
        Validators.m37575a(aesCtrHmacStreamingParams.m36590c0());
        if (aesCtrHmacStreamingParams.m36591d0() != HashType.SHA1 && aesCtrHmacStreamingParams.m36591d0() != HashType.SHA256 && aesCtrHmacStreamingParams.m36591d0() != HashType.SHA512) {
            throw new GeneralSecurityException("Invalid HKDF hash type: " + aesCtrHmacStreamingParams.m36591d0().getNumber());
        }
        if (aesCtrHmacStreamingParams.m36592e0().m36348Z() == HashType.UNKNOWN_HASH) {
            throw new GeneralSecurityException("unknown HMAC hash type");
        }
        m37267q(aesCtrHmacStreamingParams.m36592e0());
        if (aesCtrHmacStreamingParams.m36589a0() < aesCtrHmacStreamingParams.m36590c0() + aesCtrHmacStreamingParams.m36592e0().m36349a0() + 9) {
            throw new GeneralSecurityException("ciphertext_segment_size must be at least (derived_key_size + tag_size + NONCE_PREFIX_IN_BYTES + 2)");
        }
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesCtrHmacStreamingKeyFormat, AesCtrHmacStreamingKey> mo16213f() {
        return new b(AesCtrHmacStreamingKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m37269n() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AesCtrHmacStreamingKey mo16215h(ByteString3 byteString3) {
        return AesCtrHmacStreamingKey.m36561d0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo16216j(AesCtrHmacStreamingKey aesCtrHmacStreamingKey) throws GeneralSecurityException {
        Validators.m37577c(aesCtrHmacStreamingKey.m36566b0(), m37269n());
        if (aesCtrHmacStreamingKey.m36564Z().size() < 16) {
            throw new GeneralSecurityException("key_value must have at least 16 bytes");
        }
        if (aesCtrHmacStreamingKey.m36564Z().size() < aesCtrHmacStreamingKey.m36565a0().m36590c0()) {
            throw new GeneralSecurityException("key_value must have at least as many bits as derived keys");
        }
        m37268s(aesCtrHmacStreamingKey.m36565a0());
    }
}
