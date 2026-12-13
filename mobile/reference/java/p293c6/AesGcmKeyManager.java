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
import p282b6.Registry2;
import p344g6.TinkFipsUtil;
import p377j6.KeyTypeManager;
import p377j6.PrimitiveFactory;
import p432o6.AesGcmKey2;
import p432o6.AesGcmKeyFormat;
import p432o6.KeyData;
import p454q6.AesGcmJce;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: c6.p, reason: use source file name */
/* JADX INFO: compiled from: AesGcmKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmKeyManager extends KeyTypeManager<AesGcmKey2> {

    /* JADX INFO: renamed from: c6.p$a */
    /* JADX INFO: compiled from: AesGcmKeyManager.java */
    public class a extends PrimitiveFactory<Aead, AesGcmKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo16220a(AesGcmKey2 aesGcmKey2) {
            return new AesGcmJce(aesGcmKey2.m36717Y().m25315w());
        }
    }

    /* JADX INFO: renamed from: c6.p$b */
    /* JADX INFO: compiled from: AesGcmKeyManager.java */
    public class b extends KeyTypeManager.a<AesGcmKeyFormat, AesGcmKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<AesGcmKeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES128_GCM", AesGcmKeyManager.m16320l(16, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("AES128_GCM_RAW", AesGcmKeyManager.m16320l(16, bVar2));
            map.put("AES256_GCM", AesGcmKeyManager.m16320l(32, bVar));
            map.put("AES256_GCM_RAW", AesGcmKeyManager.m16320l(32, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesGcmKey2 mo16222a(AesGcmKeyFormat aesGcmKeyFormat) {
            return AesGcmKey2.m36713a0().m36719y(ByteString3.m25298e(Random2.m37567c(aesGcmKeyFormat.m36726X()))).m36720z(AesGcmKeyManager.this.m16322m()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesGcmKeyFormat mo16223d(ByteString3 byteString3) {
            return AesGcmKeyFormat.m36724Z(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(AesGcmKeyFormat aesGcmKeyFormat) throws InvalidAlgorithmParameterException {
            Validators.m37575a(aesGcmKeyFormat.m36726X());
        }
    }

    public AesGcmKeyManager() {
        super(AesGcmKey2.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: l */
    public static KeyTypeManager.a.C11596a<AesGcmKeyFormat> m16320l(int i10, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C11596a<>(AesGcmKeyFormat.m36723Y().m36727y(i10).build(), bVar);
    }

    /* JADX INFO: renamed from: o */
    public static void m16321o(boolean z9) {
        Registry2.m15668l(new AesGcmKeyManager(), z9);
        AesGcmProtoSerialization.m16342c();
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: a */
    public TinkFipsUtil.b mo16264a() {
        return TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesGcmKeyFormat, AesGcmKey2> mo16213f() {
        return new b(AesGcmKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: m */
    public int m16322m() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AesGcmKey2 mo16215h(ByteString3 byteString3) {
        return AesGcmKey2.m36714b0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo16216j(AesGcmKey2 aesGcmKey2) throws GeneralSecurityException {
        Validators.m37577c(aesGcmKey2.m36718Z(), m16322m());
        Validators.m37575a(aesGcmKey2.m36717Y().size());
    }
}
