package p315g5;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import p212X4.PrimitiveSet;
import p212X4.PrimitiveWrapper;
import p212X4.Registry2;

/* JADX INFO: renamed from: g5.h, reason: use source file name */
/* JADX INFO: compiled from: ChunkedMacWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public class ChunkedMacWrapper implements PrimitiveWrapper<ChunkedMac, ChunkedMac> {

    /* JADX INFO: renamed from: a */
    public static final ChunkedMacWrapper f13450a = new ChunkedMacWrapper();

    /* JADX INFO: renamed from: g5.h$b */
    /* JADX INFO: compiled from: ChunkedMacWrapper.java */
    public static class b implements ChunkedMac {

        /* JADX INFO: renamed from: a */
        public final PrimitiveSet<ChunkedMac> f13451a;

        public b(PrimitiveSet<ChunkedMac> primitiveSet) {
            this.f13451a = primitiveSet;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m15136d() {
        Registry2.m7662n(f13450a);
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<ChunkedMac> mo7646a() {
        return ChunkedMac.class;
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<ChunkedMac> mo7648c() {
        return ChunkedMac.class;
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ChunkedMac mo7647b(PrimitiveSet<ChunkedMac> primitiveSet) throws GeneralSecurityException {
        if (primitiveSet == null) {
            throw new GeneralSecurityException("primitive set must be non-null");
        }
        if (primitiveSet.m7627e() == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator<List<PrimitiveSet.c<ChunkedMac>>> it = primitiveSet.m7625c().iterator();
        while (it.hasNext()) {
            Iterator<PrimitiveSet.c<ChunkedMac>> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().m7637a();
            }
        }
        return new b(primitiveSet);
    }
}
