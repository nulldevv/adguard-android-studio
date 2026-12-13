package p305f5;

import java.util.concurrent.atomic.AtomicReference;
import p212X4.Key2;
import p212X4.PrimitiveSet;
import p212X4.PrimitiveWrapper;

/* JADX INFO: renamed from: f5.h, reason: use source file name */
/* JADX INFO: compiled from: MutablePrimitiveRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MutablePrimitiveRegistry {

    /* JADX INFO: renamed from: b */
    public static MutablePrimitiveRegistry f13187b = new MutablePrimitiveRegistry();

    /* JADX INFO: renamed from: a */
    public final AtomicReference<PrimitiveRegistry> f13188a = new AtomicReference<>(new PrimitiveRegistry.b().m14894c());

    /* JADX INFO: renamed from: c */
    public static MutablePrimitiveRegistry m14861c() {
        return f13187b;
    }

    /* JADX INFO: renamed from: a */
    public <WrapperPrimitiveT> Class<?> m14862a(Class<WrapperPrimitiveT> cls) {
        return this.f13188a.get().m14889c(cls);
    }

    /* JADX INFO: renamed from: b */
    public <KeyT extends Key2, PrimitiveT> PrimitiveT m14863b(KeyT keyt, Class<PrimitiveT> cls) {
        return (PrimitiveT) this.f13188a.get().m14890d(keyt, cls);
    }

    /* JADX INFO: renamed from: d */
    public synchronized <KeyT extends Key2, PrimitiveT> void m14864d(PrimitiveConstructor<KeyT, PrimitiveT> primitiveConstructor) {
        this.f13188a.set(new PrimitiveRegistry.b(this.f13188a.get()).m14895d(primitiveConstructor).m14894c());
    }

    /* JADX INFO: renamed from: e */
    public synchronized <InputPrimitiveT, WrapperPrimitiveT> void m14865e(PrimitiveWrapper<InputPrimitiveT, WrapperPrimitiveT> primitiveWrapper) {
        this.f13188a.set(new PrimitiveRegistry.b(this.f13188a.get()).m14896e(primitiveWrapper).m14894c());
    }

    /* JADX INFO: renamed from: f */
    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT m14866f(PrimitiveSet<InputPrimitiveT> primitiveSet, Class<WrapperPrimitiveT> cls) {
        return (WrapperPrimitiveT) this.f13188a.get().m14891e(primitiveSet, cls);
    }
}
