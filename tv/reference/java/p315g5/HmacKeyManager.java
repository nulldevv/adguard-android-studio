package p315g5;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import p212X4.Key2;
import p212X4.KeyTemplate;
import p212X4.Mac;
import p212X4.Registry2;
import p264c5.TinkFipsUtil;
import p305f5.KeyTypeManager;
import p305f5.MutablePrimitiveRegistry;
import p305f5.PrimitiveConstructor;
import p305f5.PrimitiveFactory;
import p325h5.ChunkedHmacImpl;
import p355k5.HashType;
import p355k5.HmacKey2;
import p355k5.HmacKeyFormat;
import p355k5.HmacParams;
import p355k5.KeyData;
import p375m5.PrfHmacJce;
import p375m5.PrfMac;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: g5.k, reason: use source file name */
/* JADX INFO: compiled from: HmacKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HmacKeyManager extends KeyTypeManager<HmacKey2> {

    /* JADX INFO: renamed from: d */
    public static final PrimitiveConstructor<HmacKey, ChunkedMac> f13459d = PrimitiveConstructor.m14881b(new PrimitiveConstructor.b() { // from class: g5.j
        @Override // p305f5.PrimitiveConstructor.b
        /* JADX INFO: renamed from: a */
        public final Object mo14885a(Key2 key2) {
            return new ChunkedHmacImpl((HmacKey) key2);
        }
    }, HmacKey.class, ChunkedMac.class);

    /* JADX INFO: renamed from: g5.k$a */
    /* JADX INFO: compiled from: HmacKeyManager.java */
    public class a extends PrimitiveFactory<Mac, HmacKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Mac mo8124a(HmacKey2 hmacKey2) throws GeneralSecurityException {
            HashType hashTypeM19314Z = hmacKey2.m19290b0().m19314Z();
            SecretKeySpec secretKeySpec = new SecretKeySpec(hmacKey2.m19289a0().m13336w(), "HMAC");
            int iM19315a0 = hmacKey2.m19290b0().m19315a0();
            int i9 = c.f13461a[hashTypeM19314Z.ordinal()];
            if (i9 == 1) {
                return new PrfMac(new PrfHmacJce("HMACSHA1", secretKeySpec), iM19315a0);
            }
            if (i9 == 2) {
                return new PrfMac(new PrfHmacJce("HMACSHA224", secretKeySpec), iM19315a0);
            }
            if (i9 == 3) {
                return new PrfMac(new PrfHmacJce("HMACSHA256", secretKeySpec), iM19315a0);
            }
            if (i9 == 4) {
                return new PrfMac(new PrfHmacJce("HMACSHA384", secretKeySpec), iM19315a0);
            }
            if (i9 == 5) {
                return new PrfMac(new PrfHmacJce("HMACSHA512", secretKeySpec), iM19315a0);
            }
            throw new GeneralSecurityException("unknown hash");
        }
    }

    /* JADX INFO: renamed from: g5.k$b */
    /* JADX INFO: compiled from: HmacKeyManager.java */
    public class b extends KeyTypeManager.a<HmacKeyFormat, HmacKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<HmacKeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("HMAC_SHA256_128BITTAG", HmacKeyManager.m15147m(32, 16, hashType, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("HMAC_SHA256_128BITTAG_RAW", HmacKeyManager.m15147m(32, 16, hashType, bVar2));
            map.put("HMAC_SHA256_256BITTAG", HmacKeyManager.m15147m(32, 32, hashType, bVar));
            map.put("HMAC_SHA256_256BITTAG_RAW", HmacKeyManager.m15147m(32, 32, hashType, bVar2));
            HashType hashType2 = HashType.SHA512;
            map.put("HMAC_SHA512_128BITTAG", HmacKeyManager.m15147m(64, 16, hashType2, bVar));
            map.put("HMAC_SHA512_128BITTAG_RAW", HmacKeyManager.m15147m(64, 16, hashType2, bVar2));
            map.put("HMAC_SHA512_256BITTAG", HmacKeyManager.m15147m(64, 32, hashType2, bVar));
            map.put("HMAC_SHA512_256BITTAG_RAW", HmacKeyManager.m15147m(64, 32, hashType2, bVar2));
            map.put("HMAC_SHA512_512BITTAG", HmacKeyManager.m15147m(64, 64, hashType2, bVar));
            map.put("HMAC_SHA512_512BITTAG_RAW", HmacKeyManager.m15147m(64, 64, hashType2, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public HmacKey2 mo8126a(HmacKeyFormat hmacKeyFormat) {
            return HmacKey2.m19285d0().m19293A(HmacKeyManager.this.m15150n()).m19295z(hmacKeyFormat.m19305a0()).m19294y(ByteString.m13319e(Random4.m21562c(hmacKeyFormat.m19304Z()))).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public HmacKeyFormat mo8127d(ByteString byteString) {
            return HmacKeyFormat.m19301c0(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(HmacKeyFormat hmacKeyFormat) throws GeneralSecurityException {
            if (hmacKeyFormat.m19304Z() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            HmacKeyManager.m15149r(hmacKeyFormat.m19305a0());
        }
    }

    /* JADX INFO: renamed from: g5.k$c */
    /* JADX INFO: compiled from: HmacKeyManager.java */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13461a;

        static {
            int[] iArr = new int[HashType.values().length];
            f13461a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13461a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13461a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13461a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13461a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public HmacKeyManager() {
        super(HmacKey2.class, new a(Mac.class));
    }

    /* JADX INFO: renamed from: m */
    public static KeyTypeManager.a.C7799a<HmacKeyFormat> m15147m(int i9, int i10, HashType hashType, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C7799a<>(HmacKeyFormat.m19300b0().m19307z(HmacParams.m19312b0().m19317y(hashType).m19318z(i10).build()).m19306y(i9).build(), bVar);
    }

    /* JADX INFO: renamed from: p */
    public static void m15148p(boolean z9) {
        Registry2.m7660l(new HmacKeyManager(), z9);
        HmacProtoSerialization.m15172c();
        MutablePrimitiveRegistry.m14861c().m14864d(f13459d);
    }

    /* JADX INFO: renamed from: r */
    public static void m15149r(HmacParams hmacParams) throws GeneralSecurityException {
        if (hmacParams.m19315a0() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i9 = c.f13461a[hmacParams.m19314Z().ordinal()];
        if (i9 == 1) {
            if (hmacParams.m19315a0() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i9 == 2) {
            if (hmacParams.m19315a0() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i9 == 3) {
            if (hmacParams.m19315a0() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i9 == 4) {
            if (hmacParams.m19315a0() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i9 != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (hmacParams.m19315a0() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: a */
    public TinkFipsUtil.b mo8168a() {
        return TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<HmacKeyFormat, HmacKey2> mo8117f() {
        return new b(HmacKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m15150n() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public HmacKey2 mo8119h(ByteString byteString) {
        return HmacKey2.m19286e0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo8120j(HmacKey2 hmacKey2) throws GeneralSecurityException {
        Validators.m21572c(hmacKey2.m19291c0(), m15150n());
        if (hmacKey2.m19289a0().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        m15149r(hmacKey2.m19290b0());
    }
}
