package p282b6;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.Nullable;
import p377j6.MutableSerializationRegistry;
import p377j6.ProtoKeySerialization;
import p410m6.MonitoringAnnotations;
import p432o6.KeyStatusType;
import p432o6.Keyset;
import p432o6.OutputPrefixType;
import p454q6.Hex;

/* JADX INFO: renamed from: b6.v, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveSet.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PrimitiveSet<P> {

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap<d, List<c<P>>> f14288a;

    /* JADX INFO: renamed from: b */
    public c<P> f14289b;

    /* JADX INFO: renamed from: c */
    public final Class<P> f14290c;

    /* JADX INFO: renamed from: d */
    public final MonitoringAnnotations f14291d;

    /* JADX INFO: renamed from: e */
    public final boolean f14292e;

    /* JADX INFO: renamed from: b6.v$b */
    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static class b<P> {

        /* JADX INFO: renamed from: a */
        public final Class<P> f14293a;

        /* JADX INFO: renamed from: b */
        public ConcurrentMap<d, List<c<P>>> f14294b;

        /* JADX INFO: renamed from: c */
        public c<P> f14295c;

        /* JADX INFO: renamed from: d */
        public MonitoringAnnotations f14296d;

        /* JADX INFO: renamed from: a */
        public b<P> m15640a(@Nullable P p10, @Nullable P p11, Keyset.c cVar) {
            return m15642c(p10, p11, cVar, false);
        }

        /* JADX INFO: renamed from: b */
        public b<P> m15641b(@Nullable P p10, @Nullable P p11, Keyset.c cVar) {
            return m15642c(p10, p11, cVar, true);
        }

        /* JADX INFO: renamed from: c */
        public final b<P> m15642c(@Nullable P p10, @Nullable P p11, Keyset.c cVar, boolean z9) throws GeneralSecurityException {
            if (this.f14294b == null) {
                throw new IllegalStateException("addPrimitive cannot be called after build");
            }
            if (p10 == null && p11 == null) {
                throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
            }
            if (cVar.m36414d0() != KeyStatusType.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            c<P> cVarM15631b = PrimitiveSet.m15631b(p10, p11, cVar, this.f14294b);
            if (z9) {
                if (this.f14295c != null) {
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
                this.f14295c = cVarM15631b;
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public PrimitiveSet<P> m15643d() {
            ConcurrentMap<d, List<c<P>>> concurrentMap = this.f14294b;
            if (concurrentMap == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            PrimitiveSet<P> primitiveSet = new PrimitiveSet<>(concurrentMap, this.f14295c, this.f14296d, this.f14293a);
            this.f14294b = null;
            return primitiveSet;
        }

        /* JADX INFO: renamed from: e */
        public b<P> m15644e(MonitoringAnnotations monitoringAnnotations) {
            if (this.f14294b == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.f14296d = monitoringAnnotations;
            return this;
        }

        public b(Class<P> cls) {
            this.f14294b = new ConcurrentHashMap();
            this.f14293a = cls;
            this.f14296d = MonitoringAnnotations.f37421b;
        }
    }

    /* JADX INFO: renamed from: b6.v$c */
    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static final class c<P> {

        /* JADX INFO: renamed from: a */
        @Nullable
        public final P f14297a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final P f14298b;

        /* JADX INFO: renamed from: c */
        public final byte[] f14299c;

        /* JADX INFO: renamed from: d */
        public final KeyStatusType f14300d;

        /* JADX INFO: renamed from: e */
        public final OutputPrefixType f14301e;

        /* JADX INFO: renamed from: f */
        public final int f14302f;

        /* JADX INFO: renamed from: g */
        public final String f14303g;

        /* JADX INFO: renamed from: h */
        public final Key2 f14304h;

        public c(@Nullable P p10, @Nullable P p11, byte[] bArr, KeyStatusType keyStatusType, OutputPrefixType outputPrefixType, int i10, String str, Key2 key2) {
            this.f14297a = p10;
            this.f14298b = p11;
            this.f14299c = Arrays.copyOf(bArr, bArr.length);
            this.f14300d = keyStatusType;
            this.f14301e = outputPrefixType;
            this.f14302f = i10;
            this.f14303g = str;
            this.f14304h = key2;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public P m15645a() {
            return this.f14297a;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final byte[] m15646b() {
            byte[] bArr = this.f14299c;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }

        /* JADX INFO: renamed from: c */
        public Key2 m15647c() {
            return this.f14304h;
        }

        /* JADX INFO: renamed from: d */
        public int m15648d() {
            return this.f14302f;
        }

        /* JADX INFO: renamed from: e */
        public String m15649e() {
            return this.f14303g;
        }

        /* JADX INFO: renamed from: f */
        public OutputPrefixType m15650f() {
            return this.f14301e;
        }

        @Nullable
        /* JADX INFO: renamed from: g */
        public P m15651g() {
            return this.f14298b;
        }

        /* JADX INFO: renamed from: h */
        public KeyStatusType m15652h() {
            return this.f14300d;
        }
    }

    /* JADX INFO: renamed from: b6.v$d */
    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static class d implements Comparable<d> {

        /* JADX INFO: renamed from: e */
        public final byte[] f14305e;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            byte[] bArr = this.f14305e;
            int length = bArr.length;
            byte[] bArr2 = dVar.f14305e;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i10 = 0;
            while (true) {
                byte[] bArr3 = this.f14305e;
                if (i10 >= bArr3.length) {
                    return 0;
                }
                byte b10 = bArr3[i10];
                byte b11 = dVar.f14305e[i10];
                if (b10 != b11) {
                    return b10 - b11;
                }
                i10++;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return Arrays.equals(this.f14305e, ((d) obj).f14305e);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f14305e);
        }

        public String toString() {
            return Hex.m37558b(this.f14305e);
        }

        public d(byte[] bArr) {
            this.f14305e = Arrays.copyOf(bArr, bArr.length);
        }
    }

    /* JADX INFO: renamed from: b */
    public static <P> c<P> m15631b(@Nullable P p10, @Nullable P p11, Keyset.c cVar, ConcurrentMap<d, List<c<P>>> concurrentMap) {
        Integer numValueOf = Integer.valueOf(cVar.m36412b0());
        if (cVar.m36413c0() == OutputPrefixType.RAW) {
            numValueOf = null;
        }
        c<P> cVar2 = new c<>(p10, p11, CryptoFormat.m15563a(cVar), cVar.m36414d0(), cVar.m36413c0(), cVar.m36412b0(), cVar.m36411a0().m36360b0(), MutableSerializationRegistry.m33097a().m33100d(ProtoKeySerialization.m33127b(cVar.m36411a0().m36360b0(), cVar.m36411a0().m36361c0(), cVar.m36411a0().m36359a0(), cVar.m36413c0(), numValueOf), InsecureSecretKeyAccess.m15566a()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar2);
        d dVar = new d(cVar2.m15646b());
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
    public static <P> b<P> m15632j(Class<P> cls) {
        return new b<>(cls);
    }

    /* JADX INFO: renamed from: c */
    public Collection<List<c<P>>> m15633c() {
        return this.f14288a.values();
    }

    /* JADX INFO: renamed from: d */
    public MonitoringAnnotations m15634d() {
        return this.f14291d;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public c<P> m15635e() {
        return this.f14289b;
    }

    /* JADX INFO: renamed from: f */
    public List<c<P>> m15636f(byte[] bArr) {
        List<c<P>> list = this.f14288a.get(new d(bArr));
        return list != null ? list : Collections.emptyList();
    }

    /* JADX INFO: renamed from: g */
    public Class<P> m15637g() {
        return this.f14290c;
    }

    /* JADX INFO: renamed from: h */
    public List<c<P>> m15638h() {
        return m15636f(CryptoFormat.f14263a);
    }

    /* JADX INFO: renamed from: i */
    public boolean m15639i() {
        return !this.f14291d.m35116b().isEmpty();
    }

    public PrimitiveSet(ConcurrentMap<d, List<c<P>>> concurrentMap, c<P> cVar, MonitoringAnnotations monitoringAnnotations, Class<P> cls) {
        this.f14288a = concurrentMap;
        this.f14289b = cVar;
        this.f14290c = cls;
        this.f14291d = monitoringAnnotations;
        this.f14292e = false;
    }
}
