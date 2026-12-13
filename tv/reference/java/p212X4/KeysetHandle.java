package p212X4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import p305f5.MutableSerializationRegistry;
import p305f5.ProtoKeySerialization;
import p305f5.TinkBugException;
import p335i5.MonitoringAnnotations;
import p355k5.EncryptedKeyset;
import p355k5.KeyStatusType;
import p355k5.Keyset;
import p355k5.KeysetInfo;
import p355k5.OutputPrefixType;

/* JADX INFO: renamed from: X4.n, reason: use source file name */
/* JADX INFO: compiled from: KeysetHandle.java */
/* JADX INFO: loaded from: classes2.dex */
public final class KeysetHandle {

    /* JADX INFO: renamed from: a */
    public final Keyset f6305a;

    /* JADX INFO: renamed from: b */
    public final List<b> f6306b;

    /* JADX INFO: renamed from: c */
    public final MonitoringAnnotations f6307c = MonitoringAnnotations.f13918b;

    /* JADX INFO: renamed from: X4.n$a */
    /* JADX INFO: compiled from: KeysetHandle.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6308a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            f6308a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6308a[KeyStatusType.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6308a[KeyStatusType.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: X4.n$b */
    /* JADX INFO: compiled from: KeysetHandle.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Key2 f6309a;

        /* JADX INFO: renamed from: b */
        public final KeyStatus f6310b;

        /* JADX INFO: renamed from: c */
        public final int f6311c;

        /* JADX INFO: renamed from: d */
        public final boolean f6312d;

        public /* synthetic */ b(Key2 key2, KeyStatus keyStatus, int i9, boolean z9, a aVar) {
            this(key2, keyStatus, i9, z9);
        }

        /* JADX INFO: renamed from: a */
        public Key2 m7604a() {
            return this.f6309a;
        }

        public b(Key2 key2, KeyStatus keyStatus, int i9, boolean z9) {
            this.f6309a = key2;
            this.f6310b = keyStatus;
            this.f6311c = i9;
            this.f6312d = z9;
        }
    }

    public KeysetHandle(Keyset keyset, List<b> list) {
        this.f6305a = keyset;
        this.f6306b = list;
    }

    /* JADX INFO: renamed from: a */
    public static void m7585a(EncryptedKeyset encryptedKeyset) throws GeneralSecurityException {
        if (encryptedKeyset == null || encryptedKeyset.m19749Y().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7586b(Keyset keyset) throws GeneralSecurityException {
        if (keyset == null || keyset.m19361b0() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX INFO: renamed from: c */
    public static Keyset m7587c(EncryptedKeyset encryptedKeyset, Aead aead, byte[] bArr) throws GeneralSecurityException {
        try {
            Keyset keysetM19357h0 = Keyset.m19357h0(aead.mo7550b(encryptedKeyset.m19749Y().m13336w(), bArr), ExtensionRegistryLite.m13692b());
            m7586b(keysetM19357h0);
            return keysetM19357h0;
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* JADX INFO: renamed from: d */
    public static EncryptedKeyset m7588d(Keyset keyset, Aead aead, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrMo7549a = aead.mo7549a(keyset.mo13085h(), bArr);
        try {
            if (Keyset.m19357h0(aead.mo7550b(bArrMo7549a, bArr), ExtensionRegistryLite.m13692b()).equals(keyset)) {
                return EncryptedKeyset.m19747Z().m19752y(ByteString.m13319e(bArrMo7549a)).m19753z(Util2.m7546b(keyset)).build();
            }
            throw new GeneralSecurityException("cannot encrypt keyset");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* JADX INFO: renamed from: e */
    public static final KeysetHandle m7589e(Keyset keyset) throws GeneralSecurityException {
        m7586b(keyset);
        return new KeysetHandle(keyset, m7590f(keyset));
    }

    /* JADX INFO: renamed from: f */
    public static List<b> m7590f(Keyset keyset) {
        ArrayList arrayList = new ArrayList(keyset.m19361b0());
        for (Keyset.c cVar : keyset.m19362c0()) {
            int iM19378b0 = cVar.m19378b0();
            try {
                arrayList.add(new b(MutableSerializationRegistry.m14867a().m14870d(m7595q(cVar), InsecureSecretKeyAccess.m7558a()), m7592m(cVar.m19380d0()), iM19378b0, iM19378b0 == keyset.m19363d0(), null));
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public static <B> B m7591j(Keyset.c cVar, Class<B> cls) throws GeneralSecurityException {
        try {
            return (B) Registry2.m7655g(cVar.m19377a0(), cls);
        } catch (GeneralSecurityException e9) {
            if (e9.getMessage().contains("No key manager found for key type ") || e9.getMessage().contains(" not supported by key manager of type ")) {
                return null;
            }
            throw e9;
        }
    }

    /* JADX INFO: renamed from: m */
    public static KeyStatus m7592m(KeyStatusType keyStatusType) throws GeneralSecurityException {
        int i9 = a.f6308a[keyStatusType.ordinal()];
        if (i9 == 1) {
            return KeyStatus.f6298b;
        }
        if (i9 == 2) {
            return KeyStatus.f6299c;
        }
        if (i9 == 3) {
            return KeyStatus.f6300d;
        }
        throw new GeneralSecurityException("Unknown key status");
    }

    /* JADX INFO: renamed from: n */
    public static final KeysetHandle m7593n(KeysetReader keysetReader, Aead aead) {
        return m7594o(keysetReader, aead, new byte[0]);
    }

    /* JADX INFO: renamed from: o */
    public static final KeysetHandle m7594o(KeysetReader keysetReader, Aead aead, byte[] bArr) throws GeneralSecurityException {
        EncryptedKeyset encryptedKeysetMo7552a = keysetReader.mo7552a();
        m7585a(encryptedKeysetMo7552a);
        return m7589e(m7587c(encryptedKeysetMo7552a, aead, bArr));
    }

    /* JADX INFO: renamed from: q */
    public static ProtoKeySerialization m7595q(Keyset.c cVar) {
        try {
            return ProtoKeySerialization.m14897b(cVar.m19377a0().m19326b0(), cVar.m19377a0().m19327c0(), cVar.m19377a0().m19325a0(), cVar.m19379c0(), cVar.m19379c0() == OutputPrefixType.RAW ? null : Integer.valueOf(cVar.m19378b0()));
        } catch (GeneralSecurityException e9) {
            throw new TinkBugException("Creating a protokey serialization failed", e9);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final <B> B m7596g(Key2 key2, Class<B> cls) {
        try {
            return (B) Registry2.m7651c(key2, cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public Keyset m7597h() {
        return this.f6305a;
    }

    /* JADX INFO: renamed from: i */
    public KeysetInfo m7598i() {
        return Util2.m7546b(this.f6305a);
    }

    /* JADX INFO: renamed from: k */
    public <P> P m7599k(Class<P> cls) throws GeneralSecurityException {
        Class<?> clsM7652d = Registry2.m7652d(cls);
        if (clsM7652d != null) {
            return (P) m7600l(cls, clsM7652d);
        }
        throw new GeneralSecurityException("No wrapper found for " + cls.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final <B, P> P m7600l(Class<P> cls, Class<B> cls2) throws GeneralSecurityException {
        Util2.m7548d(this.f6305a);
        PrimitiveSet.b bVarM7624j = PrimitiveSet.m7624j(cls2);
        bVarM7624j.m7636e(this.f6307c);
        for (int i9 = 0; i9 < m7601p(); i9++) {
            Keyset.c cVarM19360a0 = this.f6305a.m19360a0(i9);
            if (cVarM19360a0.m19380d0().equals(KeyStatusType.ENABLED)) {
                Object objM7591j = m7591j(cVarM19360a0, cls2);
                Object objM7596g = this.f6306b.get(i9) != null ? m7596g(this.f6306b.get(i9).m7604a(), cls2) : null;
                if (cVarM19360a0.m19378b0() == this.f6305a.m19363d0()) {
                    bVarM7624j.m7633b(objM7596g, objM7591j, cVarM19360a0);
                } else {
                    bVarM7624j.m7632a(objM7596g, objM7591j, cVarM19360a0);
                }
            }
        }
        return (P) Registry2.m7663o(bVarM7624j.m7635d(), cls);
    }

    /* JADX INFO: renamed from: p */
    public int m7601p() {
        return this.f6305a.m19361b0();
    }

    /* JADX INFO: renamed from: r */
    public void m7602r(KeysetWriter keysetWriter, Aead aead) {
        m7603s(keysetWriter, aead, new byte[0]);
    }

    /* JADX INFO: renamed from: s */
    public void m7603s(KeysetWriter keysetWriter, Aead aead, byte[] bArr) {
        keysetWriter.mo7616b(m7588d(this.f6305a, aead, bArr));
    }

    public String toString() {
        return m7598i().toString();
    }
}
