package p305f5;

import com.google.crypto.tink.shaded.protobuf.MessageLite;

/* JADX INFO: renamed from: f5.m, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PrimitiveFactory<PrimitiveT, KeyProtoT extends MessageLite> {

    /* JADX INFO: renamed from: a */
    public final Class<PrimitiveT> f13200a;

    public PrimitiveFactory(Class<PrimitiveT> cls) {
        this.f13200a = cls;
    }

    /* JADX INFO: renamed from: a */
    public abstract PrimitiveT mo8124a(KeyProtoT keyprotot);

    /* JADX INFO: renamed from: b */
    public final Class<PrimitiveT> m14886b() {
        return this.f13200a;
    }
}
