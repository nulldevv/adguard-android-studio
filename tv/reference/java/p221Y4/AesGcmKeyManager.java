package p221Y4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p212X4.Aead;
import p212X4.KeyTemplate;
import p212X4.Registry2;
import p264c5.TinkFipsUtil;
import p305f5.KeyTypeManager;
import p305f5.PrimitiveFactory;
import p355k5.AesGcmKey2;
import p355k5.AesGcmKeyFormat;
import p355k5.KeyData;
import p375m5.AesGcmJce;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: Y4.p, reason: use source file name */
/* JADX INFO: compiled from: AesGcmKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmKeyManager extends KeyTypeManager<AesGcmKey2> {

    /* JADX INFO: renamed from: Y4.p$a */
    /* JADX INFO: compiled from: AesGcmKeyManager.java */
    public class a extends PrimitiveFactory<Aead, AesGcmKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo8124a(AesGcmKey2 aesGcmKey2) {
            return new AesGcmJce(aesGcmKey2.m19683Y().m13336w());
        }
    }

    /* JADX INFO: renamed from: Y4.p$b */
    /* JADX INFO: compiled from: AesGcmKeyManager.java */
    public class b extends KeyTypeManager.a<AesGcmKeyFormat, AesGcmKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<AesGcmKeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES128_GCM", AesGcmKeyManager.m8224l(16, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("AES128_GCM_RAW", AesGcmKeyManager.m8224l(16, bVar2));
            map.put("AES256_GCM", AesGcmKeyManager.m8224l(32, bVar));
            map.put("AES256_GCM_RAW", AesGcmKeyManager.m8224l(32, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesGcmKey2 mo8126a(AesGcmKeyFormat aesGcmKeyFormat) {
            return AesGcmKey2.m19679a0().m19685y(ByteString.m13319e(Random4.m21562c(aesGcmKeyFormat.m19692X()))).m19686z(AesGcmKeyManager.this.m8226m()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesGcmKeyFormat mo8127d(ByteString byteString) {
            return AesGcmKeyFormat.m19690Z(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(AesGcmKeyFormat aesGcmKeyFormat) throws InvalidAlgorithmParameterException {
            Validators.m21570a(aesGcmKeyFormat.m19692X());
        }
    }

    public AesGcmKeyManager() {
        super(AesGcmKey2.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: l */
    public static KeyTypeManager.a.C7799a<AesGcmKeyFormat> m8224l(int i9, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C7799a<>(AesGcmKeyFormat.m19689Y().m19693y(i9).build(), bVar);
    }

    /* JADX INFO: renamed from: o */
    public static void m8225o(boolean z9) {
        Registry2.m7660l(new AesGcmKeyManager(), z9);
        AesGcmProtoSerialization.m8246c();
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: a */
    public TinkFipsUtil.b mo8168a() {
        return TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesGcmKeyFormat, AesGcmKey2> mo8117f() {
        return new b(AesGcmKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: m */
    public int m8226m() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AesGcmKey2 mo8119h(ByteString byteString) {
        return AesGcmKey2.m19680b0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo8120j(AesGcmKey2 aesGcmKey2) throws GeneralSecurityException {
        Validators.m21572c(aesGcmKey2.m19684Z(), m8226m());
        Validators.m21570a(aesGcmKey2.m19683Y().size());
    }
}
