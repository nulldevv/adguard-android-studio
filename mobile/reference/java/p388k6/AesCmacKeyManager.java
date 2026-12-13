package p388k6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p282b6.Key2;
import p282b6.KeyTemplate;
import p282b6.Mac;
import p282b6.Registry2;
import p377j6.KeyTypeManager;
import p377j6.MutablePrimitiveRegistry;
import p377j6.PrimitiveConstructor;
import p377j6.PrimitiveFactory;
import p399l6.ChunkedAesCmacImpl;
import p432o6.AesCmacKey2;
import p432o6.AesCmacKeyFormat;
import p432o6.AesCmacParams;
import p432o6.KeyData;
import p454q6.PrfAesCmac;
import p454q6.PrfMac;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: k6.c, reason: use source file name */
/* JADX INFO: compiled from: AesCmacKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesCmacKeyManager extends KeyTypeManager<AesCmacKey2> {

    /* JADX INFO: renamed from: d */
    public static final PrimitiveConstructor<AesCmacKey, ChunkedMac> f36492d = PrimitiveConstructor.m33111b(new PrimitiveConstructor.b() { // from class: k6.b
        @Override // p377j6.PrimitiveConstructor.b
        /* JADX INFO: renamed from: a */
        public final Object mo33115a(Key2 key2) {
            return new ChunkedAesCmacImpl((AesCmacKey) key2);
        }
    }, AesCmacKey.class, ChunkedMac.class);

    /* JADX INFO: renamed from: k6.c$a */
    /* JADX INFO: compiled from: AesCmacKeyManager.java */
    public class a extends PrimitiveFactory<Mac, AesCmacKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Mac mo16220a(AesCmacKey2 aesCmacKey2) {
            return new PrfMac(new PrfAesCmac(aesCmacKey2.m36503Z().m25315w()), aesCmacKey2.m36504a0().m36527Y());
        }
    }

    /* JADX INFO: renamed from: k6.c$b */
    /* JADX INFO: compiled from: AesCmacKeyManager.java */
    public class b extends KeyTypeManager.a<AesCmacKeyFormat, AesCmacKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<AesCmacKeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            AesCmacKeyFormat aesCmacKeyFormatBuild = AesCmacKeyFormat.m36515a0().m36521y(32).m36522z(AesCmacParams.m36526Z().m36529y(16).build()).build();
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES_CMAC", new KeyTypeManager.a.C11596a(aesCmacKeyFormatBuild, bVar));
            map.put("AES256_CMAC", new KeyTypeManager.a.C11596a(AesCmacKeyFormat.m36515a0().m36521y(32).m36522z(AesCmacParams.m36526Z().m36529y(16).build()).build(), bVar));
            map.put("AES256_CMAC_RAW", new KeyTypeManager.a.C11596a(AesCmacKeyFormat.m36515a0().m36521y(32).m36522z(AesCmacParams.m36526Z().m36529y(16).build()).build(), KeyTemplate.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesCmacKey2 mo16222a(AesCmacKeyFormat aesCmacKeyFormat) {
            return AesCmacKey2.m36501c0().m36509A(0).m36510y(ByteString3.m25298e(Random2.m37567c(aesCmacKeyFormat.m36518Y()))).m36511z(aesCmacKeyFormat.m36519Z()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesCmacKeyFormat mo16223d(ByteString3 byteString3) {
            return AesCmacKeyFormat.m36516b0(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(AesCmacKeyFormat aesCmacKeyFormat) throws GeneralSecurityException {
            AesCmacKeyManager.m33778q(aesCmacKeyFormat.m36519Z());
            AesCmacKeyManager.m33779r(aesCmacKeyFormat.m36518Y());
        }
    }

    public AesCmacKeyManager() {
        super(AesCmacKey2.class, new a(Mac.class));
    }

    /* JADX INFO: renamed from: o */
    public static void m33777o(boolean z9) {
        Registry2.m15668l(new AesCmacKeyManager(), z9);
        AesCmacProtoSerialization.m33799c();
        MutablePrimitiveRegistry.m33091c().m33094d(f36492d);
    }

    /* JADX INFO: renamed from: q */
    public static void m33778q(AesCmacParams aesCmacParams) throws GeneralSecurityException {
        if (aesCmacParams.m36527Y() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (aesCmacParams.m36527Y() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m33779r(int i10) throws GeneralSecurityException {
        if (i10 != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesCmacKeyFormat, AesCmacKey2> mo16213f() {
        return new b(AesCmacKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: m */
    public int m33780m() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AesCmacKey2 mo16215h(ByteString3 byteString3) {
        return AesCmacKey2.m36502d0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo16216j(AesCmacKey2 aesCmacKey2) throws GeneralSecurityException {
        Validators.m37577c(aesCmacKey2.m36505b0(), m33780m());
        m33779r(aesCmacKey2.m36503Z().size());
        m33778q(aesCmacKey2.m36504a0());
    }
}
