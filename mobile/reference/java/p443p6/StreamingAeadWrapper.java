package p443p6;

import p282b6.PrimitiveSet;
import p282b6.PrimitiveWrapper;
import p282b6.Registry2;
import p282b6.StreamingAead;

/* JADX INFO: renamed from: p6.g, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class StreamingAeadWrapper implements PrimitiveWrapper<StreamingAead, StreamingAead> {

    /* JADX INFO: renamed from: a */
    public static final StreamingAeadWrapper f39147a = new StreamingAeadWrapper();

    /* JADX INFO: renamed from: d */
    public static void m37293d() {
        Registry2.m15670n(f39147a);
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<StreamingAead> mo15654a() {
        return StreamingAead.class;
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<StreamingAead> mo15656c() {
        return StreamingAead.class;
    }

    @Override // p282b6.PrimitiveWrapper
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public StreamingAead mo15655b(PrimitiveSet<StreamingAead> primitiveSet) {
        return new StreamingAeadHelper(primitiveSet);
    }
}
