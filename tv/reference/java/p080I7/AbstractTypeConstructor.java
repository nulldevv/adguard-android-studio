package p080I7;

import java.util.Collection;
import java.util.List;
import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p071H7.storage5;
import p089J7.KotlinTypeRefiner;
import p089J7.KotlinTypeRefiner2;
import p098K7.ErrorUtils;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.SupertypeLoopChecker;
import p160R6.TypeParameterDescriptor;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I7.g, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractTypeConstructor extends ClassifierBasedTypeConstructor {

    /* JADX INFO: renamed from: b */
    public final storage5<b> f2270b;

    /* JADX INFO: renamed from: c */
    public final boolean f2271c;

    /* JADX INFO: renamed from: I7.g$a */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public final class a implements TypeConstructor {

        /* JADX INFO: renamed from: a */
        public final KotlinTypeRefiner f2272a;

        /* JADX INFO: renamed from: b */
        public final Lazy5 f2273b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractTypeConstructor f2274c;

        /* JADX INFO: renamed from: I7.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class C7683a extends Lambda implements InterfaceC0107a<List<? extends KotlinType2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AbstractTypeConstructor f2276i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7683a(AbstractTypeConstructor abstractTypeConstructor) {
                super(0);
                this.f2276i = abstractTypeConstructor;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends KotlinType2> invoke() {
                return KotlinTypeRefiner2.m3059b(a.this.f2272a, this.f2276i.mo2520o());
            }
        }

        public a(AbstractTypeConstructor abstractTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f2274c = abstractTypeConstructor;
            this.f2272a = kotlinTypeRefiner;
            this.f2273b = LazyJVM.m21606b(Lazy7.PUBLICATION, new C7683a(abstractTypeConstructor));
        }

        /* JADX INFO: renamed from: d */
        public final List<KotlinType2> m2679d() {
            return (List) this.f2273b.getValue();
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<KotlinType2> mo2520o() {
            return m2679d();
        }

        public boolean equals(Object obj) {
            return this.f2274c.equals(obj);
        }

        @Override // p080I7.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            List<TypeParameterDescriptor> parameters = this.f2274c.getParameters();
            Intrinsics.m19858e(parameters, "getParameters(...)");
            return parameters;
        }

        public int hashCode() {
            return this.f2274c.hashCode();
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: n */
        public KotlinBuiltIns mo2519n() {
            KotlinBuiltIns kotlinBuiltInsMo2519n = this.f2274c.mo2519n();
            Intrinsics.m19858e(kotlinBuiltInsMo2519n, "getBuiltIns(...)");
            return kotlinBuiltInsMo2519n;
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: p */
        public TypeConstructor mo2521p(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.f2274c.mo2521p(kotlinTypeRefiner);
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: q */
        public ClassifierDescriptor mo1839w() {
            return this.f2274c.mo1839w();
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: r */
        public boolean mo1838r() {
            return this.f2274c.mo1838r();
        }

        public String toString() {
            return this.f2274c.toString();
        }
    }

    /* JADX INFO: renamed from: I7.g$b */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Collection<KotlinType2> f2277a;

        /* JADX INFO: renamed from: b */
        public List<? extends KotlinType2> f2278b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Collection<? extends KotlinType2> allSupertypes) {
            Intrinsics.m19859f(allSupertypes, "allSupertypes");
            this.f2277a = allSupertypes;
            this.f2278b = CollectionsJVM.m22317e(ErrorUtils.f2803a.m3466l());
        }

        /* JADX INFO: renamed from: a */
        public final Collection<KotlinType2> m2681a() {
            return this.f2277a;
        }

        /* JADX INFO: renamed from: b */
        public final List<KotlinType2> m2682b() {
            return this.f2278b;
        }

        /* JADX INFO: renamed from: c */
        public final void m2683c(List<? extends KotlinType2> list) {
            Intrinsics.m19859f(list, "<set-?>");
            this.f2278b = list;
        }
    }

    /* JADX INFO: renamed from: I7.g$c */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public static final class c extends Lambda implements InterfaceC0107a<b> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            return new b(AbstractTypeConstructor.this.mo1835h());
        }
    }

    /* JADX INFO: renamed from: I7.g$d */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public static final class d extends Lambda implements Function1<Boolean, b> {

        /* JADX INFO: renamed from: e */
        public static final d f2280e = new d();

        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final b m2685a(boolean z9) {
            return new b(CollectionsJVM.m22317e(ErrorUtils.f2803a.m3466l()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ b invoke(Boolean bool) {
            return m2685a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: I7.g$e */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public static final class e extends Lambda implements Function1<b, Unit> {

        /* JADX INFO: renamed from: I7.g$e$a */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class a extends Lambda implements Function1<TypeConstructor, Iterable<? extends KotlinType2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeConstructor f2282e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractTypeConstructor abstractTypeConstructor) {
                super(1);
                this.f2282e = abstractTypeConstructor;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Iterable<KotlinType2> invoke(TypeConstructor it) {
                Intrinsics.m19859f(it, "it");
                return this.f2282e.m2672g(it, true);
            }
        }

        /* JADX INFO: renamed from: I7.g$e$b */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class b extends Lambda implements Function1<KotlinType2, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeConstructor f2283e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractTypeConstructor abstractTypeConstructor) {
                super(1);
                this.f2283e = abstractTypeConstructor;
            }

            /* JADX INFO: renamed from: a */
            public final void m2688a(KotlinType2 it) {
                Intrinsics.m19859f(it, "it");
                this.f2283e.m2676t(it);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KotlinType2 kotlinType2) {
                m2688a(kotlinType2);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: I7.g$e$c */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class c extends Lambda implements Function1<TypeConstructor, Iterable<? extends KotlinType2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeConstructor f2284e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AbstractTypeConstructor abstractTypeConstructor) {
                super(1);
                this.f2284e = abstractTypeConstructor;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Iterable<KotlinType2> invoke(TypeConstructor it) {
                Intrinsics.m19859f(it, "it");
                return this.f2284e.m2672g(it, false);
            }
        }

        /* JADX INFO: renamed from: I7.g$e$d */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class d extends Lambda implements Function1<KotlinType2, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeConstructor f2285e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(AbstractTypeConstructor abstractTypeConstructor) {
                super(1);
                this.f2285e = abstractTypeConstructor;
            }

            /* JADX INFO: renamed from: a */
            public final void m2690a(KotlinType2 it) {
                Intrinsics.m19859f(it, "it");
                this.f2285e.mo2677u(it);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KotlinType2 kotlinType2) {
                m2690a(kotlinType2);
                return Unit.f18551a;
            }
        }

        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m2686a(b supertypes) {
            Intrinsics.m19859f(supertypes, "supertypes");
            Collection<KotlinType2> collectionMo5800a = AbstractTypeConstructor.this.mo1836l().mo5800a(AbstractTypeConstructor.this, supertypes.m2681a(), new c(AbstractTypeConstructor.this), new d(AbstractTypeConstructor.this));
            if (collectionMo5800a.isEmpty()) {
                KotlinType2 kotlinType2Mo2615i = AbstractTypeConstructor.this.mo2615i();
                collectionMo5800a = kotlinType2Mo2615i != null ? CollectionsJVM.m22317e(kotlinType2Mo2615i) : null;
                if (collectionMo5800a == null) {
                    collectionMo5800a = Collections5.m22325m();
                }
            }
            if (AbstractTypeConstructor.this.m2673k()) {
                SupertypeLoopChecker supertypeLoopCheckerMo1836l = AbstractTypeConstructor.this.mo1836l();
                AbstractTypeConstructor abstractTypeConstructor = AbstractTypeConstructor.this;
                supertypeLoopCheckerMo1836l.mo5800a(abstractTypeConstructor, collectionMo5800a, new a(abstractTypeConstructor), new b(AbstractTypeConstructor.this));
            }
            AbstractTypeConstructor abstractTypeConstructor2 = AbstractTypeConstructor.this;
            List<KotlinType2> listM21902Z0 = collectionMo5800a instanceof List ? (List) collectionMo5800a : null;
            if (listM21902Z0 == null) {
                listM21902Z0 = _Collections.m21902Z0(collectionMo5800a);
            }
            supertypes.m2683c(abstractTypeConstructor2.mo2675s(listM21902Z0));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b bVar) {
            m2686a(bVar);
            return Unit.f18551a;
        }
    }

    public AbstractTypeConstructor(StorageManager storageManager) {
        Intrinsics.m19859f(storageManager, "storageManager");
        this.f2270b = storageManager.mo2306e(new c(), d.f2280e, new e());
    }

    /* JADX INFO: renamed from: g */
    public final Collection<KotlinType2> m2672g(TypeConstructor typeConstructor, boolean z9) {
        List listM21882H0;
        AbstractTypeConstructor abstractTypeConstructor = typeConstructor instanceof AbstractTypeConstructor ? (AbstractTypeConstructor) typeConstructor : null;
        if (abstractTypeConstructor != null && (listM21882H0 = _Collections.m21882H0(abstractTypeConstructor.f2270b.invoke().m2681a(), abstractTypeConstructor.mo2616j(z9))) != null) {
            return listM21882H0;
        }
        Collection<KotlinType2> collectionMo2520o = typeConstructor.mo2520o();
        Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
        return collectionMo2520o;
    }

    /* JADX INFO: renamed from: h */
    public abstract Collection<KotlinType2> mo1835h();

    /* JADX INFO: renamed from: i */
    public KotlinType2 mo2615i() {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public Collection<KotlinType2> mo2616j(boolean z9) {
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: k */
    public boolean m2673k() {
        return this.f2271c;
    }

    /* JADX INFO: renamed from: l */
    public abstract SupertypeLoopChecker mo1836l();

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public List<KotlinType2> mo2520o() {
        return this.f2270b.invoke().m2682b();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: p */
    public TypeConstructor mo2521p(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: s */
    public List<KotlinType2> mo2675s(List<KotlinType2> supertypes) {
        Intrinsics.m19859f(supertypes, "supertypes");
        return supertypes;
    }

    /* JADX INFO: renamed from: t */
    public void m2676t(KotlinType2 type) {
        Intrinsics.m19859f(type, "type");
    }

    /* JADX INFO: renamed from: u */
    public void mo2677u(KotlinType2 type) {
        Intrinsics.m19859f(type, "type");
    }
}
