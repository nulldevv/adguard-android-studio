package p305f5;

import p212X4.Key2;

/* JADX INFO: renamed from: f5.l, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveConstructor.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PrimitiveConstructor<KeyT extends Key2, PrimitiveT> {

    /* JADX INFO: renamed from: a */
    public final Class<KeyT> f13197a;

    /* JADX INFO: renamed from: b */
    public final Class<PrimitiveT> f13198b;

    /* JADX INFO: renamed from: f5.l$a */
    /* JADX INFO: compiled from: PrimitiveConstructor.java */
    public class a extends PrimitiveConstructor<KeyT, PrimitiveT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f13199c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f13199c = bVar;
        }

        @Override // p305f5.PrimitiveConstructor
        /* JADX INFO: renamed from: a */
        public PrimitiveT mo14882a(KeyT keyt) {
            return (PrimitiveT) this.f13199c.mo14885a(keyt);
        }
    }

    /* JADX INFO: renamed from: f5.l$b */
    /* JADX INFO: compiled from: PrimitiveConstructor.java */
    public interface b<KeyT extends Key2, PrimitiveT> {
        /* JADX INFO: renamed from: a */
        PrimitiveT mo14885a(KeyT keyt);
    }

    public /* synthetic */ PrimitiveConstructor(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* JADX INFO: renamed from: b */
    public static <KeyT extends Key2, PrimitiveT> PrimitiveConstructor<KeyT, PrimitiveT> m14881b(b<KeyT, PrimitiveT> bVar, Class<KeyT> cls, Class<PrimitiveT> cls2) {
        return new a(cls, cls2, bVar);
    }

    /* JADX INFO: renamed from: a */
    public abstract PrimitiveT mo14882a(KeyT keyt);

    /* JADX INFO: renamed from: c */
    public Class<KeyT> m14883c() {
        return this.f13197a;
    }

    /* JADX INFO: renamed from: d */
    public Class<PrimitiveT> m14884d() {
        return this.f13198b;
    }

    public PrimitiveConstructor(Class<KeyT> cls, Class<PrimitiveT> cls2) {
        this.f13197a = cls;
        this.f13198b = cls2;
    }
}
