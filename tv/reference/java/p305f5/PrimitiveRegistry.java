package p305f5;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import p212X4.Key2;
import p212X4.PrimitiveSet;
import p212X4.PrimitiveWrapper;

/* JADX INFO: renamed from: f5.n, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public class PrimitiveRegistry {

    /* JADX INFO: renamed from: a */
    public final Map<c, PrimitiveConstructor<?, ?>> f13201a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, PrimitiveWrapper<?, ?>> f13202b;

    /* JADX INFO: renamed from: f5.n$c */
    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final Class<?> f13205a;

        /* JADX INFO: renamed from: b */
        public final Class<?> f13206b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f13205a.equals(this.f13205a) && cVar.f13206b.equals(this.f13206b);
        }

        public int hashCode() {
            return Objects.hash(this.f13205a, this.f13206b);
        }

        public String toString() {
            return this.f13205a.getSimpleName() + " with primitive type: " + this.f13206b.getSimpleName();
        }

        public c(Class<?> cls, Class<?> cls2) {
            this.f13205a = cls;
            this.f13206b = cls2;
        }
    }

    /* JADX INFO: renamed from: c */
    public Class<?> m14889c(Class<?> cls) throws GeneralSecurityException {
        if (this.f13202b.containsKey(cls)) {
            return this.f13202b.get(cls).mo7646a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    /* JADX INFO: renamed from: d */
    public <KeyT extends Key2, PrimitiveT> PrimitiveT m14890d(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        c cVar = new c(keyt.getClass(), cls);
        if (this.f13201a.containsKey(cVar)) {
            return (PrimitiveT) this.f13201a.get(cVar).mo14882a(keyt);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + cVar + " available");
    }

    /* JADX INFO: renamed from: e */
    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT m14891e(PrimitiveSet<InputPrimitiveT> primitiveSet, Class<WrapperPrimitiveT> cls) throws GeneralSecurityException {
        if (!this.f13202b.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for " + cls);
        }
        PrimitiveWrapper<?, ?> primitiveWrapper = this.f13202b.get(cls);
        if (primitiveSet.m7629g().equals(primitiveWrapper.mo7646a()) && primitiveWrapper.mo7646a().equals(primitiveSet.m7629g())) {
            return (WrapperPrimitiveT) primitiveWrapper.mo7647b(primitiveSet);
        }
        throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    }

    public PrimitiveRegistry(b bVar) {
        this.f13201a = new HashMap(bVar.f13203a);
        this.f13202b = new HashMap(bVar.f13204b);
    }

    /* JADX INFO: renamed from: f5.n$b */
    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Map<c, PrimitiveConstructor<?, ?>> f13203a;

        /* JADX INFO: renamed from: b */
        public final Map<Class<?>, PrimitiveWrapper<?, ?>> f13204b;

        public b() {
            this.f13203a = new HashMap();
            this.f13204b = new HashMap();
        }

        /* JADX INFO: renamed from: c */
        public PrimitiveRegistry m14894c() {
            return new PrimitiveRegistry(this);
        }

        /* JADX INFO: renamed from: d */
        public <KeyT extends Key2, PrimitiveT> b m14895d(PrimitiveConstructor<KeyT, PrimitiveT> primitiveConstructor) throws GeneralSecurityException {
            if (primitiveConstructor == null) {
                throw new NullPointerException("primitive constructor must be non-null");
            }
            c cVar = new c(primitiveConstructor.m14883c(), primitiveConstructor.m14884d());
            if (this.f13203a.containsKey(cVar)) {
                PrimitiveConstructor<?, ?> primitiveConstructor2 = this.f13203a.get(cVar);
                if (!primitiveConstructor2.equals(primitiveConstructor) || !primitiveConstructor.equals(primitiveConstructor2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + cVar);
                }
            } else {
                this.f13203a.put(cVar, primitiveConstructor);
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public <InputPrimitiveT, WrapperPrimitiveT> b m14896e(PrimitiveWrapper<InputPrimitiveT, WrapperPrimitiveT> primitiveWrapper) throws GeneralSecurityException {
            if (primitiveWrapper == null) {
                throw new NullPointerException("wrapper must be non-null");
            }
            Class<WrapperPrimitiveT> clsMo7648c = primitiveWrapper.mo7648c();
            if (this.f13204b.containsKey(clsMo7648c)) {
                PrimitiveWrapper<?, ?> primitiveWrapper2 = this.f13204b.get(clsMo7648c);
                if (!primitiveWrapper2.equals(primitiveWrapper) || !primitiveWrapper.equals(primitiveWrapper2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + clsMo7648c);
                }
            } else {
                this.f13204b.put(clsMo7648c, primitiveWrapper);
            }
            return this;
        }

        public b(PrimitiveRegistry primitiveRegistry) {
            this.f13203a = new HashMap(primitiveRegistry.f13201a);
            this.f13204b = new HashMap(primitiveRegistry.f13202b);
        }
    }
}
