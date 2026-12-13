package p009A8;

import java.util.Collection;
import java.util.List;
import p019B8.KotlinTypeRefiner;
import p019B8.KotlinTypeRefiner2;
import p029C8.ErrorUtils;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.SupertypeLoopChecker;
import p098J7.TypeParameterDescriptor;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p553z8.storage5;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A8.g, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractTypeConstructor extends ClassifierBasedTypeConstructor {

    /* JADX INFO: renamed from: b */
    public final storage5<b> f353b;

    /* JADX INFO: renamed from: c */
    public final boolean f354c;

    /* JADX INFO: renamed from: A8.g$a */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public final class a implements TypeConstructor {

        /* JADX INFO: renamed from: a */
        public final KotlinTypeRefiner f355a;

        /* JADX INFO: renamed from: b */
        public final Lazy5 f356b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractTypeConstructor f357c;

        /* JADX INFO: renamed from: A8.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class C10834a extends Lambda implements InterfaceC10177a<List<? extends KotlinType2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AbstractTypeConstructor f359i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10834a(AbstractTypeConstructor abstractTypeConstructor) {
                super(0);
                this.f359i = abstractTypeConstructor;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends KotlinType2> invoke() {
                return KotlinTypeRefiner2.m873b(a.this.f355a, this.f359i.mo288p());
            }
        }

        public a(AbstractTypeConstructor abstractTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f357c = abstractTypeConstructor;
            this.f355a = kotlinTypeRefiner;
            this.f356b = LazyJVM.m27661a(Lazy7.PUBLICATION, new C10834a(abstractTypeConstructor));
        }

        /* JADX INFO: renamed from: d */
        public final List<KotlinType2> m452d() {
            return (List) this.f356b.getValue();
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<KotlinType2> mo288p() {
            return m452d();
        }

        public boolean equals(Object obj) {
            return this.f357c.equals(obj);
        }

        @Override // p009A8.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            List<TypeParameterDescriptor> parameters = this.f357c.getParameters();
            Intrinsics3.m34266f(parameters, "getParameters(...)");
            return parameters;
        }

        public int hashCode() {
            return this.f357c.hashCode();
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: o */
        public KotlinBuiltIns mo287o() {
            KotlinBuiltIns kotlinBuiltInsMo287o = this.f357c.mo287o();
            Intrinsics3.m34266f(kotlinBuiltInsMo287o, "getBuiltIns(...)");
            return kotlinBuiltInsMo287o;
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: q */
        public TypeConstructor mo289q(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.f357c.mo289q(kotlinTypeRefiner);
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: r */
        public ClassifierDescriptor mo290r() {
            return this.f357c.mo290r();
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: s */
        public boolean mo291s() {
            return this.f357c.mo291s();
        }

        public String toString() {
            return this.f357c.toString();
        }
    }

    /* JADX INFO: renamed from: A8.g$b */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Collection<KotlinType2> f360a;

        /* JADX INFO: renamed from: b */
        public List<? extends KotlinType2> f361b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Collection<? extends KotlinType2> allSupertypes) {
            Intrinsics3.m34267g(allSupertypes, "allSupertypes");
            this.f360a = allSupertypes;
            this.f361b = CollectionsJVM.m28616e(ErrorUtils.f890a.m1481l());
        }

        /* JADX INFO: renamed from: a */
        public final Collection<KotlinType2> m454a() {
            return this.f360a;
        }

        /* JADX INFO: renamed from: b */
        public final List<KotlinType2> m455b() {
            return this.f361b;
        }

        /* JADX INFO: renamed from: c */
        public final void m456c(List<? extends KotlinType2> list) {
            Intrinsics3.m34267g(list, "<set-?>");
            this.f361b = list;
        }
    }

    /* JADX INFO: renamed from: A8.g$c */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public static final class c extends Lambda implements InterfaceC10177a<b> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            return new b(AbstractTypeConstructor.this.mo444h());
        }
    }

    /* JADX INFO: renamed from: A8.g$d */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public static final class d extends Lambda implements Function1<Boolean, b> {

        /* JADX INFO: renamed from: e */
        public static final d f363e = new d();

        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final b m458a(boolean z9) {
            return new b(CollectionsJVM.m28616e(ErrorUtils.f890a.m1481l()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ b invoke(Boolean bool) {
            return m458a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: A8.g$e */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public static final class e extends Lambda implements Function1<b, Unit> {

        /* JADX INFO: renamed from: A8.g$e$a */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class a extends Lambda implements Function1<TypeConstructor, Iterable<? extends KotlinType2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeConstructor f365e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractTypeConstructor abstractTypeConstructor) {
                super(1);
                this.f365e = abstractTypeConstructor;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Iterable<KotlinType2> invoke(TypeConstructor it) {
                Intrinsics3.m34267g(it, "it");
                return this.f365e.m443g(it, true);
            }
        }

        /* JADX INFO: renamed from: A8.g$e$b */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class b extends Lambda implements Function1<KotlinType2, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeConstructor f366e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractTypeConstructor abstractTypeConstructor) {
                super(1);
                this.f366e = abstractTypeConstructor;
            }

            /* JADX INFO: renamed from: a */
            public final void m461a(KotlinType2 it) {
                Intrinsics3.m34267g(it, "it");
                this.f366e.m449t(it);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KotlinType2 kotlinType2) {
                m461a(kotlinType2);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: A8.g$e$c */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class c extends Lambda implements Function1<TypeConstructor, Iterable<? extends KotlinType2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeConstructor f367e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AbstractTypeConstructor abstractTypeConstructor) {
                super(1);
                this.f367e = abstractTypeConstructor;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Iterable<KotlinType2> invoke(TypeConstructor it) {
                Intrinsics3.m34267g(it, "it");
                return this.f367e.m443g(it, false);
            }
        }

        /* JADX INFO: renamed from: A8.g$e$d */
        /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
        public static final class d extends Lambda implements Function1<KotlinType2, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeConstructor f368e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(AbstractTypeConstructor abstractTypeConstructor) {
                super(1);
                this.f368e = abstractTypeConstructor;
            }

            /* JADX INFO: renamed from: a */
            public final void m463a(KotlinType2 it) {
                Intrinsics3.m34267g(it, "it");
                this.f368e.mo450u(it);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KotlinType2 kotlinType2) {
                m463a(kotlinType2);
                return Unit.f31232a;
            }
        }

        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m459a(b supertypes) {
            Intrinsics3.m34267g(supertypes, "supertypes");
            Collection<KotlinType2> collectionMo6918a = AbstractTypeConstructor.this.mo446l().mo6918a(AbstractTypeConstructor.this, supertypes.m454a(), new c(AbstractTypeConstructor.this), new d(AbstractTypeConstructor.this));
            if (collectionMo6918a.isEmpty()) {
                KotlinType2 kotlinType2Mo385i = AbstractTypeConstructor.this.mo385i();
                collectionMo6918a = kotlinType2Mo385i != null ? CollectionsJVM.m28616e(kotlinType2Mo385i) : null;
                if (collectionMo6918a == null) {
                    collectionMo6918a = Collections4.m28624m();
                }
            }
            if (AbstractTypeConstructor.this.m445k()) {
                SupertypeLoopChecker supertypeLoopCheckerMo446l = AbstractTypeConstructor.this.mo446l();
                AbstractTypeConstructor abstractTypeConstructor = AbstractTypeConstructor.this;
                supertypeLoopCheckerMo446l.mo6918a(abstractTypeConstructor, collectionMo6918a, new a(abstractTypeConstructor), new b(AbstractTypeConstructor.this));
            }
            AbstractTypeConstructor abstractTypeConstructor2 = AbstractTypeConstructor.this;
            List<KotlinType2> listM28194Z0 = collectionMo6918a instanceof List ? (List) collectionMo6918a : null;
            if (listM28194Z0 == null) {
                listM28194Z0 = _Collections.m28194Z0(collectionMo6918a);
            }
            supertypes.m456c(abstractTypeConstructor2.mo448n(listM28194Z0));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b bVar) {
            m459a(bVar);
            return Unit.f31232a;
        }
    }

    public AbstractTypeConstructor(StorageManager storageManager) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        this.f353b = storageManager.mo40846c(new c(), d.f363e, new e());
    }

    /* JADX INFO: renamed from: g */
    public final Collection<KotlinType2> m443g(TypeConstructor typeConstructor, boolean z9) {
        List listM28174H0;
        AbstractTypeConstructor abstractTypeConstructor = typeConstructor instanceof AbstractTypeConstructor ? (AbstractTypeConstructor) typeConstructor : null;
        if (abstractTypeConstructor != null && (listM28174H0 = _Collections.m28174H0(abstractTypeConstructor.f353b.invoke().m454a(), abstractTypeConstructor.mo386j(z9))) != null) {
            return listM28174H0;
        }
        Collection<KotlinType2> collectionMo288p = typeConstructor.mo288p();
        Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
        return collectionMo288p;
    }

    /* JADX INFO: renamed from: h */
    public abstract Collection<KotlinType2> mo444h();

    /* JADX INFO: renamed from: i */
    public KotlinType2 mo385i() {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public Collection<KotlinType2> mo386j(boolean z9) {
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: k */
    public boolean m445k() {
        return this.f354c;
    }

    /* JADX INFO: renamed from: l */
    public abstract SupertypeLoopChecker mo446l();

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public List<KotlinType2> mo288p() {
        return this.f353b.invoke().m455b();
    }

    /* JADX INFO: renamed from: n */
    public List<KotlinType2> mo448n(List<KotlinType2> supertypes) {
        Intrinsics3.m34267g(supertypes, "supertypes");
        return supertypes;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: q */
    public TypeConstructor mo289q(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: t */
    public void m449t(KotlinType2 type) {
        Intrinsics3.m34267g(type, "type");
    }

    /* JADX INFO: renamed from: u */
    public void mo450u(KotlinType2 type) {
        Intrinsics3.m34267g(type, "type");
    }
}
