package p297e7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope2;
import p017B7.MemberScope3;
import p017B7.MemberScope4;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.ClassifierDescriptorWithTypeParameters;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p161R7.scopeUtils;
import p223Y6.utils4;
import p232Z6.LookupLocation2;
import p287d7.context6;
import p327h7.InterfaceC5544u;
import p347j7.KotlinJvmBinaryClass;
import p386n6.MutableCollections;
import p386n6.Sets2;
import p386n6._Arrays;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: e7.d, reason: use source file name */
/* JADX INFO: compiled from: JvmPackageScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmPackageScope implements MemberScope3 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f12937f = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: b */
    public final context6 f12938b;

    /* JADX INFO: renamed from: c */
    public final LazyJavaPackageFragment f12939c;

    /* JADX INFO: renamed from: d */
    public final LazyJavaPackageScope f12940d;

    /* JADX INFO: renamed from: e */
    public final storage5 f12941e;

    /* JADX INFO: renamed from: e7.d$a */
    /* JADX INFO: compiled from: JvmPackageScope.kt */
    public static final class a extends Lambda implements InterfaceC0107a<MemberScope3[]> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MemberScope3[] invoke() {
            Collection<KotlinJvmBinaryClass> collectionValues = JvmPackageScope.this.f12939c.m14658K0().values();
            JvmPackageScope jvmPackageScope = JvmPackageScope.this;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                MemberScope3 memberScope3M18961b = jvmPackageScope.f12938b.m14412a().m14377b().m18961b(jvmPackageScope.f12939c, (KotlinJvmBinaryClass) it.next());
                if (memberScope3M18961b != null) {
                    arrayList.add(memberScope3M18961b);
                }
            }
            return (MemberScope3[]) scopeUtils.m5878b(arrayList).toArray(new MemberScope3[0]);
        }
    }

    public JvmPackageScope(context6 c9, InterfaceC5544u jPackage, LazyJavaPackageFragment packageFragment) {
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(jPackage, "jPackage");
        Intrinsics.m19859f(packageFragment, "packageFragment");
        this.f12938b = c9;
        this.f12939c = packageFragment;
        this.f12940d = new LazyJavaPackageScope(c9, jPackage, packageFragment);
        this.f12941e = c9.m14416e().mo2302a(new a());
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        m14551l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f12940d;
        MemberScope3[] memberScope3ArrM14550k = m14550k();
        Collection<? extends SimpleFunctionDescriptor> collectionMo382a = lazyJavaPackageScope.mo382a(name, location);
        int length = memberScope3ArrM14550k.length;
        int i9 = 0;
        Collection collection = collectionMo382a;
        while (i9 < length) {
            Collection collectionM5877a = scopeUtils.m5877a(collection, memberScope3ArrM14550k[i9].mo382a(name, location));
            i9++;
            collection = collectionM5877a;
        }
        return collection == null ? Sets2.m22029d() : collection;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        MemberScope3[] memberScope3ArrM14550k = m14550k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope3 memberScope3 : memberScope3ArrM14550k) {
            MutableCollections.m22341C(linkedHashSet, memberScope3.mo383b());
        }
        linkedHashSet.addAll(this.f12940d.mo383b());
        return linkedHashSet;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        m14551l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f12940d;
        MemberScope3[] memberScope3ArrM14550k = m14550k();
        Collection<? extends PropertyDescriptor2> collectionMo384c = lazyJavaPackageScope.mo384c(name, location);
        int length = memberScope3ArrM14550k.length;
        int i9 = 0;
        Collection collection = collectionMo384c;
        while (i9 < length) {
            Collection collectionM5877a = scopeUtils.m5877a(collection, memberScope3ArrM14550k[i9].mo384c(name, location));
            i9++;
            collection = collectionM5877a;
        }
        return collection == null ? Sets2.m22029d() : collection;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        MemberScope3[] memberScope3ArrM14550k = m14550k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope3 memberScope3 : memberScope3ArrM14550k) {
            MutableCollections.m22341C(linkedHashSet, memberScope3.mo385d());
        }
        linkedHashSet.addAll(this.f12940d.mo385d());
        return linkedHashSet;
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        m14551l(name, location);
        ClassDescriptor classDescriptorM14666Q = this.f12940d.mo386e(name, location);
        if (classDescriptorM14666Q != null) {
            return classDescriptorM14666Q;
        }
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope3 memberScope3 : m14550k()) {
            ClassifierDescriptor classifierDescriptorMo386e = memberScope3.mo386e(name, location);
            if (classifierDescriptorMo386e != null) {
                if (!(classifierDescriptorMo386e instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters) classifierDescriptorMo386e).mo1790I()) {
                    return classifierDescriptorMo386e;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorMo386e;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        Set<Name2> setM432a = MemberScope4.m432a(_Arrays.m22217x(m14550k()));
        if (setM432a == null) {
            return null;
        }
        setM432a.addAll(this.f12940d.mo387f());
        return setM432a;
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        LazyJavaPackageScope lazyJavaPackageScope = this.f12940d;
        MemberScope3[] memberScope3ArrM14550k = m14550k();
        Collection<DeclarationDescriptor> collectionMo388g = lazyJavaPackageScope.mo388g(kindFilter, nameFilter);
        for (MemberScope3 memberScope3 : memberScope3ArrM14550k) {
            collectionMo388g = scopeUtils.m5877a(collectionMo388g, memberScope3.mo388g(kindFilter, nameFilter));
        }
        return collectionMo388g == null ? Sets2.m22029d() : collectionMo388g;
    }

    /* JADX INFO: renamed from: j */
    public final LazyJavaPackageScope m14549j() {
        return this.f12940d;
    }

    /* JADX INFO: renamed from: k */
    public final MemberScope3[] m14550k() {
        return (MemberScope3[]) storage7.m2346a(this.f12941e, this, f12937f[0]);
    }

    /* JADX INFO: renamed from: l */
    public void m14551l(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        utils4.m8299b(this.f12938b.m14412a().m14387l(), location, this.f12939c, name);
    }

    public String toString() {
        return "scope for " + this.f12939c;
    }
}
