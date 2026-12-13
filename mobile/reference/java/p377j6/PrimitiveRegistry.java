package p377j6;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import p282b6.Key2;
import p282b6.PrimitiveSet;
import p282b6.PrimitiveWrapper;

/* JADX INFO: renamed from: j6.n, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class PrimitiveRegistry {

    /* JADX INFO: renamed from: a */
    public final Map<c, PrimitiveConstructor<?, ?>> f36073a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, PrimitiveWrapper<?, ?>> f36074b;

    /* JADX INFO: renamed from: j6.n$c */
    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final Class<?> f36077a;

        /* JADX INFO: renamed from: b */
        public final Class<?> f36078b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f36077a.equals(this.f36077a) && cVar.f36078b.equals(this.f36078b);
        }

        public int hashCode() {
            return Objects.hash(this.f36077a, this.f36078b);
        }

        public String toString() {
            return this.f36077a.getSimpleName() + " with primitive type: " + this.f36078b.getSimpleName();
        }

        public c(Class<?> cls, Class<?> cls2) {
            this.f36077a = cls;
            this.f36078b = cls2;
        }
    }

    /* JADX INFO: renamed from: c */
    public Class<?> m33119c(Class<?> cls) throws GeneralSecurityException {
        if (this.f36074b.containsKey(cls)) {
            return this.f36074b.get(cls).mo15654a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    /* JADX INFO: renamed from: d */
    public <KeyT extends Key2, PrimitiveT> PrimitiveT m33120d(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        c cVar = new c(keyt.getClass(), cls);
        if (this.f36073a.containsKey(cVar)) {
            return (PrimitiveT) this.f36073a.get(cVar).mo33112a(keyt);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + cVar + " available");
    }

    /* JADX INFO: renamed from: e */
    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT m33121e(PrimitiveSet<InputPrimitiveT> primitiveSet, Class<WrapperPrimitiveT> cls) throws GeneralSecurityException {
        if (!this.f36074b.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for " + cls);
        }
        PrimitiveWrapper<?, ?> primitiveWrapper = this.f36074b.get(cls);
        if (primitiveSet.m15637g().equals(primitiveWrapper.mo15654a()) && primitiveWrapper.mo15654a().equals(primitiveSet.m15637g())) {
            return (WrapperPrimitiveT) primitiveWrapper.mo15655b(primitiveSet);
        }
        throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    }

    public PrimitiveRegistry(b bVar) {
        this.f36073a = new HashMap(bVar.f36075a);
        this.f36074b = new HashMap(bVar.f36076b);
    }

    /* JADX INFO: renamed from: j6.n$b */
    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Map<c, PrimitiveConstructor<?, ?>> f36075a;

        /* JADX INFO: renamed from: b */
        public final Map<Class<?>, PrimitiveWrapper<?, ?>> f36076b;

        public b() {
            this.f36075a = new HashMap();
            this.f36076b = new HashMap();
        }

        /* JADX INFO: renamed from: c */
        public PrimitiveRegistry m33124c() {
            return new PrimitiveRegistry(this);
        }

        /* JADX INFO: renamed from: d */
        public <KeyT extends Key2, PrimitiveT> b m33125d(PrimitiveConstructor<KeyT, PrimitiveT> primitiveConstructor) throws GeneralSecurityException {
            if (primitiveConstructor == null) {
                throw new NullPointerException("primitive constructor must be non-null");
            }
            c cVar = new c(primitiveConstructor.m33113c(), primitiveConstructor.m33114d());
            if (this.f36075a.containsKey(cVar)) {
                PrimitiveConstructor<?, ?> primitiveConstructor2 = this.f36075a.get(cVar);
                if (!primitiveConstructor2.equals(primitiveConstructor) || !primitiveConstructor.equals(primitiveConstructor2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + cVar);
                }
            } else {
                this.f36075a.put(cVar, primitiveConstructor);
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public <InputPrimitiveT, WrapperPrimitiveT> b m33126e(PrimitiveWrapper<InputPrimitiveT, WrapperPrimitiveT> primitiveWrapper) throws GeneralSecurityException {
            if (primitiveWrapper == null) {
                throw new NullPointerException("wrapper must be non-null");
            }
            Class<WrapperPrimitiveT> clsMo15656c = primitiveWrapper.mo15656c();
            if (this.f36076b.containsKey(clsMo15656c)) {
                PrimitiveWrapper<?, ?> primitiveWrapper2 = this.f36076b.get(clsMo15656c);
                if (!primitiveWrapper2.equals(primitiveWrapper) || !primitiveWrapper.equals(primitiveWrapper2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + clsMo15656c);
                }
            } else {
                this.f36076b.put(clsMo15656c, primitiveWrapper);
            }
            return this;
        }

        public b(PrimitiveRegistry primitiveRegistry) {
            this.f36075a = new HashMap(primitiveRegistry.f36073a);
            this.f36076b = new HashMap(primitiveRegistry.f36074b);
        }
    }
}
