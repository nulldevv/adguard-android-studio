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
import p432o6.ChaCha20Poly1305Key2;
import p432o6.ChaCha20Poly1305KeyFormat;
import p432o6.KeyData;
import p454q6.ChaCha20Poly1305;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: c6.z, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class ChaCha20Poly1305KeyManager extends KeyTypeManager<ChaCha20Poly1305Key2> {

    /* JADX INFO: renamed from: c6.z$a */
    /* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
    public class a extends PrimitiveFactory<Aead, ChaCha20Poly1305Key2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p377j6.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo16220a(ChaCha20Poly1305Key2 chaCha20Poly1305Key2) {
            return new ChaCha20Poly1305(chaCha20Poly1305Key2.m36771Y().m25315w());
        }
    }

    public ChaCha20Poly1305KeyManager() {
        super(ChaCha20Poly1305Key2.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: m */
    public static void m16376m(boolean z9) {
        Registry2.m15668l(new ChaCha20Poly1305KeyManager(), z9);
        ChaCha20Poly1305ProtoSerialization.m16208c();
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo16212d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<ChaCha20Poly1305KeyFormat, ChaCha20Poly1305Key2> mo16213f() {
        return new b(ChaCha20Poly1305KeyFormat.class);
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo16214g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: k */
    public int m16377k() {
        return 0;
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ChaCha20Poly1305Key2 mo16215h(ByteString3 byteString3) {
        return ChaCha20Poly1305Key2.m36768b0(byteString3, ExtensionRegistryLite.m25671b());
    }

    @Override // p377j6.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo16216j(ChaCha20Poly1305Key2 chaCha20Poly1305Key2) throws GeneralSecurityException {
        Validators.m37577c(chaCha20Poly1305Key2.m36772Z(), m16377k());
        if (chaCha20Poly1305Key2.m36771Y().size() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* JADX INFO: renamed from: c6.z$b */
    /* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
    public class b extends KeyTypeManager.a<ChaCha20Poly1305KeyFormat, ChaCha20Poly1305Key2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C11596a<ChaCha20Poly1305KeyFormat>> mo16244c() {
            HashMap map = new HashMap();
            map.put("CHACHA20_POLY1305", new KeyTypeManager.a.C11596a(ChaCha20Poly1305KeyFormat.m36776W(), KeyTemplate.b.TINK));
            map.put("CHACHA20_POLY1305_RAW", new KeyTypeManager.a.C11596a(ChaCha20Poly1305KeyFormat.m36776W(), KeyTemplate.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public ChaCha20Poly1305Key2 mo16222a(ChaCha20Poly1305KeyFormat chaCha20Poly1305KeyFormat) {
            return ChaCha20Poly1305Key2.m36767a0().m36774z(ChaCha20Poly1305KeyManager.this.m16377k()).m36773y(ByteString3.m25298e(Random2.m37567c(32))).build();
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public ChaCha20Poly1305KeyFormat mo16223d(ByteString3 byteString3) {
            return ChaCha20Poly1305KeyFormat.m36777X(byteString3, ExtensionRegistryLite.m25671b());
        }

        @Override // p377j6.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo16224e(ChaCha20Poly1305KeyFormat chaCha20Poly1305KeyFormat) {
        }
    }
}
