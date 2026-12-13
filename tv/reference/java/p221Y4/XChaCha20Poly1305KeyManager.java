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
import p355k5.KeyData;
import p355k5.XChaCha20Poly1305Key2;
import p355k5.XChaCha20Poly1305KeyFormat;
import p375m5.Random4;
import p375m5.Validators;
import p375m5.XChaCha20Poly1305;

/* JADX INFO: renamed from: Y4.H, reason: use source file name */
/* JADX INFO: compiled from: XChaCha20Poly1305KeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class XChaCha20Poly1305KeyManager extends KeyTypeManager<XChaCha20Poly1305Key2> {

    /* JADX INFO: renamed from: Y4.H$a */
    /* JADX INFO: compiled from: XChaCha20Poly1305KeyManager.java */
    public class a extends PrimitiveFactory<Aead, XChaCha20Poly1305Key2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Aead mo8124a(XChaCha20Poly1305Key2 xChaCha20Poly1305Key2) {
            return new XChaCha20Poly1305(xChaCha20Poly1305Key2.m19456Y().m13336w());
        }
    }

    public XChaCha20Poly1305KeyManager() {
        super(XChaCha20Poly1305Key2.class, new a(Aead.class));
    }

    /* JADX INFO: renamed from: m */
    public static void m8143m(boolean z9) {
        Registry2.m7660l(new XChaCha20Poly1305KeyManager(), z9);
        XChaCha20Poly1305ProtoSerialization.m8156c();
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<XChaCha20Poly1305KeyFormat, XChaCha20Poly1305Key2> mo8117f() {
        return new b(XChaCha20Poly1305KeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: k */
    public int m8144k() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public XChaCha20Poly1305Key2 mo8119h(ByteString byteString) {
        return XChaCha20Poly1305Key2.m19453b0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo8120j(XChaCha20Poly1305Key2 xChaCha20Poly1305Key2) throws GeneralSecurityException {
        Validators.m21572c(xChaCha20Poly1305Key2.m19457Z(), m8144k());
        if (xChaCha20Poly1305Key2.m19456Y().size() != 32) {
            throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* JADX INFO: renamed from: Y4.H$b */
    /* JADX INFO: compiled from: XChaCha20Poly1305KeyManager.java */
    public class b extends KeyTypeManager.a<XChaCha20Poly1305KeyFormat, XChaCha20Poly1305Key2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<XChaCha20Poly1305KeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            map.put("XCHACHA20_POLY1305", new KeyTypeManager.a.C7799a(XChaCha20Poly1305KeyFormat.m19461W(), KeyTemplate.b.TINK));
            map.put("XCHACHA20_POLY1305_RAW", new KeyTypeManager.a.C7799a(XChaCha20Poly1305KeyFormat.m19461W(), KeyTemplate.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public XChaCha20Poly1305Key2 mo8126a(XChaCha20Poly1305KeyFormat xChaCha20Poly1305KeyFormat) {
            return XChaCha20Poly1305Key2.m19452a0().m19459z(XChaCha20Poly1305KeyManager.this.m8144k()).m19458y(ByteString.m13319e(Random4.m21562c(32))).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public XChaCha20Poly1305KeyFormat mo8127d(ByteString byteString) {
            return XChaCha20Poly1305KeyFormat.m19462X(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(XChaCha20Poly1305KeyFormat xChaCha20Poly1305KeyFormat) {
        }
    }
}
