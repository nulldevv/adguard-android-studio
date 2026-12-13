package p293c6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import p282b6.Aead;
import p282b6.KeyTemplate;
import p282b6.Registry2;
import p322e6.AesGcmSiv;
import p377j6.KeyTypeManager;
import p377j6.PrimitiveFactory;
import p432o6.AesGcmSivKey2;
import p432o6.AesGcmSivKeyFormat;
import p432o6.KeyData;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: c6.u, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSivKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmSivKeyManager extends KeyTypeManager<AesGcmSivKey2> {

    /* JADX INFO: renamed from: c6.u$a */
    /* JADX INFO: compiled from: AesGcmSivKeyManager.java */
    public class a extends PrimitiveFactory<Aead, AesGcmSivKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo16220a(AesGcmSivKey2 aesGcmSivKey2) {
            return new AesGcmSiv(aesGcmSivKey2.m36735Y().m25315w());
        }
    }

    /* JADX INFO: renamed from: c6.u$b */
    /* JADX INFO: compiled from: AesGcmSivKeyManager.java */
    public class b extends KeyTypeManager.a<AesGcmSivKeyFormat, AesGcmSivKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<AesGcmSivKeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES128_GCM_SIV", AesGcmSivKeyManager.m16353m(16, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("AES128_GCM_SIV_RAW", AesGcmSivKeyManager.m16353m(16, bVar2));
            map.put("AES256_GCM_SIV", AesGcmSivKeyManager.m16353m(32, bVar));
            map.put("AES256_GCM_SIV_RAW", AesGcmSivKeyManager.m16353m(32, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesGcmSivKey2 mo16222a(AesGcmSivKeyFormat aesGcmSivKeyFormat) {
            return AesGcmSivKey2.m36731a0().m36737y(ByteString3.m25298e(Random2.m37567c(aesGcmSivKeyFormat.m36744X()))).m36738z(AesGcmSivKeyManager.this.m16355n()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesGcmSivKeyFormat mo16223d(ByteString3 byteString3) {
            return AesGcmSivKeyFormat.m36742Z(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(AesGcmSivKeyFormat aesGcmSivKeyFormat) throws InvalidAlgorithmParameterException {
            Validators.m37575a(aesGcmSivKeyFormat.m36744X());
        }
    }

    public AesGcmSivKeyManager() {
        super(AesGcmSivKey2.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: l */
    public static boolean m16352l() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static KeyTypeManager.a.C11596a<AesGcmSivKeyFormat> m16353m(int i10, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C11596a<>(AesGcmSivKeyFormat.m36741Y().m36745y(i10).build(), bVar);
    }

    /* JADX INFO: renamed from: p */
    public static void m16354p(boolean z9) {
        if (m16352l()) {
            Registry2.m15668l(new AesGcmSivKeyManager(), z9);
            AesGcmSivProtoSerialization.m16371c();
        }
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesGcmSivKeyFormat, AesGcmSivKey2> mo16213f() {
        return new b(AesGcmSivKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m16355n() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AesGcmSivKey2 mo16215h(ByteString3 byteString3) {
        return AesGcmSivKey2.m36732b0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo16216j(AesGcmSivKey2 aesGcmSivKey2) throws GeneralSecurityException {
        Validators.m37577c(aesGcmSivKey2.m36736Z(), m16355n());
        Validators.m37575a(aesGcmSivKey2.m36735Y().size());
    }
}
