package p377j6;

import com.google.crypto.tink.shaded.protobuf.MessageLite;

/* JADX INFO: renamed from: j6.m, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PrimitiveFactory<PrimitiveT, KeyProtoT extends MessageLite> {

    /* JADX INFO: renamed from: a */
    public final Class<PrimitiveT> f36072a;

    public PrimitiveFactory(Class<PrimitiveT> cls) {
        this.f36072a = cls;
    }

    /* JADX INFO: renamed from: a */
    public abstract PrimitiveT mo16220a(KeyProtoT keyprotot);

    /* JADX INFO: renamed from: b */
    public final Class<PrimitiveT> m33116b() {
        return this.f36072a;
    }
}
