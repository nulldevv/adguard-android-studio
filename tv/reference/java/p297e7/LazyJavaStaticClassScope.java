package p297e7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p017B7.MemberScope2;
import p017B7.MemberScope3;
import p080I7.KotlinType2;
import p133O6.StandardNames;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p170S7.DFS;
import p170S7.collections;
import p188U7._Sequences;
import p232Z6.LookupLocation2;
import p232Z6.LookupLocation3;
import p256b7.DescriptorResolverUtils;
import p266c7.JavaClassDescriptor;
import p266c7.util3;
import p287d7.context6;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5540q;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.MutableCollections;
import p386n6.Sets2;
import p386n6._Collections;
import p417q7.Name2;
import p457u7.DescriptorFactory;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: e7.l, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaStaticClassScope extends LazyJavaStaticScope {

    /* JADX INFO: renamed from: n */
    public final InterfaceC5530g f13064n;

    /* JADX INFO: renamed from: o */
    public final JavaClassDescriptor f13065o;

    /* JADX INFO: renamed from: e7.l$a */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class a extends Lambda implements Function1<InterfaceC5540q, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f13066e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC5540q it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(it.mo7760l());
        }
    }

    /* JADX INFO: renamed from: e7.l$b */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class b extends Lambda implements Function1<MemberScope3, Collection<? extends PropertyDescriptor2>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Name2 f13067e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Name2 name2) {
            super(1);
            this.f13067e = name2;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<? extends PropertyDescriptor2> invoke(MemberScope3 it) {
            Intrinsics.m19859f(it, "it");
            return it.mo384c(this.f13067e, LookupLocation3.WHEN_GET_SUPER_MEMBERS);
        }
    }

    /* JADX INFO: renamed from: e7.l$c */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class c extends Lambda implements Function1<MemberScope3, Collection<? extends Name2>> {

        /* JADX INFO: renamed from: e */
        public static final c f13068e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<Name2> invoke(MemberScope3 it) {
            Intrinsics.m19859f(it, "it");
            return it.mo385d();
        }
    }

    /* JADX INFO: renamed from: e7.l$d */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class d extends Lambda implements Function1<KotlinType2, ClassDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final d f13069e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(KotlinType2 kotlinType2) {
            ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
            if (classifierDescriptorMo1837q instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorMo1837q;
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaStaticClassScope(context6 c9, InterfaceC5530g jClass, JavaClassDescriptor ownerDescriptor) {
        super(c9);
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(jClass, "jClass");
        Intrinsics.m19859f(ownerDescriptor, "ownerDescriptor");
        this.f13064n = jClass;
        this.f13065o = ownerDescriptor;
    }

    /* JADX INFO: renamed from: P */
    public static final Iterable m14716P(ClassDescriptor classDescriptor) {
        Collection<KotlinType2> collectionMo2520o = classDescriptor.mo1811h().mo2520o();
        Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
        return _Sequences.m6913k(_Sequences.m6928z(_Collections.m21901Z(collectionMo2520o), d.f13069e));
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public DeclaredMemberIndex mo14628p() {
        return new DeclaredMemberIndex(this.f13064n, a.f13066e);
    }

    /* JADX INFO: renamed from: O */
    public final <R> Set<R> m14718O(ClassDescriptor classDescriptor, Set<R> set, Function1<? super MemberScope3, ? extends Collection<? extends R>> function1) {
        DFS.m6162b(CollectionsJVM.m22317e(classDescriptor), C5349k.f13063a, new e(classDescriptor, set, function1));
        return set;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public JavaClassDescriptor mo14593C() {
        return this.f13065o;
    }

    /* JADX INFO: renamed from: R */
    public final PropertyDescriptor2 m14720R(PropertyDescriptor2 propertyDescriptor2) {
        if (propertyDescriptor2.mo3439j().isReal()) {
            return propertyDescriptor2;
        }
        Collection<? extends PropertyDescriptor2> collectionMo3434e = propertyDescriptor2.mo3434e();
        Intrinsics.m19858e(collectionMo3434e, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo3434e, 10));
        for (PropertyDescriptor2 propertyDescriptor3 : collectionMo3434e) {
            Intrinsics.m19856c(propertyDescriptor3);
            arrayList.add(m14720R(propertyDescriptor3));
        }
        return (PropertyDescriptor2) _Collections.m21887M0(_Collections.m21907c0(arrayList));
    }

    /* JADX INFO: renamed from: S */
    public final Set<SimpleFunctionDescriptor> m14721S(Name2 name2, ClassDescriptor classDescriptor) {
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM10306b = util3.m10306b(classDescriptor);
        return lazyJavaStaticClassScopeM10306b == null ? Sets2.m22029d() : _Collections.m21910d1(lazyJavaStaticClassScopeM10306b.mo382a(name2, LookupLocation3.WHEN_GET_SUPER_MEMBERS));
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return null;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: l */
    public Set<Name2> mo14621l(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        return Sets2.m22029d();
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: n */
    public Set<Name2> mo14624n(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Set<Name2> setM21908c1 = _Collections.m21908c1(m14694y().invoke().mo14539b());
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM10306b = util3.m10306b(mo14593C());
        Set<Name2> setMo383b = lazyJavaStaticClassScopeM10306b != null ? lazyJavaStaticClassScopeM10306b.mo383b() : null;
        if (setMo383b == null) {
            setMo383b = Sets2.m22029d();
        }
        setM21908c1.addAll(setMo383b);
        if (this.f13064n.mo7742C()) {
            setM21908c1.addAll(Collections5.m22328p(StandardNames.f4067f, StandardNames.f4065d));
        }
        setM21908c1.addAll(m14692w().m14412a().m14398w().mo26385b(m14692w(), mo14593C()));
        return setM21908c1;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: o */
    public void mo14626o(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics.m19859f(result, "result");
        Intrinsics.m19859f(name, "name");
        m14692w().m14412a().m14398w().mo26388e(m14692w(), mo14593C(), name, result);
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: r */
    public void mo14631r(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics.m19859f(result, "result");
        Intrinsics.m19859f(name, "name");
        Collection<? extends SimpleFunctionDescriptor> collectionM10032e = DescriptorResolverUtils.m10032e(name, m14721S(name, mo14593C()), result, mo14593C(), m14692w().m14412a().m14378c(), m14692w().m14412a().m14386k().mo3075a());
        Intrinsics.m19858e(collectionM10032e, "resolveOverridesForStaticMembers(...)");
        result.addAll(collectionM10032e);
        if (this.f13064n.mo7742C()) {
            if (Intrinsics.m19854a(name, StandardNames.f4067f)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM25281g = DescriptorFactory.m25281g(mo14593C());
                Intrinsics.m19858e(simpleFunctionDescriptorM25281g, "createEnumValueOfMethod(...)");
                result.add(simpleFunctionDescriptorM25281g);
            } else if (Intrinsics.m19854a(name, StandardNames.f4065d)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM25282h = DescriptorFactory.m25282h(mo14593C());
                Intrinsics.m19858e(simpleFunctionDescriptorM25282h, "createEnumValuesMethod(...)");
                result.add(simpleFunctionDescriptorM25282h);
            }
        }
    }

    @Override // p297e7.LazyJavaStaticScope, p297e7.LazyJavaScope
    /* JADX INFO: renamed from: s */
    public void mo14633s(Name2 name, Collection<PropertyDescriptor2> result) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(result, "result");
        Set setM14718O = m14718O(mo14593C(), new LinkedHashSet(), new b(name));
        if (!result.isEmpty()) {
            Collection<? extends PropertyDescriptor2> collectionM10032e = DescriptorResolverUtils.m10032e(name, setM14718O, result, mo14593C(), m14692w().m14412a().m14378c(), m14692w().m14412a().m14386k().mo3075a());
            Intrinsics.m19858e(collectionM10032e, "resolveOverridesForStaticMembers(...)");
            result.addAll(collectionM10032e);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setM14718O) {
                PropertyDescriptor2 propertyDescriptor2M14720R = m14720R((PropertyDescriptor2) obj);
                Object arrayList = linkedHashMap.get(propertyDescriptor2M14720R);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(propertyDescriptor2M14720R, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionM10032e2 = DescriptorResolverUtils.m10032e(name, (Collection) ((Map.Entry) it.next()).getValue(), result, mo14593C(), m14692w().m14412a().m14378c(), m14692w().m14412a().m14386k().mo3075a());
                Intrinsics.m19858e(collectionM10032e2, "resolveOverridesForStaticMembers(...)");
                MutableCollections.m22341C(arrayList2, collectionM10032e2);
            }
            result.addAll(arrayList2);
        }
        if (this.f13064n.mo7742C() && Intrinsics.m19854a(name, StandardNames.f4066e)) {
            collections.m6154a(result, DescriptorFactory.m25280f(mo14593C()));
        }
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: t */
    public Set<Name2> mo14635t(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Set<Name2> setM21908c1 = _Collections.m21908c1(m14694y().invoke().mo14543f());
        m14718O(mo14593C(), setM21908c1, c.f13068e);
        if (this.f13064n.mo7742C()) {
            setM21908c1.add(StandardNames.f4066e);
        }
        return setM21908c1;
    }

    /* JADX INFO: renamed from: e7.l$e */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class e extends DFS.b<ClassDescriptor, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ClassDescriptor f13070a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Set<R> f13071b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Function1<MemberScope3, Collection<R>> f13072c;

        /* JADX WARN: Multi-variable type inference failed */
        public e(ClassDescriptor classDescriptor, Set<R> set, Function1<? super MemberScope3, ? extends Collection<? extends R>> function1) {
            this.f13070a = classDescriptor;
            this.f13071b = set;
            this.f13072c = function1;
        }

        @Override // p170S7.DFS.d
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo5606a() {
            m14727e();
            return Unit.f18551a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p170S7.DFS.b, p170S7.DFS.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo5607c(ClassDescriptor current) {
            Intrinsics.m19859f(current, "current");
            if (current == this.f13070a) {
                return true;
            }
            MemberScope3 memberScope3Mo1793P = current.mo1793P();
            Intrinsics.m19858e(memberScope3Mo1793P, "getStaticScope(...)");
            if (!(memberScope3Mo1793P instanceof LazyJavaStaticScope)) {
                return true;
            }
            this.f13071b.addAll((Collection<? extends R>) ((Collection) this.f13072c.invoke(memberScope3Mo1793P)));
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m14727e() {
        }
    }
}
