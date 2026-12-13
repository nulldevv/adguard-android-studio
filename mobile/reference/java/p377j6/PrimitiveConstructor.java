package p377j6;

import p282b6.Key2;

/* JADX INFO: renamed from: j6.l, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveConstructor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PrimitiveConstructor<KeyT extends Key2, PrimitiveT> {

    /* JADX INFO: renamed from: a */
    public final Class<KeyT> f36069a;

    /* JADX INFO: renamed from: b */
    public final Class<PrimitiveT> f36070b;

    /* JADX INFO: renamed from: j6.l$a */
    /* JADX INFO: compiled from: PrimitiveConstructor.java */
    public class a extends PrimitiveConstructor<KeyT, PrimitiveT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f36071c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f36071c = bVar;
        }

        @Override // p377j6.PrimitiveConstructor
        /* JADX INFO: renamed from: a */
        public PrimitiveT mo33112a(KeyT keyt) {
            return (PrimitiveT) this.f36071c.mo33115a(keyt);
        }
    }

    /* JADX INFO: renamed from: j6.l$b */
    /* JADX INFO: compiled from: PrimitiveConstructor.java */
    public interface b<KeyT extends Key2, PrimitiveT> {
        /* JADX INFO: renamed from: a */
        PrimitiveT mo33115a(KeyT keyt);
    }

    public /* synthetic */ PrimitiveConstructor(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* JADX INFO: renamed from: b */
    public static <KeyT extends Key2, PrimitiveT> PrimitiveConstructor<KeyT, PrimitiveT> m33111b(b<KeyT, PrimitiveT> bVar, Class<KeyT> cls, Class<PrimitiveT> cls2) {
        return new a(cls, cls2, bVar);
    }

    /* JADX INFO: renamed from: a */
    public abstract PrimitiveT mo33112a(KeyT keyt);

    /* JADX INFO: renamed from: c */
    public Class<KeyT> m33113c() {
        return this.f36069a;
    }

    /* JADX INFO: renamed from: d */
    public Class<PrimitiveT> m33114d() {
        return this.f36070b;
    }

    public PrimitiveConstructor(Class<KeyT> cls, Class<PrimitiveT> cls2) {
        this.f36069a = cls;
        this.f36070b = cls2;
    }
}
