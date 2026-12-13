package p228W7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p009A8.KotlinType2;
import p068G7.StandardNames;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p109K8.DFS;
import p109K8.collections;
import p129M8._Sequences;
import p178R7.LookupLocation2;
import p178R7.LookupLocation3;
import p198T7.DescriptorResolverUtils;
import p208U7.JavaClassDescriptor;
import p208U7.util3;
import p218V7.context4;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2691q;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MutableCollections;
import p334f7.Sets2;
import p334f7._Collections;
import p368i8.Name2;
import p412m8.DescriptorFactory;
import p489t8.MemberScope2;
import p489t8.MemberScope3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W7.l, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaStaticClassScope extends LazyJavaStaticScope {

    /* JADX INFO: renamed from: n */
    public final InterfaceC2681g f11962n;

    /* JADX INFO: renamed from: o */
    public final JavaClassDescriptor f11963o;

    /* JADX INFO: renamed from: W7.l$a */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class a extends Lambda implements Function1<InterfaceC2691q, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f11964e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC2691q it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(it.mo9771l());
        }
    }

    /* JADX INFO: renamed from: W7.l$b */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class b extends Lambda implements Function1<MemberScope3, Collection<? extends PropertyDescriptor2>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Name2 f11965e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Name2 name2) {
            super(1);
            this.f11965e = name2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<? extends PropertyDescriptor2> invoke(MemberScope3 it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo1452a(this.f11965e, LookupLocation3.WHEN_GET_SUPER_MEMBERS);
        }
    }

    /* JADX INFO: renamed from: W7.l$c */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class c extends Lambda implements Function1<MemberScope3, Collection<? extends Name2>> {

        /* JADX INFO: renamed from: e */
        public static final c f11966e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<Name2> invoke(MemberScope3 it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo1455d();
        }
    }

    /* JADX INFO: renamed from: W7.l$d */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class d extends Lambda implements Function1<KotlinType2, ClassDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final d f11967e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(KotlinType2 kotlinType2) {
            ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
            if (classifierDescriptorMo290r instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorMo290r;
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaStaticClassScope(context4 c10, InterfaceC2681g jClass, JavaClassDescriptor ownerDescriptor) {
        super(c10);
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(jClass, "jClass");
        Intrinsics3.m34267g(ownerDescriptor, "ownerDescriptor");
        this.f11962n = jClass;
        this.f11963o = ownerDescriptor;
    }

    /* JADX INFO: renamed from: P */
    public static final Iterable m13308P(ClassDescriptor classDescriptor) {
        Collection<KotlinType2> collectionMo288p = classDescriptor.mo4437h().mo288p();
        Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
        return _Sequences.m8225k(_Sequences.m8240z(_Collections.m28193Z(collectionMo288p), d.f11967e));
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public DeclaredMemberIndex mo13220p() {
        return new DeclaredMemberIndex(this.f11962n, a.f11964e);
    }

    /* JADX INFO: renamed from: O */
    public final <R> Set<R> m13310O(ClassDescriptor classDescriptor, Set<R> set, Function1<? super MemberScope3, ? extends Collection<? extends R>> function1) {
        DFS.m7236b(CollectionsJVM.m28616e(classDescriptor), C2483k.f11961a, new e(classDescriptor, set, function1));
        return set;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public JavaClassDescriptor mo13185C() {
        return this.f11963o;
    }

    /* JADX INFO: renamed from: R */
    public final PropertyDescriptor2 m13312R(PropertyDescriptor2 propertyDescriptor2) {
        if (propertyDescriptor2.mo1446j().isReal()) {
            return propertyDescriptor2;
        }
        Collection<? extends PropertyDescriptor2> collectionMo1441e = propertyDescriptor2.mo1441e();
        Intrinsics3.m34266f(collectionMo1441e, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo1441e, 10));
        for (PropertyDescriptor2 propertyDescriptor3 : collectionMo1441e) {
            Intrinsics3.m34264d(propertyDescriptor3);
            arrayList.add(m13312R(propertyDescriptor3));
        }
        return (PropertyDescriptor2) _Collections.m28179M0(_Collections.m28199c0(arrayList));
    }

    /* JADX INFO: renamed from: S */
    public final Set<SimpleFunctionDescriptor> m13313S(Name2 name2, ClassDescriptor classDescriptor) {
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM11884b = util3.m11884b(classDescriptor);
        return lazyJavaStaticClassScopeM11884b == null ? Sets2.m28321d() : _Collections.m28202d1(lazyJavaStaticClassScopeM11884b.mo1454c(name2, LookupLocation3.WHEN_GET_SUPER_MEMBERS));
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return null;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: l */
    public Set<Name2> mo13213l(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        return Sets2.m28321d();
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: n */
    public Set<Name2> mo13216n(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Set<Name2> setM28200c1 = _Collections.m28200c1(m13286y().invoke().mo13130a());
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM11884b = util3.m11884b(mo13185C());
        Set<Name2> setMo1453b = lazyJavaStaticClassScopeM11884b != null ? lazyJavaStaticClassScopeM11884b.mo1453b() : null;
        if (setMo1453b == null) {
            setMo1453b = Sets2.m28321d();
        }
        setM28200c1.addAll(setMo1453b);
        if (this.f11962n.mo9753C()) {
            setM28200c1.addAll(Collections4.m28627p(StandardNames.f2733f, StandardNames.f2731d));
        }
        setM28200c1.addAll(m13284w().m12752a().m12738w().mo37779a(m13284w(), mo13185C()));
        return setM28200c1;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: o */
    public void mo13218o(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics3.m34267g(result, "result");
        Intrinsics3.m34267g(name, "name");
        m13284w().m12752a().m12738w().mo37785g(m13284w(), mo13185C(), name, result);
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: r */
    public void mo13223r(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics3.m34267g(result, "result");
        Intrinsics3.m34267g(name, "name");
        Collection<? extends SimpleFunctionDescriptor> collectionM11633e = DescriptorResolverUtils.m11633e(name, m13313S(name, mo13185C()), result, mo13185C(), m13284w().m12752a().m12718c(), m13284w().m12752a().m12726k().mo889a());
        Intrinsics3.m34266f(collectionM11633e, "resolveOverridesForStaticMembers(...)");
        result.addAll(collectionM11633e);
        if (this.f11962n.mo9753C()) {
            if (Intrinsics3.m34262b(name, StandardNames.f2733f)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM35154g = DescriptorFactory.m35154g(mo13185C());
                Intrinsics3.m34266f(simpleFunctionDescriptorM35154g, "createEnumValueOfMethod(...)");
                result.add(simpleFunctionDescriptorM35154g);
            } else if (Intrinsics3.m34262b(name, StandardNames.f2731d)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM35155h = DescriptorFactory.m35155h(mo13185C());
                Intrinsics3.m34266f(simpleFunctionDescriptorM35155h, "createEnumValuesMethod(...)");
                result.add(simpleFunctionDescriptorM35155h);
            }
        }
    }

    @Override // p228W7.LazyJavaStaticScope, p228W7.LazyJavaScope
    /* JADX INFO: renamed from: s */
    public void mo13225s(Name2 name, Collection<PropertyDescriptor2> result) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(result, "result");
        Set setM13310O = m13310O(mo13185C(), new LinkedHashSet(), new b(name));
        if (!result.isEmpty()) {
            Collection<? extends PropertyDescriptor2> collectionM11633e = DescriptorResolverUtils.m11633e(name, setM13310O, result, mo13185C(), m13284w().m12752a().m12718c(), m13284w().m12752a().m12726k().mo889a());
            Intrinsics3.m34266f(collectionM11633e, "resolveOverridesForStaticMembers(...)");
            result.addAll(collectionM11633e);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setM13310O) {
                PropertyDescriptor2 propertyDescriptor2M13312R = m13312R((PropertyDescriptor2) obj);
                Object arrayList = linkedHashMap.get(propertyDescriptor2M13312R);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(propertyDescriptor2M13312R, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionM11633e2 = DescriptorResolverUtils.m11633e(name, (Collection) ((Map.Entry) it.next()).getValue(), result, mo13185C(), m13284w().m12752a().m12718c(), m13284w().m12752a().m12726k().mo889a());
                Intrinsics3.m34266f(collectionM11633e2, "resolveOverridesForStaticMembers(...)");
                MutableCollections.m28640C(arrayList2, collectionM11633e2);
            }
            result.addAll(arrayList2);
        }
        if (this.f11962n.mo9753C() && Intrinsics3.m34262b(name, StandardNames.f2732e)) {
            collections.m7228a(result, DescriptorFactory.m35153f(mo13185C()));
        }
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: t */
    public Set<Name2> mo13227t(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Set<Name2> setM28200c1 = _Collections.m28200c1(m13286y().invoke().mo13135f());
        m13310O(mo13185C(), setM28200c1, c.f11966e);
        if (this.f11962n.mo9753C()) {
            setM28200c1.add(StandardNames.f2732e);
        }
        return setM28200c1;
    }

    /* JADX INFO: renamed from: W7.l$e */
    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class e extends DFS.b<ClassDescriptor, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ClassDescriptor f11968a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Set<R> f11969b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Function1<MemberScope3, Collection<R>> f11970c;

        /* JADX WARN: Multi-variable type inference failed */
        public e(ClassDescriptor classDescriptor, Set<R> set, Function1<? super MemberScope3, ? extends Collection<? extends R>> function1) {
            this.f11968a = classDescriptor;
            this.f11969b = set;
            this.f11970c = function1;
        }

        @Override // p109K8.DFS.d
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo6456a() {
            m13319e();
            return Unit.f31232a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p109K8.DFS.b, p109K8.DFS.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo6457c(ClassDescriptor current) {
            Intrinsics3.m34267g(current, "current");
            if (current == this.f11968a) {
                return true;
            }
            MemberScope3 memberScope3Mo4426O = current.mo4426O();
            Intrinsics3.m34266f(memberScope3Mo4426O, "getStaticScope(...)");
            if (!(memberScope3Mo4426O instanceof LazyJavaStaticScope)) {
                return true;
            }
            this.f11969b.addAll((Collection<? extends R>) ((Collection) this.f11970c.invoke(memberScope3Mo4426O)));
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m13319e() {
        }
    }
}
