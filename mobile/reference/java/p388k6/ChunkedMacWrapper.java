package p388k6;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import p282b6.PrimitiveSet;
import p282b6.PrimitiveWrapper;
import p282b6.Registry2;

/* JADX INFO: renamed from: k6.h, reason: use source file name */
/* JADX INFO: compiled from: ChunkedMacWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class ChunkedMacWrapper implements PrimitiveWrapper<ChunkedMac, ChunkedMac> {

    /* JADX INFO: renamed from: a */
    public static final ChunkedMacWrapper f36511a = new ChunkedMacWrapper();

    /* JADX INFO: renamed from: k6.h$b */
    /* JADX INFO: compiled from: ChunkedMacWrapper.java */
    public static class b implements ChunkedMac {

        /* JADX INFO: renamed from: a */
        public final PrimitiveSet<ChunkedMac> f36512a;

        public b(PrimitiveSet<ChunkedMac> primitiveSet) {
            this.f36512a = primitiveSet;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m33802d() {
        Registry2.m15670n(f36511a);
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<ChunkedMac> mo15654a() {
        return ChunkedMac.class;
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<ChunkedMac> mo15656c() {
        return ChunkedMac.class;
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ChunkedMac mo15655b(PrimitiveSet<ChunkedMac> primitiveSet) throws GeneralSecurityException {
        if (primitiveSet == null) {
            throw new GeneralSecurityException("primitive set must be non-null");
        }
        if (primitiveSet.m15635e() == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator<List<PrimitiveSet.c<ChunkedMac>>> it = primitiveSet.m15633c().iterator();
        while (it.hasNext()) {
            Iterator<PrimitiveSet.c<ChunkedMac>> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().m15645a();
            }
        }
        return new b(primitiveSet);
    }
}
