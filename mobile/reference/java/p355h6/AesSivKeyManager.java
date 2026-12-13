package p355h6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p282b6.DeterministicAead;
import p282b6.KeyTemplate;
import p282b6.Registry2;
import p377j6.KeyTypeManager;
import p377j6.PrimitiveFactory;
import p432o6.AesSivKey;
import p432o6.AesSivKeyFormat;
import p432o6.KeyData;
import p454q6.AesSiv;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: h6.a, reason: use source file name */
/* JADX INFO: compiled from: AesSivKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesSivKeyManager extends KeyTypeManager<AesSivKey> {

    /* JADX INFO: renamed from: h6.a$a */
    /* JADX INFO: compiled from: AesSivKeyManager.java */
    public class a extends PrimitiveFactory<DeterministicAead, AesSivKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DeterministicAead mo16220a(AesSivKey aesSivKey) {
            return new AesSiv(aesSivKey.m36753Y().m25315w());
        }
    }

    /* JADX INFO: renamed from: h6.a$b */
    /* JADX INFO: compiled from: AesSivKeyManager.java */
    public class b extends KeyTypeManager.a<AesSivKeyFormat, AesSivKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<AesSivKeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            map.put("AES256_SIV", new KeyTypeManager.a.C11596a(AesSivKeyFormat.m36759Y().m36763y(64).build(), KeyTemplate.b.TINK));
            map.put("AES256_SIV_RAW", new KeyTypeManager.a.C11596a(AesSivKeyFormat.m36759Y().m36763y(64).build(), KeyTemplate.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesSivKey mo16222a(AesSivKeyFormat aesSivKeyFormat) {
            return AesSivKey.m36749a0().m36755y(ByteString3.m25298e(Random2.m37567c(aesSivKeyFormat.m36762X()))).m36756z(AesSivKeyManager.this.m29579k()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesSivKeyFormat mo16223d(ByteString3 byteString3) {
            return AesSivKeyFormat.m36760Z(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(AesSivKeyFormat aesSivKeyFormat) throws InvalidAlgorithmParameterException {
            if (aesSivKeyFormat.m36762X() == 64) {
                return;
            }
            throw new InvalidAlgorithmParameterException("invalid key size: " + aesSivKeyFormat.m36762X() + ". Valid keys must have 64 bytes.");
        }
    }

    public AesSivKeyManager() {
        super(AesSivKey.class, new a(DeterministicAead.class));
    }

    /* JADX INFO: renamed from: m */
    public static void m29578m(boolean z9) {
        Registry2.m15668l(new AesSivKeyManager(), z9);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesSivKeyFormat, AesSivKey> mo16213f() {
        return new b(AesSivKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: k */
    public int m29579k() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AesSivKey mo16215h(ByteString3 byteString3) {
        return AesSivKey.m36750b0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo16216j(AesSivKey aesSivKey) throws GeneralSecurityException {
        Validators.m37577c(aesSivKey.m36754Z(), m29579k());
        if (aesSivKey.m36753Y().size() == 64) {
            return;
        }
        throw new InvalidKeyException("invalid key size: " + aesSivKey.m36753Y().size() + ". Valid keys must have 64 bytes.");
    }
}
