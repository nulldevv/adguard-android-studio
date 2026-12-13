package p365l5;

import p212X4.PrimitiveSet;
import p212X4.PrimitiveWrapper;
import p212X4.Registry2;
import p212X4.StreamingAead;

/* JADX INFO: renamed from: l5.g, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public class StreamingAeadWrapper implements PrimitiveWrapper<StreamingAead, StreamingAead> {

    /* JADX INFO: renamed from: a */
    public static final StreamingAeadWrapper f17555a = new StreamingAeadWrapper();

    /* JADX INFO: renamed from: d */
    public static void m20031d() {
        Registry2.m7662n(f17555a);
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: a */
    public Class<StreamingAead> mo7646a() {
        return StreamingAead.class;
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: c */
    public Class<StreamingAead> mo7648c() {
        return StreamingAead.class;
    }

    @Override // p212X4.PrimitiveWrapper
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public StreamingAead mo7647b(PrimitiveSet<StreamingAead> primitiveSet) {
        return new StreamingAeadHelper(primitiveSet);
    }
}
