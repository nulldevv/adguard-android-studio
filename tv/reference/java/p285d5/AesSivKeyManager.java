package p285d5;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p212X4.DeterministicAead;
import p212X4.KeyTemplate;
import p212X4.Registry2;
import p305f5.KeyTypeManager;
import p305f5.PrimitiveFactory;
import p355k5.AesSivKey;
import p355k5.AesSivKeyFormat;
import p355k5.KeyData;
import p375m5.AesSiv;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: d5.a, reason: use source file name */
/* JADX INFO: compiled from: AesSivKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesSivKeyManager extends KeyTypeManager<AesSivKey> {

    /* JADX INFO: renamed from: d5.a$a */
    /* JADX INFO: compiled from: AesSivKeyManager.java */
    public class a extends PrimitiveFactory<DeterministicAead, AesSivKey> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DeterministicAead mo8124a(AesSivKey aesSivKey) {
            return new AesSiv(aesSivKey.m19719Y().m13336w());
        }
    }

    /* JADX INFO: renamed from: d5.a$b */
    /* JADX INFO: compiled from: AesSivKeyManager.java */
    public class b extends KeyTypeManager.a<AesSivKeyFormat, AesSivKey> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<AesSivKeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            map.put("AES256_SIV", new KeyTypeManager.a.C7799a(AesSivKeyFormat.m19725Y().m19729y(64).build(), KeyTemplate.b.TINK));
            map.put("AES256_SIV_RAW", new KeyTypeManager.a.C7799a(AesSivKeyFormat.m19725Y().m19729y(64).build(), KeyTemplate.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesSivKey mo8126a(AesSivKeyFormat aesSivKeyFormat) {
            return AesSivKey.m19715a0().m19721y(ByteString.m13319e(Random4.m21562c(aesSivKeyFormat.m19728X()))).m19722z(AesSivKeyManager.this.m14353k()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesSivKeyFormat mo8127d(ByteString byteString) {
            return AesSivKeyFormat.m19726Z(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(AesSivKeyFormat aesSivKeyFormat) throws InvalidAlgorithmParameterException {
            if (aesSivKeyFormat.m19728X() == 64) {
                return;
            }
            throw new InvalidAlgorithmParameterException("invalid key size: " + aesSivKeyFormat.m19728X() + ". Valid keys must have 64 bytes.");
        }
    }

    public AesSivKeyManager() {
        super(AesSivKey.class, new a(DeterministicAead.class));
    }

    /* JADX INFO: renamed from: m */
    public static void m14352m(boolean z9) {
        Registry2.m7660l(new AesSivKeyManager(), z9);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesSivKeyFormat, AesSivKey> mo8117f() {
        return new b(AesSivKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: k */
    public int m14353k() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AesSivKey mo8119h(ByteString byteString) {
        return AesSivKey.m19716b0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo8120j(AesSivKey aesSivKey) throws GeneralSecurityException {
        Validators.m21572c(aesSivKey.m19720Z(), m14353k());
        if (aesSivKey.m19719Y().size() == 64) {
            return;
        }
        throw new InvalidKeyException("invalid key size: " + aesSivKey.m19719Y().size() + ". Valid keys must have 64 bytes.");
    }
}
