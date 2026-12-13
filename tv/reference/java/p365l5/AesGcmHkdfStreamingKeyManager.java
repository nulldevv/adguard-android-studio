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
import p355k5.AesGcmHkdfStreamingKey;
import p355k5.AesGcmHkdfStreamingKeyFormat;
import p355k5.AesGcmHkdfStreamingParams;
import p355k5.HashType;
import p355k5.KeyData;
import p375m5.AesGcmHkdfStreaming;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: l5.b, reason: use source file name */
/* JADX INFO: compiled from: AesGcmHkdfStreamingKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmHkdfStreamingKeyManager extends KeyTypeManager<AesGcmHkdfStreamingKey> {

    /* JADX INFO: renamed from: l5.b$a */
    /* JADX INFO: compiled from: AesGcmHkdfStreamingKeyManager.java */
    public class a extends PrimitiveFactory<StreamingAead, AesGcmHkdfStreamingKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public StreamingAead mo8124a(AesGcmHkdfStreamingKey aesGcmHkdfStreamingKey) {
            return new AesGcmHkdfStreaming(aesGcmHkdfStreamingKey.m19643Z().m13336w(), StreamingAeadUtil.m20030a(aesGcmHkdfStreamingKey.m19644a0().m19672c0()), aesGcmHkdfStreamingKey.m19644a0().m19671b0(), aesGcmHkdfStreamingKey.m19644a0().m19670Z(), 0);
        }
    }

    /* JADX INFO: renamed from: l5.b$b */
    /* JADX INFO: compiled from: AesGcmHkdfStreamingKeyManager.java */
    public class b extends KeyTypeManager.a<AesGcmHkdfStreamingKeyFormat, AesGcmHkdfStreamingKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<AesGcmHkdfStreamingKeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            AesGcmHkdfStreamingKeyFormat aesGcmHkdfStreamingKeyFormatM20016m = AesGcmHkdfStreamingKeyManager.m20016m(16, hashType, 16, 4096);
            KeyTemplate.b bVar = KeyTemplate.b.RAW;
            map.put("AES128_GCM_HKDF_4KB", new KeyTypeManager.a.C7799a(aesGcmHkdfStreamingKeyFormatM20016m, bVar));
            map.put("AES128_GCM_HKDF_1MB", new KeyTypeManager.a.C7799a(AesGcmHkdfStreamingKeyManager.m20016m(16, hashType, 16, 1048576), bVar));
            map.put("AES256_GCM_HKDF_4KB", new KeyTypeManager.a.C7799a(AesGcmHkdfStreamingKeyManager.m20016m(32, hashType, 32, 4096), bVar));
            map.put("AES256_GCM_HKDF_1MB", new KeyTypeManager.a.C7799a(AesGcmHkdfStreamingKeyManager.m20016m(32, hashType, 32, 1048576), bVar));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesGcmHkdfStreamingKey mo8126a(AesGcmHkdfStreamingKeyFormat aesGcmHkdfStreamingKeyFormat) {
            return AesGcmHkdfStreamingKey.m19639c0().m19648y(ByteString.m13319e(Random4.m21562c(aesGcmHkdfStreamingKeyFormat.m19657Y()))).m19649z(aesGcmHkdfStreamingKeyFormat.m19658Z()).m19647A(AesGcmHkdfStreamingKeyManager.this.m20019n()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesGcmHkdfStreamingKeyFormat mo8127d(ByteString byteString) {
            return AesGcmHkdfStreamingKeyFormat.m19654b0(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(AesGcmHkdfStreamingKeyFormat aesGcmHkdfStreamingKeyFormat) throws GeneralSecurityException {
            if (aesGcmHkdfStreamingKeyFormat.m19657Y() < 16) {
                throw new GeneralSecurityException("key_size must be at least 16 bytes");
            }
            AesGcmHkdfStreamingKeyManager.m20018r(aesGcmHkdfStreamingKeyFormat.m19658Z());
        }
    }

    public AesGcmHkdfStreamingKeyManager() {
        super(AesGcmHkdfStreamingKey.class, new a(StreamingAead.class));
    }

    /* JADX INFO: renamed from: m */
    public static AesGcmHkdfStreamingKeyFormat m20016m(int i9, HashType hashType, int i10, int i11) {
        return AesGcmHkdfStreamingKeyFormat.m19653a0().m19659y(i9).m19660z(AesGcmHkdfStreamingParams.m19666d0().m19674y(i11).m19675z(i10).m19673A(hashType).build()).build();
    }

    /* JADX INFO: renamed from: p */
    public static void m20017p(boolean z9) {
        Registry2.m7660l(new AesGcmHkdfStreamingKeyManager(), z9);
    }

    /* JADX INFO: renamed from: r */
    public static void m20018r(AesGcmHkdfStreamingParams aesGcmHkdfStreamingParams) throws GeneralSecurityException {
        Validators.m21570a(aesGcmHkdfStreamingParams.m19671b0());
        if (aesGcmHkdfStreamingParams.m19672c0() == HashType.UNKNOWN_HASH) {
            throw new GeneralSecurityException("unknown HKDF hash type");
        }
        if (aesGcmHkdfStreamingParams.m19670Z() < aesGcmHkdfStreamingParams.m19671b0() + 25) {
            throw new GeneralSecurityException("ciphertext_segment_size must be at least (derived_key_size + NONCE_PREFIX_IN_BYTES + TAG_SIZE_IN_BYTES + 2)");
        }
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesGcmHkdfStreamingKeyFormat, AesGcmHkdfStreamingKey> mo8117f() {
        return new b(AesGcmHkdfStreamingKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m20019n() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AesGcmHkdfStreamingKey mo8119h(ByteString byteString) {
        return AesGcmHkdfStreamingKey.m19640d0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo8120j(AesGcmHkdfStreamingKey aesGcmHkdfStreamingKey) throws GeneralSecurityException {
        Validators.m21572c(aesGcmHkdfStreamingKey.m19645b0(), m20019n());
        m20018r(aesGcmHkdfStreamingKey.m19644a0());
    }
}
