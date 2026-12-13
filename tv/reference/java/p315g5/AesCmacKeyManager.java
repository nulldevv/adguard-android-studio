package p315g5;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p212X4.Key2;
import p212X4.KeyTemplate;
import p212X4.Mac;
import p212X4.Registry2;
import p305f5.KeyTypeManager;
import p305f5.MutablePrimitiveRegistry;
import p305f5.PrimitiveConstructor;
import p305f5.PrimitiveFactory;
import p325h5.ChunkedAesCmacImpl;
import p355k5.AesCmacKey2;
import p355k5.AesCmacKeyFormat;
import p355k5.AesCmacParams;
import p355k5.KeyData;
import p375m5.PrfAesCmac;
import p375m5.PrfMac;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: g5.c, reason: use source file name */
/* JADX INFO: compiled from: AesCmacKeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesCmacKeyManager extends KeyTypeManager<AesCmacKey2> {

    /* JADX INFO: renamed from: d */
    public static final PrimitiveConstructor<AesCmacKey, ChunkedMac> f13431d = PrimitiveConstructor.m14881b(new PrimitiveConstructor.b() { // from class: g5.b
        @Override // p305f5.PrimitiveConstructor.b
        /* JADX INFO: renamed from: a */
        public final Object mo14885a(Key2 key2) {
            return new ChunkedAesCmacImpl((AesCmacKey) key2);
        }
    }, AesCmacKey.class, ChunkedMac.class);

    /* JADX INFO: renamed from: g5.c$a */
    /* JADX INFO: compiled from: AesCmacKeyManager.java */
    public class a extends PrimitiveFactory<Mac, AesCmacKey2> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p305f5.PrimitiveFactory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Mac mo8124a(AesCmacKey2 aesCmacKey2) {
            return new PrfMac(new PrfAesCmac(aesCmacKey2.m19469Z().m13336w()), aesCmacKey2.m19470a0().m19493Y());
        }
    }

    /* JADX INFO: renamed from: g5.c$b */
    /* JADX INFO: compiled from: AesCmacKeyManager.java */
    public class b extends KeyTypeManager.a<AesCmacKeyFormat, AesCmacKey2> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: c */
        public Map<String, KeyTypeManager.a.C7799a<AesCmacKeyFormat>> mo8148c() {
            HashMap map = new HashMap();
            AesCmacKeyFormat aesCmacKeyFormatBuild = AesCmacKeyFormat.m19481a0().m19487y(32).m19488z(AesCmacParams.m19492Z().m19495y(16).build()).build();
            KeyTemplate.b bVar = KeyTemplate.b.TINK;
            map.put("AES_CMAC", new KeyTypeManager.a.C7799a(aesCmacKeyFormatBuild, bVar));
            map.put("AES256_CMAC", new KeyTypeManager.a.C7799a(AesCmacKeyFormat.m19481a0().m19487y(32).m19488z(AesCmacParams.m19492Z().m19495y(16).build()).build(), bVar));
            map.put("AES256_CMAC_RAW", new KeyTypeManager.a.C7799a(AesCmacKeyFormat.m19481a0().m19487y(32).m19488z(AesCmacParams.m19492Z().m19495y(16).build()).build(), KeyTemplate.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AesCmacKey2 mo8126a(AesCmacKeyFormat aesCmacKeyFormat) {
            return AesCmacKey2.m19467c0().m19475A(0).m19476y(ByteString.m13319e(Random4.m21562c(aesCmacKeyFormat.m19484Y()))).m19477z(aesCmacKeyFormat.m19485Z()).build();
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AesCmacKeyFormat mo8127d(ByteString byteString) {
            return AesCmacKeyFormat.m19482b0(byteString, ExtensionRegistryLite.m13692b());
        }

        @Override // p305f5.KeyTypeManager.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo8128e(AesCmacKeyFormat aesCmacKeyFormat) throws GeneralSecurityException {
            AesCmacKeyManager.m15112q(aesCmacKeyFormat.m19485Z());
            AesCmacKeyManager.m15113r(aesCmacKeyFormat.m19484Y());
        }
    }

    public AesCmacKeyManager() {
        super(AesCmacKey2.class, new a(Mac.class));
    }

    /* JADX INFO: renamed from: o */
    public static void m15111o(boolean z9) {
        Registry2.m7660l(new AesCmacKeyManager(), z9);
        AesCmacProtoSerialization.m15133c();
        MutablePrimitiveRegistry.m14861c().m14864d(f13431d);
    }

    /* JADX INFO: renamed from: q */
    public static void m15112q(AesCmacParams aesCmacParams) throws GeneralSecurityException {
        if (aesCmacParams.m19493Y() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (aesCmacParams.m19493Y() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m15113r(int i9) throws GeneralSecurityException {
        if (i9 != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: d */
    public String mo8116d() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: f */
    public KeyTypeManager.a<AesCmacKeyFormat, AesCmacKey2> mo8117f() {
        return new b(AesCmacKeyFormat.class);
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: g */
    public KeyData.c mo8118g() {
        return KeyData.c.SYMMETRIC;
    }

    /* JADX INFO: renamed from: m */
    public int m15114m() {
        return 0;
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AesCmacKey2 mo8119h(ByteString byteString) {
        return AesCmacKey2.m19468d0(byteString, ExtensionRegistryLite.m13692b());
    }

    @Override // p305f5.KeyTypeManager
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo8120j(AesCmacKey2 aesCmacKey2) throws GeneralSecurityException {
        Validators.m21572c(aesCmacKey2.m19471b0(), m15114m());
        m15113r(aesCmacKey2.m19469Z().size());
        m15112q(aesCmacKey2.m19470a0());
    }
}
