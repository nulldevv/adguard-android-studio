package p293c6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p282b6.Aead;
import p282b6.KeyTemplate;
import p282b6.Registry2;
import p377j6.KeyTypeManager;
import p377j6.PrimitiveFactory;
import p432o6.AesEaxKey2;
import p432o6.AesEaxKeyFormat;
import p432o6.AesEaxParams;
import p432o6.KeyData;
import p454q6.AesEaxJce;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: c6.h, reason: use source file name */
/* JADX INFO: compiled from: AesEaxKeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesEaxKeyManager extends KeyTypeManager<AesEaxKey2> {

    /* JADX INFO: renamed from: c6.h$a */
    /* JADX INFO: compiled from: AesEaxKeyManager.java */
    public class a extends PrimitiveFactory<Aead, AesEaxKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo16220a(AesEaxKey2 aesEaxKey2) {
            return new AesEaxJce(aesEaxKey2.m36644Z().m25315w(), aesEaxKey2.m36645a0().m36667Y());
        }
    }

    /* JADX INFO: renamed from: c6.h$b */
    /* JADX INFO: compiled from: AesEaxKeyManager.java */
    public class b extends KeyTypeManager.a<AesEaxKeyFormat, AesEaxKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<AesEaxKeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES128_EAX", AesEaxKeyManager.m16288l(16, 16, bVar));
            KeyTemplate.b bVar2 = KeyTemplate.b.RAW;
            map.put("AES128_EAX_RAW", AesEaxKeyManager.m16288l(16, 16, bVar2));
            map.put("AES256_EAX", AesEaxKeyManager.m16288l(32, 16, bVar));
            map.put("AES256_EAX_RAW", AesEaxKeyManager.m16288l(32, 16, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesEaxKey2 mo16222a(AesEaxKeyFormat aesEaxKeyFormat) {
            return AesEaxKey2.m36640c0().m36649y(ByteString3.m25298e(Random2.m37567c(aesEaxKeyFormat.m36658Y()))).m36650z(aesEaxKeyFormat.m36659Z()).m36648A(AesEaxKeyManager.this.m16290m()).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesEaxKeyFormat mo16223d(ByteString3 byteString3) {
            return AesEaxKeyFormat.m36655b0(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(AesEaxKeyFormat aesEaxKeyFormat) throws GeneralSecurityException {
            Validators.m37575a(aesEaxKeyFormat.m36658Y());
            if (aesEaxKeyFormat.m36659Z().m36667Y() != 12 && aesEaxKeyFormat.m36659Z().m36667Y() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
        }
    }

    public AesEaxKeyManager() {
        super(AesEaxKey2.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: l */
    public static KeyTypeManager.a.C11596a<AesEaxKeyFormat> m16288l(int i10, int i11, KeyTemplate.b bVar) {
        return new KeyTypeManager.a.C11596a<>(AesEaxKeyFormat.m36654a0().m36660y(i10).m36661z(AesEaxParams.m36665Z().m36668y(i11).build()).build(), bVar);
    }

    /* JADX INFO: renamed from: o */
    public static void m16289o(boolean z9) {
        Registry2.m15668l(new AesEaxKeyManager(), z9);
        AesEaxProtoSerialization.m16310c();
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesEaxKeyFormat, AesEaxKey2> mo16213f() {
        return new b(AesEaxKeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: m */
    public int m16290m() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AesEaxKey2 mo16215h(ByteString3 byteString3) {
        return AesEaxKey2.m36641d0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo16216j(AesEaxKey2 aesEaxKey2) throws GeneralSecurityException {
        Validators.m37577c(aesEaxKey2.m36646b0(), m16290m());
        Validators.m37575a(aesEaxKey2.m36644Z().size());
        if (aesEaxKey2.m36645a0().m36667Y() != 12 && aesEaxKey2.m36645a0().m36667Y() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
