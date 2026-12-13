package p228W7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p008A7.KProperty4;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.ClassifierDescriptorWithTypeParameters;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p099J8.scopeUtils;
import p168Q7.utils4;
import p178R7.LookupLocation2;
import p218V7.context4;
import p258Z7.InterfaceC2695u;
import p284b8.KotlinJvmBinaryClass;
import p334f7.MutableCollections;
import p334f7.Sets2;
import p334f7._Arrays;
import p368i8.Name2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope2;
import p489t8.MemberScope3;
import p489t8.MemberScope4;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W7.d, reason: use source file name */
/* JADX INFO: compiled from: JvmPackageScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmPackageScope implements MemberScope3 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f11835f = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: b */
    public final context4 f11836b;

    /* JADX INFO: renamed from: c */
    public final LazyJavaPackageFragment f11837c;

    /* JADX INFO: renamed from: d */
    public final LazyJavaPackageScope f11838d;

    /* JADX INFO: renamed from: e */
    public final storage5 f11839e;

    /* JADX INFO: renamed from: W7.d$a */
    /* JADX INFO: compiled from: JvmPackageScope.kt */
    public static final class a extends Lambda implements InterfaceC10177a<MemberScope3[]> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MemberScope3[] invoke() {
            Collection<KotlinJvmBinaryClass> collectionValues = JvmPackageScope.this.f11837c.m13250K0().values();
            JvmPackageScope jvmPackageScope = JvmPackageScope.this;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                MemberScope3 memberScope3M15801b = jvmPackageScope.f11836b.m12752a().m12717b().m15801b(jvmPackageScope.f11837c, (KotlinJvmBinaryClass) it.next());
                if (memberScope3M15801b != null) {
                    arrayList.add(memberScope3M15801b);
                }
            }
            return (MemberScope3[]) scopeUtils.m6999b(arrayList).toArray(new MemberScope3[0]);
        }
    }

    public JvmPackageScope(context4 c10, InterfaceC2695u jPackage, LazyJavaPackageFragment packageFragment) {
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(jPackage, "jPackage");
        Intrinsics3.m34267g(packageFragment, "packageFragment");
        this.f11836b = c10;
        this.f11837c = packageFragment;
        this.f11838d = new LazyJavaPackageScope(c10, jPackage, packageFragment);
        this.f11839e = c10.m12756e().mo40849f(new a());
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        m13143l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f11838d;
        MemberScope3[] memberScope3ArrM13142k = m13142k();
        Collection<? extends PropertyDescriptor2> collectionMo1452a = lazyJavaPackageScope.mo1452a(name, location);
        int length = memberScope3ArrM13142k.length;
        int i10 = 0;
        Collection collection = collectionMo1452a;
        while (i10 < length) {
            Collection collectionM6998a = scopeUtils.m6998a(collection, memberScope3ArrM13142k[i10].mo1452a(name, location));
            i10++;
            collection = collectionM6998a;
        }
        return collection == null ? Sets2.m28321d() : collection;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        MemberScope3[] memberScope3ArrM13142k = m13142k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope3 memberScope3 : memberScope3ArrM13142k) {
            MutableCollections.m28640C(linkedHashSet, memberScope3.mo1453b());
        }
        linkedHashSet.addAll(this.f11838d.mo1453b());
        return linkedHashSet;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        m13143l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f11838d;
        MemberScope3[] memberScope3ArrM13142k = m13142k();
        Collection<? extends SimpleFunctionDescriptor> collectionMo1454c = lazyJavaPackageScope.mo1454c(name, location);
        int length = memberScope3ArrM13142k.length;
        int i10 = 0;
        Collection collection = collectionMo1454c;
        while (i10 < length) {
            Collection collectionM6998a = scopeUtils.m6998a(collection, memberScope3ArrM13142k[i10].mo1454c(name, location));
            i10++;
            collection = collectionM6998a;
        }
        return collection == null ? Sets2.m28321d() : collection;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        MemberScope3[] memberScope3ArrM13142k = m13142k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope3 memberScope3 : memberScope3ArrM13142k) {
            MutableCollections.m28640C(linkedHashSet, memberScope3.mo1455d());
        }
        linkedHashSet.addAll(this.f11838d.mo1455d());
        return linkedHashSet;
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        m13143l(name, location);
        ClassDescriptor classDescriptorM13258Q = this.f11838d.mo1456e(name, location);
        if (classDescriptorM13258Q != null) {
            return classDescriptorM13258Q;
        }
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope3 memberScope3 : m13142k()) {
            ClassifierDescriptor classifierDescriptorMo1456e = memberScope3.mo1456e(name, location);
            if (classifierDescriptorMo1456e != null) {
                if (!(classifierDescriptorMo1456e instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters) classifierDescriptorMo1456e).mo1436J()) {
                    return classifierDescriptorMo1456e;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorMo1456e;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        Set<Name2> setM38220a = MemberScope4.m38220a(_Arrays.m28516x(m13142k()));
        if (setM38220a == null) {
            return null;
        }
        setM38220a.addAll(this.f11838d.mo1457f());
        return setM38220a;
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        LazyJavaPackageScope lazyJavaPackageScope = this.f11838d;
        MemberScope3[] memberScope3ArrM13142k = m13142k();
        Collection<DeclarationDescriptor> collectionMo1458g = lazyJavaPackageScope.mo1458g(kindFilter, nameFilter);
        for (MemberScope3 memberScope3 : memberScope3ArrM13142k) {
            collectionMo1458g = scopeUtils.m6998a(collectionMo1458g, memberScope3.mo1458g(kindFilter, nameFilter));
        }
        return collectionMo1458g == null ? Sets2.m28321d() : collectionMo1458g;
    }

    /* JADX INFO: renamed from: j */
    public final LazyJavaPackageScope m13141j() {
        return this.f11838d;
    }

    /* JADX INFO: renamed from: k */
    public final MemberScope3[] m13142k() {
        return (MemberScope3[]) storage7.m40888a(this.f11839e, this, f11835f[0]);
    }

    /* JADX INFO: renamed from: l */
    public void m13143l(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        utils4.m10249b(this.f11836b.m12752a().m12727l(), location, this.f11837c, name);
    }

    public String toString() {
        return "scope for " + this.f11837c;
    }
}
