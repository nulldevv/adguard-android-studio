package p212X4;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.Nullable;
import p305f5.MutableSerializationRegistry;
import p305f5.ProtoKeySerialization;
import p335i5.MonitoringAnnotations;
import p355k5.KeyStatusType;
import p355k5.Keyset;
import p355k5.OutputPrefixType;
import p375m5.Hex;

/* JADX INFO: renamed from: X4.v, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveSet.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PrimitiveSet<P> {

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap<d, List<c<P>>> f6315a;

    /* JADX INFO: renamed from: b */
    public c<P> f6316b;

    /* JADX INFO: renamed from: c */
    public final Class<P> f6317c;

    /* JADX INFO: renamed from: d */
    public final MonitoringAnnotations f6318d;

    /* JADX INFO: renamed from: e */
    public final boolean f6319e;

    /* JADX INFO: renamed from: X4.v$b */
    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static class b<P> {

        /* JADX INFO: renamed from: a */
        public final Class<P> f6320a;

        /* JADX INFO: renamed from: b */
        public ConcurrentMap<d, List<c<P>>> f6321b;

        /* JADX INFO: renamed from: c */
        public c<P> f6322c;

        /* JADX INFO: renamed from: d */
        public MonitoringAnnotations f6323d;

        /* JADX INFO: renamed from: a */
        public b<P> m7632a(@Nullable P p9, @Nullable P p10, Keyset.c cVar) {
            return m7634c(p9, p10, cVar, false);
        }

        /* JADX INFO: renamed from: b */
        public b<P> m7633b(@Nullable P p9, @Nullable P p10, Keyset.c cVar) {
            return m7634c(p9, p10, cVar, true);
        }

        /* JADX INFO: renamed from: c */
        public final b<P> m7634c(@Nullable P p9, @Nullable P p10, Keyset.c cVar, boolean z9) throws GeneralSecurityException {
            if (this.f6321b == null) {
                throw new IllegalStateException("addPrimitive cannot be called after build");
            }
            if (p9 == null && p10 == null) {
                throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
            }
            if (cVar.m19380d0() != KeyStatusType.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            c<P> cVarM7623b = PrimitiveSet.m7623b(p9, p10, cVar, this.f6321b);
            if (z9) {
                if (this.f6322c != null) {
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
                this.f6322c = cVarM7623b;
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public PrimitiveSet<P> m7635d() {
            ConcurrentMap<d, List<c<P>>> concurrentMap = this.f6321b;
            if (concurrentMap == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            PrimitiveSet<P> primitiveSet = new PrimitiveSet<>(concurrentMap, this.f6322c, this.f6323d, this.f6320a);
            this.f6321b = null;
            return primitiveSet;
        }

        /* JADX INFO: renamed from: e */
        public b<P> m7636e(MonitoringAnnotations monitoringAnnotations) {
            if (this.f6321b == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.f6323d = monitoringAnnotations;
            return this;
        }

        public b(Class<P> cls) {
            this.f6321b = new ConcurrentHashMap();
            this.f6320a = cls;
            this.f6323d = MonitoringAnnotations.f13918b;
        }
    }

    /* JADX INFO: renamed from: X4.v$c */
    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static final class c<P> {

        /* JADX INFO: renamed from: a */
        @Nullable
        public final P f6324a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final P f6325b;

        /* JADX INFO: renamed from: c */
        public final byte[] f6326c;

        /* JADX INFO: renamed from: d */
        public final KeyStatusType f6327d;

        /* JADX INFO: renamed from: e */
        public final OutputPrefixType f6328e;

        /* JADX INFO: renamed from: f */
        public final int f6329f;

        /* JADX INFO: renamed from: g */
        public final String f6330g;

        /* JADX INFO: renamed from: h */
        public final Key2 f6331h;

        public c(@Nullable P p9, @Nullable P p10, byte[] bArr, KeyStatusType keyStatusType, OutputPrefixType outputPrefixType, int i9, String str, Key2 key2) {
            this.f6324a = p9;
            this.f6325b = p10;
            this.f6326c = Arrays.copyOf(bArr, bArr.length);
            this.f6327d = keyStatusType;
            this.f6328e = outputPrefixType;
            this.f6329f = i9;
            this.f6330g = str;
            this.f6331h = key2;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public P m7637a() {
            return this.f6324a;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final byte[] m7638b() {
            byte[] bArr = this.f6326c;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }

        /* JADX INFO: renamed from: c */
        public Key2 m7639c() {
            return this.f6331h;
        }

        /* JADX INFO: renamed from: d */
        public int m7640d() {
            return this.f6329f;
        }

        /* JADX INFO: renamed from: e */
        public String m7641e() {
            return this.f6330g;
        }

        /* JADX INFO: renamed from: f */
        public OutputPrefixType m7642f() {
            return this.f6328e;
        }

        @Nullable
        /* JADX INFO: renamed from: g */
        public P m7643g() {
            return this.f6325b;
        }

        /* JADX INFO: renamed from: h */
        public KeyStatusType m7644h() {
            return this.f6327d;
        }
    }

    /* JADX INFO: renamed from: X4.v$d */
    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static class d implements Comparable<d> {

        /* JADX INFO: renamed from: e */
        public final byte[] f6332e;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            byte[] bArr = this.f6332e;
            int length = bArr.length;
            byte[] bArr2 = dVar.f6332e;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i9 = 0;
            while (true) {
                byte[] bArr3 = this.f6332e;
                if (i9 >= bArr3.length) {
                    return 0;
                }
                byte b9 = bArr3[i9];
                byte b10 = dVar.f6332e[i9];
                if (b9 != b10) {
                    return b9 - b10;
                }
                i9++;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return Arrays.equals(this.f6332e, ((d) obj).f6332e);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f6332e);
        }

        public String toString() {
            return Hex.m21553b(this.f6332e);
        }

        public d(byte[] bArr) {
            this.f6332e = Arrays.copyOf(bArr, bArr.length);
        }
    }

    /* JADX INFO: renamed from: b */
    public static <P> c<P> m7623b(@Nullable P p9, @Nullable P p10, Keyset.c cVar, ConcurrentMap<d, List<c<P>>> concurrentMap) {
        Integer numValueOf = Integer.valueOf(cVar.m19378b0());
        if (cVar.m19379c0() == OutputPrefixType.RAW) {
            numValueOf = null;
        }
        c<P> cVar2 = new c<>(p9, p10, CryptoFormat.m7555a(cVar), cVar.m19380d0(), cVar.m19379c0(), cVar.m19378b0(), cVar.m19377a0().m19326b0(), MutableSerializationRegistry.m14867a().m14870d(ProtoKeySerialization.m14897b(cVar.m19377a0().m19326b0(), cVar.m19377a0().m19327c0(), cVar.m19377a0().m19325a0(), cVar.m19379c0(), numValueOf), InsecureSecretKeyAccess.m7558a()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar2);
        d dVar = new d(cVar2.m7638b());
        List<c<P>> listPut = concurrentMap.put(dVar, Collections.unmodifiableList(arrayList));
        if (listPut != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listPut);
            arrayList2.add(cVar2);
            concurrentMap.put(dVar, Collections.unmodifiableList(arrayList2));
        }
        return cVar2;
    }

    /* JADX INFO: renamed from: j */
    public static <P> b<P> m7624j(Class<P> cls) {
        return new b<>(cls);
    }

    /* JADX INFO: renamed from: c */
    public Collection<List<c<P>>> m7625c() {
        return this.f6315a.values();
    }

    /* JADX INFO: renamed from: d */
    public MonitoringAnnotations m7626d() {
        return this.f6318d;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public c<P> m7627e() {
        return this.f6316b;
    }

    /* JADX INFO: renamed from: f */
    public List<c<P>> m7628f(byte[] bArr) {
        List<c<P>> list = this.f6315a.get(new d(bArr));
        return list != null ? list : Collections.emptyList();
    }

    /* JADX INFO: renamed from: g */
    public Class<P> m7629g() {
        return this.f6317c;
    }

    /* JADX INFO: renamed from: h */
    public List<c<P>> m7630h() {
        return m7628f(CryptoFormat.f6290a);
    }

    /* JADX INFO: renamed from: i */
    public boolean m7631i() {
        return !this.f6318d.m15621b().isEmpty();
    }

    public PrimitiveSet(ConcurrentMap<d, List<c<P>>> concurrentMap, c<P> cVar, MonitoringAnnotations monitoringAnnotations, Class<P> cls) {
        this.f6315a = concurrentMap;
        this.f6316b = cVar;
        this.f6317c = cls;
        this.f6318d = monitoringAnnotations;
        this.f6319e = false;
    }
}
