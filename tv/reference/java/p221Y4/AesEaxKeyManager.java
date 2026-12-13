package p221Y4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p212X4.Aead;
import p212X4.KeyTemplate;
import p212X4.Registry2;
import p305f5.KeyTypeManager;
import p305f5.PrimitiveFactory;
import p355k5.AesEaxKey2;
import p355k5.AesEaxKeyFormat;
import p355k5.AesEaxParams;
import p355k5.KeyData;
import p375m5.AesEaxJce;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: Y4.h, reason: use source file name */
/* JADX INFO: compiled from: AesEaxKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesEaxKeyManager extends KeyTypeManager<AesEaxKey2> {

    /* JADX INFO: renamed from: Y4.h$a */
    /* JADX INFO: compiled from: AesEaxKeyManager.java */
    public class a extends PrimitiveFactory<Aead, AesEaxKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo8124a(AesEaxKey2 aesEaxKey2) {
            return new AesEaxJce(aesEaxKey2.m19610Z().m13336w(), aesEaxKey2.m19611a0().m19633Y());
        }
    }

    /* JADX INFO: renamed from: Y4.h$b */
    /* JADX INFO: compiled from: AesEaxKeyManager.java */
    public class b extends KeyTypeManager.a<AesEaxKeyFormat, AesEaxKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<AesEaxKeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES128_EAX", AesEaxKeyManager.m8192l(16, 16, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("AES128_EAX_RAW", AesEaxKeyManager.m8192l(16, 16, bVar2));
            map.put("AES256_EAX", AesEaxKeyManager.m8192l(32, 16, bVar));
            map.put("AES256_EAX_RAW", AesEaxKeyManager.m8192l(32, 16, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesEaxKey2 mo8126a(AesEaxKeyFormat aesEaxKeyFormat) {
            return AesEaxKey2.m19606c0().m19615y(ByteString.m13319e(Random4.m21562c(aesEaxKeyFormat.m19624Y()))).m19616z(aesEaxKeyFormat.m19625Z()).m19614A(AesEaxKeyManager.this.m8194m()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesEaxKeyFormat mo8127d(ByteString byteString) {
            return AesEaxKeyFormat.m19621b0(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(AesEaxKeyFormat aesEaxKeyFormat) throws GeneralSecurityException {
            Validators.m21570a(aesEaxKeyFormat.m19624Y());
            if (aesEaxKeyFormat.m19625Z().m19633Y() != 12 && aesEaxKeyFormat.m19625Z().m19633Y() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
        }
    }

    public AesEaxKeyManager() {
        super(AesEaxKey2.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: l */
    public static KeyTypeManager.a.C7799a<AesEaxKeyFormat> m8192l(int i9, int i10, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C7799a<>(AesEaxKeyFormat.m19620a0().m19626y(i9).m19627z(AesEaxParams.m19631Z().m19634y(i10).build()).build(), bVar);
    }

    /* JADX INFO: renamed from: o */
    public static void m8193o(boolean z9) {
        Registry2.m7660l(new AesEaxKeyManager(), z9);
        AesEaxProtoSerialization.m8214c();
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesEaxKeyFormat, AesEaxKey2> mo8117f() {
        return new b(AesEaxKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: m */
    public int m8194m() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AesEaxKey2 mo8119h(ByteString byteString) {
        return AesEaxKey2.m19607d0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo8120j(AesEaxKey2 aesEaxKey2) throws GeneralSecurityException {
        Validators.m21572c(aesEaxKey2.m19612b0(), m8194m());
        Validators.m21570a(aesEaxKey2.m19610Z().size());
        if (aesEaxKey2.m19611a0().m19633Y() != 12 && aesEaxKey2.m19611a0().m19633Y() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
