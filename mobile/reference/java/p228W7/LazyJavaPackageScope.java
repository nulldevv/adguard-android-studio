package p228W7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p109K8.deserializationHelpers;
import p109K8.functions;
import p178R7.LookupLocation2;
import p188S7.JavaClassFinder;
import p218V7.context4;
import p258Z7.EnumC2674D;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2695u;
import p284b8.KotlinClassFinder;
import p284b8.KotlinClassFinder2;
import p284b8.KotlinJvmBinaryClass;
import p295c8.KotlinClassHeader;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.Sets2;
import p357h8.JvmMetadataVersion;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p368i8.SpecialNames;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope2;
import p553z8.storage4;
import p553z8.storage6;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W7.i, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaPackageScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaPackageScope extends LazyJavaStaticScope {

    /* JADX INFO: renamed from: n */
    public final InterfaceC2695u f11912n;

    /* JADX INFO: renamed from: o */
    public final LazyJavaPackageFragment f11913o;

    /* JADX INFO: renamed from: p */
    public final storage6<Set<String>> f11914p;

    /* JADX INFO: renamed from: q */
    public final storage4<a, ClassDescriptor> f11915q;

    /* JADX INFO: renamed from: W7.i$a */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Name2 f11916a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC2681g f11917b;

        public a(Name2 name, InterfaceC2681g interfaceC2681g) {
            Intrinsics3.m34267g(name, "name");
            this.f11916a = name;
            this.f11917b = interfaceC2681g;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2681g m13262a() {
            return this.f11917b;
        }

        /* JADX INFO: renamed from: b */
        public final Name2 m13263b() {
            return this.f11916a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics3.m34262b(this.f11916a, ((a) obj).f11916a);
        }

        public int hashCode() {
            return this.f11916a.hashCode();
        }
    }

    /* JADX INFO: renamed from: W7.i$b */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static abstract class b {

        /* JADX INFO: renamed from: W7.i$b$a */
        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final ClassDescriptor f11918a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClassDescriptor descriptor) {
                super(null);
                Intrinsics3.m34267g(descriptor, "descriptor");
                this.f11918a = descriptor;
            }

            /* JADX INFO: renamed from: a */
            public final ClassDescriptor m13264a() {
                return this.f11918a;
            }
        }

        /* JADX INFO: renamed from: W7.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class C11008b extends b {

            /* JADX INFO: renamed from: a */
            public static final C11008b f11919a = new C11008b();

            public C11008b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: W7.i$b$c */
        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f11920a = new c();

            public c() {
                super(null);
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: W7.i$c */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static final class c extends Lambda implements Function1<a, ClassDescriptor> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ context4 f11922i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(context4 context4Var) {
            super(1);
            this.f11922i = context4Var;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(a request) {
            Intrinsics3.m34267g(request, "request");
            ClassId classId = new ClassId(LazyJavaPackageScope.this.mo13185C().mo6879d(), request.m13263b());
            KotlinClassFinder.a aVarMo9311a = request.m13262a() != null ? this.f11922i.m12752a().m12725j().mo9311a(request.m13262a(), LazyJavaPackageScope.this.m13259R()) : this.f11922i.m12752a().m12725j().mo9312b(classId, LazyJavaPackageScope.this.m13259R());
            KotlinJvmBinaryClass kotlinJvmBinaryClassM15855a = aVarMo9311a != null ? aVarMo9311a.m15855a() : null;
            ClassId classIdMo9309j = kotlinJvmBinaryClassM15855a != null ? kotlinJvmBinaryClassM15855a.mo9309j() : null;
            if (classIdMo9309j != null && (classIdMo9309j.m29862l() || classIdMo9309j.m29861k())) {
                return null;
            }
            b bVarM13261T = LazyJavaPackageScope.this.m13261T(kotlinJvmBinaryClassM15855a);
            if (bVarM13261T instanceof b.a) {
                return ((b.a) bVarM13261T).m13264a();
            }
            if (bVarM13261T instanceof b.c) {
                return null;
            }
            if (!(bVarM13261T instanceof b.C11008b)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC2681g interfaceC2681gM13262a = request.m13262a();
            if (interfaceC2681gM13262a == null) {
                JavaClassFinder javaClassFinderM12719d = this.f11922i.m12752a().m12719d();
                KotlinClassFinder.a.C11092a c11092a = aVarMo9311a instanceof KotlinClassFinder.a.C11092a ? (KotlinClassFinder.a.C11092a) aVarMo9311a : null;
                interfaceC2681gM13262a = javaClassFinderM12719d.mo9301a(new JavaClassFinder.a(classId, c11092a != null ? c11092a.m15856b() : null, null, 4, null));
            }
            InterfaceC2681g interfaceC2681g = interfaceC2681gM13262a;
            if ((interfaceC2681g != null ? interfaceC2681g.mo9756I() : null) != EnumC2674D.BINARY) {
                FqName fqNameMo9769d = interfaceC2681g != null ? interfaceC2681g.mo9769d() : null;
                if (fqNameMo9769d == null || fqNameMo9769d.m29867d() || !Intrinsics3.m34262b(fqNameMo9769d.m29868e(), LazyJavaPackageScope.this.mo13185C().mo6879d())) {
                    return null;
                }
                LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(this.f11922i, LazyJavaPackageScope.this.mo13185C(), interfaceC2681g, null, 8, null);
                this.f11922i.m12752a().m12720e().mo10984a(lazyJavaClassDescriptor);
                return lazyJavaClassDescriptor;
            }
            throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + interfaceC2681g + "\nClassId: " + classId + "\nfindKotlinClass(JavaClass) = " + KotlinClassFinder2.m15858a(this.f11922i.m12752a().m12725j(), interfaceC2681g, LazyJavaPackageScope.this.m13259R()) + "\nfindKotlinClass(ClassId) = " + KotlinClassFinder2.m15859b(this.f11922i.m12752a().m12725j(), classId, LazyJavaPackageScope.this.m13259R()) + '\n');
        }
    }

    /* JADX INFO: renamed from: W7.i$d */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static final class d extends Lambda implements InterfaceC10177a<Set<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context4 f11923e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LazyJavaPackageScope f11924i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(context4 context4Var, LazyJavaPackageScope lazyJavaPackageScope) {
            super(0);
            this.f11923e = context4Var;
            this.f11924i = lazyJavaPackageScope;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke() {
            return this.f11923e.m12752a().m12719d().mo9302b(this.f11924i.mo13185C().mo6879d());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageScope(context4 c10, InterfaceC2695u jPackage, LazyJavaPackageFragment ownerDescriptor) {
        super(c10);
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(jPackage, "jPackage");
        Intrinsics3.m34267g(ownerDescriptor, "ownerDescriptor");
        this.f11912n = jPackage;
        this.f11913o = ownerDescriptor;
        this.f11914p = c10.m12756e().mo40844a(new d(c10, this));
        this.f11915q = c10.m12756e().mo40852i(new c(c10));
    }

    /* JADX INFO: renamed from: O */
    public final ClassDescriptor m13256O(Name2 name2, InterfaceC2681g interfaceC2681g) {
        if (!SpecialNames.f33774a.m29907a(name2)) {
            return null;
        }
        Set<String> setInvoke = this.f11914p.invoke();
        if (interfaceC2681g != null || setInvoke == null || setInvoke.contains(name2.m29900d())) {
            return this.f11915q.invoke(new a(name2, interfaceC2681g));
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    public final ClassDescriptor m13257P(InterfaceC2681g javaClass) {
        Intrinsics3.m34267g(javaClass, "javaClass");
        return m13256O(javaClass.getName(), javaClass);
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return m13256O(name, null);
    }

    /* JADX INFO: renamed from: R */
    public final JvmMetadataVersion m13259R() {
        return deserializationHelpers.m7244a(m13284w().m12752a().m12717b().m15803d().m39652g());
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public LazyJavaPackageFragment mo13185C() {
        return this.f11913o;
    }

    /* JADX INFO: renamed from: T */
    public final b m13261T(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (kotlinJvmBinaryClass == null) {
            return b.C11008b.f11919a;
        }
        if (kotlinJvmBinaryClass.mo9306b().m16393c() != KotlinClassHeader.a.CLASS) {
            return b.c.f11920a;
        }
        ClassDescriptor classDescriptorM15811l = m13284w().m12752a().m12717b().m15811l(kotlinJvmBinaryClass);
        return classDescriptorM15811l != null ? new b.a(classDescriptorM15811l) : b.C11008b.f11919a;
    }

    @Override // p228W7.LazyJavaScope, p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return Collections4.m28624m();
    }

    @Override // p228W7.LazyJavaScope, p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        MemberScope2.a aVar = MemberScope2.f40012c;
        if (!kindFilter.m38196a(aVar.m38204e() | aVar.m38202c())) {
            return Collections4.m28624m();
        }
        Collection<DeclarationDescriptor> collectionInvoke = m13283v().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            DeclarationDescriptor declarationDescriptor = (DeclarationDescriptor) obj;
            if (declarationDescriptor instanceof ClassDescriptor) {
                Name2 name = ((ClassDescriptor) declarationDescriptor).getName();
                Intrinsics3.m34266f(name, "getName(...)");
                if (nameFilter.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: l */
    public Set<Name2> mo13213l(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        if (!kindFilter.m38196a(MemberScope2.f40012c.m38204e())) {
            return Sets2.m28321d();
        }
        Set<String> setInvoke = this.f11914p.invoke();
        if (setInvoke != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(Name2.m29897j((String) it.next()));
            }
            return hashSet;
        }
        InterfaceC2695u interfaceC2695u = this.f11912n;
        if (function1 == null) {
            function1 = functions.m7247a();
        }
        Collection<InterfaceC2681g> collectionMo9811s = interfaceC2695u.mo9811s(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC2681g interfaceC2681g : collectionMo9811s) {
            Name2 name = interfaceC2681g.mo9756I() == EnumC2674D.SOURCE ? null : interfaceC2681g.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: n */
    public Set<Name2> mo13216n(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        return Sets2.m28321d();
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: p */
    public DeclaredMemberIndex2 mo13220p() {
        return DeclaredMemberIndex2.a.f11834a;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: r */
    public void mo13223r(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics3.m34267g(result, "result");
        Intrinsics3.m34267g(name, "name");
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: t */
    public Set<Name2> mo13227t(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        return Sets2.m28321d();
    }
}
