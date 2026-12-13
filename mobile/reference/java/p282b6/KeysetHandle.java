package p282b6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import p377j6.MutableSerializationRegistry;
import p377j6.ProtoKeySerialization;
import p377j6.TinkBugException;
import p410m6.MonitoringAnnotations;
import p432o6.EncryptedKeyset;
import p432o6.KeyStatusType;
import p432o6.Keyset;
import p432o6.KeysetInfo;
import p432o6.OutputPrefixType;

/* JADX INFO: renamed from: b6.n, reason: use source file name */
/* JADX INFO: compiled from: KeysetHandle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KeysetHandle {

    /* JADX INFO: renamed from: a */
    public final Keyset f14278a;

    /* JADX INFO: renamed from: b */
    public final List<b> f14279b;

    /* JADX INFO: renamed from: c */
    public final MonitoringAnnotations f14280c = MonitoringAnnotations.f37421b;

    /* JADX INFO: renamed from: b6.n$a */
    /* JADX INFO: compiled from: KeysetHandle.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14281a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            f14281a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14281a[KeyStatusType.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14281a[KeyStatusType.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: b6.n$b */
    /* JADX INFO: compiled from: KeysetHandle.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Key2 f14282a;

        /* JADX INFO: renamed from: b */
        public final KeyStatus f14283b;

        /* JADX INFO: renamed from: c */
        public final int f14284c;

        /* JADX INFO: renamed from: d */
        public final boolean f14285d;

        public /* synthetic */ b(Key2 key2, KeyStatus keyStatus, int i10, boolean z9, a aVar) {
            this(key2, keyStatus, i10, z9);
        }

        /* JADX INFO: renamed from: a */
        public Key2 m15612a() {
            return this.f14282a;
        }

        public b(Key2 key2, KeyStatus keyStatus, int i10, boolean z9) {
            this.f14282a = key2;
            this.f14283b = keyStatus;
            this.f14284c = i10;
            this.f14285d = z9;
        }
    }

    public KeysetHandle(Keyset keyset, List<b> list) {
        this.f14278a = keyset;
        this.f14279b = list;
    }

    /* JADX INFO: renamed from: a */
    public static void m15593a(EncryptedKeyset encryptedKeyset) throws GeneralSecurityException {
        if (encryptedKeyset == null || encryptedKeyset.m36783Y().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m15594b(Keyset keyset) throws GeneralSecurityException {
        if (keyset == null || keyset.m36395b0() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX INFO: renamed from: c */
    public static Keyset m15595c(EncryptedKeyset encryptedKeyset, Aead aead, byte[] bArr) throws GeneralSecurityException {
        try {
            Keyset keysetM36391h0 = Keyset.m36391h0(aead.mo15558b(encryptedKeyset.m36783Y().m25315w(), bArr), ExtensionRegistryLite.m25671b());
            m15594b(keysetM36391h0);
            return keysetM36391h0;
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* JADX INFO: renamed from: d */
    public static EncryptedKeyset m15596d(Keyset keyset, Aead aead, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrMo15557a = aead.mo15557a(keyset.mo25064h(), bArr);
        try {
            if (Keyset.m36391h0(aead.mo15558b(bArrMo15557a, bArr), ExtensionRegistryLite.m25671b()).equals(keyset)) {
                return EncryptedKeyset.m36781Z().m36786y(ByteString3.m25298e(bArrMo15557a)).m36787z(Util3.m15554b(keyset)).build();
            }
            throw new GeneralSecurityException("cannot encrypt keyset");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* JADX INFO: renamed from: e */
    public static final KeysetHandle m15597e(Keyset keyset) throws GeneralSecurityException {
        m15594b(keyset);
        return new KeysetHandle(keyset, m15598f(keyset));
    }

    /* JADX INFO: renamed from: f */
    public static List<b> m15598f(Keyset keyset) {
        ArrayList arrayList = new ArrayList(keyset.m36395b0());
        for (Keyset.c cVar : keyset.m36396c0()) {
            int iM36412b0 = cVar.m36412b0();
            try {
                arrayList.add(new b(MutableSerializationRegistry.m33097a().m33100d(m15603q(cVar), InsecureSecretKeyAccess.m15566a()), m15600m(cVar.m36414d0()), iM36412b0, iM36412b0 == keyset.m36397d0(), null));
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public static <B> B m15599j(Keyset.c cVar, Class<B> cls) throws GeneralSecurityException {
        try {
            return (B) Registry2.m15663g(cVar.m36411a0(), cls);
        } catch (GeneralSecurityException e10) {
            if (e10.getMessage().contains("No key manager found for key type ") || e10.getMessage().contains(" not supported by key manager of type ")) {
                return null;
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: m */
    public static KeyStatus m15600m(KeyStatusType keyStatusType) throws GeneralSecurityException {
        int i10 = a.f14281a[keyStatusType.ordinal()];
        if (i10 == 1) {
            return KeyStatus.f14271b;
        }
        if (i10 == 2) {
            return KeyStatus.f14272c;
        }
        if (i10 == 3) {
            return KeyStatus.f14273d;
        }
        throw new GeneralSecurityException("Unknown key status");
    }

    /* JADX INFO: renamed from: n */
    public static final KeysetHandle m15601n(KeysetReader keysetReader, Aead aead) {
        return m15602o(keysetReader, aead, new byte[0]);
    }

    /* JADX INFO: renamed from: o */
    public static final KeysetHandle m15602o(KeysetReader keysetReader, Aead aead, byte[] bArr) throws GeneralSecurityException {
        EncryptedKeyset encryptedKeysetMo15560a = keysetReader.mo15560a();
        m15593a(encryptedKeysetMo15560a);
        return m15597e(m15595c(encryptedKeysetMo15560a, aead, bArr));
    }

    /* JADX INFO: renamed from: q */
    public static ProtoKeySerialization m15603q(Keyset.c cVar) {
        try {
            return ProtoKeySerialization.m33127b(cVar.m36411a0().m36360b0(), cVar.m36411a0().m36361c0(), cVar.m36411a0().m36359a0(), cVar.m36413c0(), cVar.m36413c0() == OutputPrefixType.RAW ? null : Integer.valueOf(cVar.m36412b0()));
        } catch (GeneralSecurityException e10) {
            throw new TinkBugException("Creating a protokey serialization failed", e10);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final <B> B m15604g(Key2 key2, Class<B> cls) {
        try {
            return (B) Registry2.m15659c(key2, cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public Keyset m15605h() {
        return this.f14278a;
    }

    /* JADX INFO: renamed from: i */
    public KeysetInfo m15606i() {
        return Util3.m15554b(this.f14278a);
    }

    /* JADX INFO: renamed from: k */
    public <P> P m15607k(Class<P> cls) throws GeneralSecurityException {
        Class<?> clsM15660d = Registry2.m15660d(cls);
        if (clsM15660d != null) {
            return (P) m15608l(cls, clsM15660d);
        }
        throw new GeneralSecurityException("No wrapper found for " + cls.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final <B, P> P m15608l(Class<P> cls, Class<B> cls2) throws GeneralSecurityException {
        Util3.m15556d(this.f14278a);
        PrimitiveSet.b bVarM15632j = PrimitiveSet.m15632j(cls2);
        bVarM15632j.m15644e(this.f14280c);
        for (int i10 = 0; i10 < m15609p(); i10++) {
            Keyset.c cVarM36394a0 = this.f14278a.m36394a0(i10);
            if (cVarM36394a0.m36414d0().equals(KeyStatusType.ENABLED)) {
                Object objM15599j = m15599j(cVarM36394a0, cls2);
                Object objM15604g = this.f14279b.get(i10) != null ? m15604g(this.f14279b.get(i10).m15612a(), cls2) : null;
                if (cVarM36394a0.m36412b0() == this.f14278a.m36397d0()) {
                    bVarM15632j.m15641b(objM15604g, objM15599j, cVarM36394a0);
                } else {
                    bVarM15632j.m15640a(objM15604g, objM15599j, cVarM36394a0);
                }
            }
        }
        return (P) Registry2.m15671o(bVarM15632j.m15643d(), cls);
    }

    /* JADX INFO: renamed from: p */
    public int m15609p() {
        return this.f14278a.m36395b0();
    }

    /* JADX INFO: renamed from: r */
    public void m15610r(KeysetWriter keysetWriter, Aead aead) {
        m15611s(keysetWriter, aead, new byte[0]);
    }

    /* JADX INFO: renamed from: s */
    public void m15611s(KeysetWriter keysetWriter, Aead aead, byte[] bArr) {
        keysetWriter.mo15623a(m15596d(this.f14278a, aead, bArr));
    }

    public String toString() {
        return m15606i().toString();
    }
}
