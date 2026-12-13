package p221Y4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import p212X4.Aead;
import p212X4.KeyTemplate;
import p212X4.Registry2;
import p240a5.AesGcmSiv;
import p305f5.KeyTypeManager;
import p305f5.PrimitiveFactory;
import p355k5.AesGcmSivKey2;
import p355k5.AesGcmSivKeyFormat;
import p355k5.KeyData;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: Y4.u, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSivKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmSivKeyManager extends KeyTypeManager<AesGcmSivKey2> {

    /* JADX INFO: renamed from: Y4.u$a */
    /* JADX INFO: compiled from: AesGcmSivKeyManager.java */
    public class a extends PrimitiveFactory<Aead, AesGcmSivKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo8124a(AesGcmSivKey2 aesGcmSivKey2) {
            return new AesGcmSiv(aesGcmSivKey2.m19701Y().m13336w());
        }
    }

    /* JADX INFO: renamed from: Y4.u$b */
    /* JADX INFO: compiled from: AesGcmSivKeyManager.java */
    public class b extends KeyTypeManager.a<AesGcmSivKeyFormat, AesGcmSivKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<AesGcmSivKeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES128_GCM_SIV", AesGcmSivKeyManager.m8257m(16, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("AES128_GCM_SIV_RAW", AesGcmSivKeyManager.m8257m(16, bVar2));
            map.put("AES256_GCM_SIV", AesGcmSivKeyManager.m8257m(32, bVar));
            map.put("AES256_GCM_SIV_RAW", AesGcmSivKeyManager.m8257m(32, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesGcmSivKey2 mo8126a(AesGcmSivKeyFormat aesGcmSivKeyFormat) {
            return AesGcmSivKey2.m19697a0().m19703y(ByteString.m13319e(Random4.m21562c(aesGcmSivKeyFormat.m19710X()))).m19704z(AesGcmSivKeyManager.this.m8259n()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesGcmSivKeyFormat mo8127d(ByteString byteString) {
            return AesGcmSivKeyFormat.m19708Z(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(AesGcmSivKeyFormat aesGcmSivKeyFormat) throws InvalidAlgorithmParameterException {
            Validators.m21570a(aesGcmSivKeyFormat.m19710X());
        }
    }

    public AesGcmSivKeyManager() {
        super(AesGcmSivKey2.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: l */
    public static boolean m8256l() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static KeyTypeManager.a.C7799a<AesGcmSivKeyFormat> m8257m(int i9, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C7799a<>(AesGcmSivKeyFormat.m19707Y().m19711y(i9).build(), bVar);
    }

    /* JADX INFO: renamed from: p */
    public static void m8258p(boolean z9) {
        if (m8256l()) {
            Registry2.m7660l(new AesGcmSivKeyManager(), z9);
            AesGcmSivProtoSerialization.m8275c();
        }
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesGcmSivKeyFormat, AesGcmSivKey2> mo8117f() {
        return new b(AesGcmSivKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: n */
    public int m8259n() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AesGcmSivKey2 mo8119h(ByteString byteString) {
        return AesGcmSivKey2.m19698b0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo8120j(AesGcmSivKey2 aesGcmSivKey2) throws GeneralSecurityException {
        Validators.m21572c(aesGcmSivKey2.m19702Z(), m8259n());
        Validators.m21570a(aesGcmSivKey2.m19701Y().size());
    }
}
