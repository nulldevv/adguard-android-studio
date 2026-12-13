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
import p355k5.ChaCha20Poly1305Key2;
import p355k5.ChaCha20Poly1305KeyFormat;
import p355k5.KeyData;
import p375m5.ChaCha20Poly1305;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: Y4.z, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class ChaCha20Poly1305KeyManager extends KeyTypeManager<ChaCha20Poly1305Key2> {

    /* JADX INFO: renamed from: Y4.z$a */
    /* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
    public class a extends PrimitiveFactory<Aead, ChaCha20Poly1305Key2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo8124a(ChaCha20Poly1305Key2 chaCha20Poly1305Key2) {
            return new ChaCha20Poly1305(chaCha20Poly1305Key2.m19737Y().m13336w());
        }
    }

    public ChaCha20Poly1305KeyManager() {
        super(ChaCha20Poly1305Key2.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: m */
    public static void m8280m(boolean z9) {
        Registry2.m7660l(new ChaCha20Poly1305KeyManager(), z9);
        ChaCha20Poly1305ProtoSerialization.m8112c();
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<ChaCha20Poly1305KeyFormat, ChaCha20Poly1305Key2> mo8117f() {
        return new b(ChaCha20Poly1305KeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: k */
    public int m8281k() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ChaCha20Poly1305Key2 mo8119h(ByteString byteString) {
        return ChaCha20Poly1305Key2.m19734b0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo8120j(ChaCha20Poly1305Key2 chaCha20Poly1305Key2) throws GeneralSecurityException {
        Validators.m21572c(chaCha20Poly1305Key2.m19738Z(), m8281k());
        if (chaCha20Poly1305Key2.m19737Y().size() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* JADX INFO: renamed from: Y4.z$b */
    /* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
    public class b extends KeyTypeManager.a<ChaCha20Poly1305KeyFormat, ChaCha20Poly1305Key2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<ChaCha20Poly1305KeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            map.put("CHACHA20_POLY1305", new KeyTypeManager.a.C7799a(ChaCha20Poly1305KeyFormat.m19742W(), KeyTemplate.b.TINK));
            map.put("CHACHA20_POLY1305_RAW", new KeyTypeManager.a.C7799a(ChaCha20Poly1305KeyFormat.m19742W(), KeyTemplate.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public ChaCha20Poly1305Key2 mo8126a(ChaCha20Poly1305KeyFormat chaCha20Poly1305KeyFormat) {
            return ChaCha20Poly1305Key2.m19733a0().m19740z(ChaCha20Poly1305KeyManager.this.m8281k()).m19739y(ByteString.m13319e(Random4.m21562c(32))).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public ChaCha20Poly1305KeyFormat mo8127d(ByteString byteString) {
            return ChaCha20Poly1305KeyFormat.m19743X(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(ChaCha20Poly1305KeyFormat chaCha20Poly1305KeyFormat) {
        }
    }
}
