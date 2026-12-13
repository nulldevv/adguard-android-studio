package p388k6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import p282b6.Key2;
import p282b6.KeyTemplate;
import p282b6.Mac;
import p282b6.Registry2;
import p344g6.TinkFipsUtil;
import p377j6.KeyTypeManager;
import p377j6.MutablePrimitiveRegistry;
import p377j6.PrimitiveConstructor;
import p377j6.PrimitiveFactory;
import p399l6.ChunkedHmacImpl;
import p432o6.HashType;
import p432o6.HmacKey2;
import p432o6.HmacKeyFormat;
import p432o6.HmacParams;
import p432o6.KeyData;
import p454q6.PrfHmacJce;
import p454q6.PrfMac;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: k6.k, reason: use source file name */
/* JADX INFO: compiled from: HmacKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class HmacKeyManager extends KeyTypeManager<HmacKey2> {

    /* JADX INFO: renamed from: d */
    public static final PrimitiveConstructor<HmacKey, ChunkedMac> f36520d = PrimitiveConstructor.m33111b(new PrimitiveConstructor.b() { // from class: k6.j
        @Override // p377j6.PrimitiveConstructor.b
        /* JADX INFO: renamed from: a */
        public final Object mo33115a(Key2 key2) {
            return new ChunkedHmacImpl((HmacKey) key2);
        }
    }, HmacKey.class, ChunkedMac.class);

    /* JADX INFO: renamed from: k6.k$a */
    /* JADX INFO: compiled from: HmacKeyManager.java */
    public class a extends PrimitiveFactory<Mac, HmacKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Mac mo16220a(HmacKey2 hmacKey2) throws GeneralSecurityException {
            HashType hashTypeM36348Z = hmacKey2.m36324b0().m36348Z();
            SecretKeySpec secretKeySpec = new SecretKeySpec(hmacKey2.m36323a0().m25315w(), "HMAC");
            int iM36349a0 = hmacKey2.m36324b0().m36349a0();
            int i10 = c.f36522a[hashTypeM36348Z.ordinal()];
            if (i10 == 1) {
                return new PrfMac(new PrfHmacJce("HMACSHA1", secretKeySpec), iM36349a0);
            }
            if (i10 == 2) {
                return new PrfMac(new PrfHmacJce("HMACSHA224", secretKeySpec), iM36349a0);
            }
            if (i10 == 3) {
                return new PrfMac(new PrfHmacJce("HMACSHA256", secretKeySpec), iM36349a0);
            }
            if (i10 == 4) {
                return new PrfMac(new PrfHmacJce("HMACSHA384", secretKeySpec), iM36349a0);
            }
            if (i10 == 5) {
                return new PrfMac(new PrfHmacJce("HMACSHA512", secretKeySpec), iM36349a0);
            }
            throw new GeneralSecurityException("unknown hash");
        }
    }

    /* JADX INFO: renamed from: k6.k$b */
    /* JADX INFO: compiled from: HmacKeyManager.java */
    public class b extends KeyTypeManager.a<HmacKeyFormat, HmacKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<HmacKeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("HMAC_SHA256_128BITTAG", HmacKeyManager.m33813m(32, 16, hashType, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("HMAC_SHA256_128BITTAG_RAW", HmacKeyManager.m33813m(32, 16, hashType, bVar2));
            map.put("HMAC_SHA256_256BITTAG", HmacKeyManager.m33813m(32, 32, hashType, bVar));
            map.put("HMAC_SHA256_256BITTAG_RAW", HmacKeyManager.m33813m(32, 32, hashType, bVar2));
            HashType hashType2 = HashType.SHA512;
            map.put("HMAC_SHA512_128BITTAG", HmacKeyManager.m33813m(64, 16, hashType2, bVar));
            map.put("HMAC_SHA512_128BITTAG_RAW", HmacKeyManager.m33813m(64, 16, hashType2, bVar2));
            map.put("HMAC_SHA512_256BITTAG", HmacKeyManager.m33813m(64, 32, hashType2, bVar));
            map.put("HMAC_SHA512_256BITTAG_RAW", HmacKeyManager.m33813m(64, 32, hashType2, bVar2));
            map.put("HMAC_SHA512_512BITTAG", HmacKeyManager.m33813m(64, 64, hashType2, bVar));
            map.put("HMAC_SHA512_512BITTAG_RAW", HmacKeyManager.m33813m(64, 64, hashType2, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public HmacKey2 mo16222a(HmacKeyFormat hmacKeyFormat) {
            return HmacKey2.m36319d0().m36327A(HmacKeyManager.this.m33816n()).m36329z(hmacKeyFormat.m36339a0()).m36328y(ByteString3.m25298e(Random2.m37567c(hmacKeyFormat.m36338Z()))).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public HmacKeyFormat mo16223d(ByteString3 byteString3) {
            return HmacKeyFormat.m36335c0(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(HmacKeyFormat hmacKeyFormat) throws GeneralSecurityException {
            if (hmacKeyFormat.m36338Z() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            HmacKeyManager.m33815r(hmacKeyFormat.m36339a0());
        }
    }

    /* JADX INFO: renamed from: k6.k$c */
    /* JADX INFO: compiled from: HmacKeyManager.java */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36522a;

        static {
            int[] iArr = new int[HashType.values().length];
            f36522a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36522a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36522a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36522a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36522a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public HmacKeyManager() {
        super(HmacKey2.class, new a(Mac.class));
    }

    /* JADX INFO: renamed from: m */
    public static KeyTypeManager.a.C11596a<HmacKeyFormat> m33813m(int i10, int i11, HashType hashType, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C11596a<>(HmacKeyFormat.m36334b0().m36341z(HmacParams.m36346b0().m36351y(hashType).m36352z(i11).build()).m36340y(i10).build(), bVar);
    }

    /* JADX INFO: renamed from: p */
    public static void m33814p(boolean z9) {
        Registry2.m15668l(new HmacKeyManager(), z9);
        HmacProtoSerialization.m33838c();
        MutablePrimitiveRegistry.m33091c().m33094d(f36520d);
    }

    /* JADX INFO: renamed from: r */
    public static void m33815r(HmacParams hmacParams) throws GeneralSecurityException {
        if (hmacParams.m36349a0() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i10 = c.f36522a[hmacParams.m36348Z().ordinal()];
        if (i10 == 1) {
            if (hmacParams.m36349a0() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i10 == 2) {
            if (hmacParams.m36349a0() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i10 == 3) {
            if (hmacParams.m36349a0() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i10 == 4) {
            if (hmacParams.m36349a0() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i10 != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (hmacParams.m36349a0() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: a */
    public TinkFipsUtil.b mo16264a() {
        return TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<HmacKeyFormat, HmacKey2> mo16213f() {
        return new b(HmacKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m33816n() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public HmacKey2 mo16215h(ByteString3 byteString3) {
        return HmacKey2.m36320e0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo16216j(HmacKey2 hmacKey2) throws GeneralSecurityException {
        Validators.m37577c(hmacKey2.m36325c0(), m33816n());
        if (hmacKey2.m36323a0().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        m33815r(hmacKey2.m36324b0());
    }
}
