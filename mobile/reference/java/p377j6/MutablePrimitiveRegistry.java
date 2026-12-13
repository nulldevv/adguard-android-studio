package p377j6;

import java.util.concurrent.atomic.AtomicReference;
import p282b6.Key2;
import p282b6.PrimitiveSet;
import p282b6.PrimitiveWrapper;

/* JADX INFO: renamed from: j6.h, reason: use source file name */
/* JADX INFO: compiled from: MutablePrimitiveRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MutablePrimitiveRegistry {

    /* JADX INFO: renamed from: b */
    public static MutablePrimitiveRegistry f36059b = new MutablePrimitiveRegistry();

    /* JADX INFO: renamed from: a */
    public final AtomicReference<PrimitiveRegistry> f36060a = new AtomicReference<>(new PrimitiveRegistry.b().m33124c());

    /* JADX INFO: renamed from: c */
    public static MutablePrimitiveRegistry m33091c() {
        return f36059b;
    }

    /* JADX INFO: renamed from: a */
    public <WrapperPrimitiveT> Class<?> m33092a(Class<WrapperPrimitiveT> cls) {
        return this.f36060a.get().m33119c(cls);
    }

    /* JADX INFO: renamed from: b */
    public <KeyT extends Key2, PrimitiveT> PrimitiveT m33093b(KeyT keyt, Class<PrimitiveT> cls) {
        return (PrimitiveT) this.f36060a.get().m33120d(keyt, cls);
    }

    /* JADX INFO: renamed from: d */
    public synchronized <KeyT extends Key2, PrimitiveT> void m33094d(PrimitiveConstructor<KeyT, PrimitiveT> primitiveConstructor) {
        this.f36060a.set(new PrimitiveRegistry.b(this.f36060a.get()).m33125d(primitiveConstructor).m33124c());
    }

    /* JADX INFO: renamed from: e */
    public synchronized <InputPrimitiveT, WrapperPrimitiveT> void m33095e(PrimitiveWrapper<InputPrimitiveT, WrapperPrimitiveT> primitiveWrapper) {
        this.f36060a.set(new PrimitiveRegistry.b(this.f36060a.get()).m33126e(primitiveWrapper).m33124c());
    }

    /* JADX INFO: renamed from: f */
    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT m33096f(PrimitiveSet<InputPrimitiveT> primitiveSet, Class<WrapperPrimitiveT> cls) {
        return (WrapperPrimitiveT) this.f36060a.get().m33121e(primitiveSet, cls);
    }
}
