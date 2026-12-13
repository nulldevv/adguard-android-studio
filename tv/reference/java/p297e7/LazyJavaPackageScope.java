package p297e7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope2;
import p071H7.storage4;
import p071H7.storage6;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p170S7.deserializationHelpers;
import p170S7.functions;
import p232Z6.LookupLocation2;
import p242a7.JavaClassFinder;
import p287d7.context6;
import p327h7.EnumC5523D;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5544u;
import p347j7.KotlinClassFinder;
import p347j7.KotlinClassFinder2;
import p347j7.KotlinJvmBinaryClass;
import p357k7.KotlinClassHeader;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Collections5;
import p386n6.Sets2;
import p407p7.JvmMetadataVersion;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p417q7.SpecialNames;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: e7.i, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaPackageScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaPackageScope extends LazyJavaStaticScope {

    /* JADX INFO: renamed from: n */
    public final InterfaceC5544u f13014n;

    /* JADX INFO: renamed from: o */
    public final LazyJavaPackageFragment f13015o;

    /* JADX INFO: renamed from: p */
    public final storage6<Set<String>> f13016p;

    /* JADX INFO: renamed from: q */
    public final storage4<a, ClassDescriptor> f13017q;

    /* JADX INFO: renamed from: e7.i$a */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Name2 f13018a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC5530g f13019b;

        public a(Name2 name, InterfaceC5530g interfaceC5530g) {
            Intrinsics.m19859f(name, "name");
            this.f13018a = name;
            this.f13019b = interfaceC5530g;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC5530g m14670a() {
            return this.f13019b;
        }

        /* JADX INFO: renamed from: b */
        public final Name2 m14671b() {
            return this.f13018a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.m19854a(this.f13018a, ((a) obj).f13018a);
        }

        public int hashCode() {
            return this.f13018a.hashCode();
        }
    }

    /* JADX INFO: renamed from: e7.i$b */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static abstract class b {

        /* JADX INFO: renamed from: e7.i$b$a */
        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final ClassDescriptor f13020a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClassDescriptor descriptor) {
                super(null);
                Intrinsics.m19859f(descriptor, "descriptor");
                this.f13020a = descriptor;
            }

            /* JADX INFO: renamed from: a */
            public final ClassDescriptor m14672a() {
                return this.f13020a;
            }
        }

        /* JADX INFO: renamed from: e7.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class C7797b extends b {

            /* JADX INFO: renamed from: a */
            public static final C7797b f13021a = new C7797b();

            public C7797b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: e7.i$b$c */
        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f13022a = new c();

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

    /* JADX INFO: renamed from: e7.i$c */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static final class c extends Lambda implements Function1<a, ClassDescriptor> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ context6 f13024i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(context6 context6Var) {
            super(1);
            this.f13024i = context6Var;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(a request) {
            Intrinsics.m19859f(request, "request");
            ClassId classId = new ClassId(LazyJavaPackageScope.this.mo14593C().mo5767d(), request.m14671b());
            KotlinClassFinder.a aVarMo7381b = request.m14670a() != null ? this.f13024i.m14412a().m14385j().mo7381b(request.m14670a(), LazyJavaPackageScope.this.m14667R()) : this.f13024i.m14412a().m14385j().mo7380a(classId, LazyJavaPackageScope.this.m14667R());
            KotlinJvmBinaryClass kotlinJvmBinaryClassM19012a = aVarMo7381b != null ? aVarMo7381b.m19012a() : null;
            ClassId classIdMo7378j = kotlinJvmBinaryClassM19012a != null ? kotlinJvmBinaryClassM19012a.mo7378j() : null;
            if (classIdMo7378j != null && (classIdMo7378j.m23559l() || classIdMo7378j.m23558k())) {
                return null;
            }
            b bVarM14669T = LazyJavaPackageScope.this.m14669T(kotlinJvmBinaryClassM19012a);
            if (bVarM14669T instanceof b.a) {
                return ((b.a) bVarM14669T).m14672a();
            }
            if (bVarM14669T instanceof b.c) {
                return null;
            }
            if (!(bVarM14669T instanceof b.C7797b)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC5530g interfaceC5530gM14670a = request.m14670a();
            if (interfaceC5530gM14670a == null) {
                JavaClassFinder javaClassFinderM14379d = this.f13024i.m14412a().m14379d();
                KotlinClassFinder.a.C7813a c7813a = aVarMo7381b instanceof KotlinClassFinder.a.C7813a ? (KotlinClassFinder.a.C7813a) aVarMo7381b : null;
                interfaceC5530gM14670a = javaClassFinderM14379d.mo7371b(new JavaClassFinder.a(classId, c7813a != null ? c7813a.m19013b() : null, null, 4, null));
            }
            InterfaceC5530g interfaceC5530g = interfaceC5530gM14670a;
            if ((interfaceC5530g != null ? interfaceC5530g.mo7745I() : null) != EnumC5523D.BINARY) {
                FqName fqNameMo7758d = interfaceC5530g != null ? interfaceC5530g.mo7758d() : null;
                if (fqNameMo7758d == null || fqNameMo7758d.m23564d() || !Intrinsics.m19854a(fqNameMo7758d.m23565e(), LazyJavaPackageScope.this.mo14593C().mo5767d())) {
                    return null;
                }
                LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(this.f13024i, LazyJavaPackageScope.this.mo14593C(), interfaceC5530g, null, 8, null);
                this.f13024i.m14412a().m14380e().mo8855a(lazyJavaClassDescriptor);
                return lazyJavaClassDescriptor;
            }
            throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + interfaceC5530g + "\nClassId: " + classId + "\nfindKotlinClass(JavaClass) = " + KotlinClassFinder2.m19015a(this.f13024i.m14412a().m14385j(), interfaceC5530g, LazyJavaPackageScope.this.m14667R()) + "\nfindKotlinClass(ClassId) = " + KotlinClassFinder2.m19016b(this.f13024i.m14412a().m14385j(), classId, LazyJavaPackageScope.this.m14667R()) + '\n');
        }
    }

    /* JADX INFO: renamed from: e7.i$d */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static final class d extends Lambda implements InterfaceC0107a<Set<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context6 f13025e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LazyJavaPackageScope f13026i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(context6 context6Var, LazyJavaPackageScope lazyJavaPackageScope) {
            super(0);
            this.f13025e = context6Var;
            this.f13026i = lazyJavaPackageScope;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke() {
            return this.f13025e.m14412a().m14379d().mo7370a(this.f13026i.mo14593C().mo5767d());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageScope(context6 c9, InterfaceC5544u jPackage, LazyJavaPackageFragment ownerDescriptor) {
        super(c9);
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(jPackage, "jPackage");
        Intrinsics.m19859f(ownerDescriptor, "ownerDescriptor");
        this.f13014n = jPackage;
        this.f13015o = ownerDescriptor;
        this.f13016p = c9.m14416e().mo2305d(new d(c9, this));
        this.f13017q = c9.m14416e().mo2310i(new c(c9));
    }

    /* JADX INFO: renamed from: O */
    public final ClassDescriptor m14664O(Name2 name2, InterfaceC5530g interfaceC5530g) {
        if (!SpecialNames.f19912a.m23604a(name2)) {
            return null;
        }
        Set<String> setInvoke = this.f13016p.invoke();
        if (interfaceC5530g != null || setInvoke == null || setInvoke.contains(name2.m23597e())) {
            return this.f13017q.invoke(new a(name2, interfaceC5530g));
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    public final ClassDescriptor m14665P(InterfaceC5530g javaClass) {
        Intrinsics.m19859f(javaClass, "javaClass");
        return m14664O(javaClass.getName(), javaClass);
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return m14664O(name, null);
    }

    /* JADX INFO: renamed from: R */
    public final JvmMetadataVersion m14667R() {
        return deserializationHelpers.m6170a(m14692w().m14412a().m14377b().m18963d().m1288g());
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public LazyJavaPackageFragment mo14593C() {
        return this.f13015o;
    }

    /* JADX INFO: renamed from: T */
    public final b m14669T(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (kotlinJvmBinaryClass == null) {
            return b.C7797b.f13021a;
        }
        if (kotlinJvmBinaryClass.mo7375b().m19763c() != KotlinClassHeader.a.CLASS) {
            return b.c.f13022a;
        }
        ClassDescriptor classDescriptorM18971l = m14692w().m14412a().m14377b().m18971l(kotlinJvmBinaryClass);
        return classDescriptorM18971l != null ? new b.a(classDescriptorM18971l) : b.C7797b.f13021a;
    }

    @Override // p297e7.LazyJavaScope, p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return Collections5.m22325m();
    }

    @Override // p297e7.LazyJavaScope, p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        MemberScope2.a aVar = MemberScope2.f295c;
        if (!kindFilter.m405a(aVar.m413e() | aVar.m411c())) {
            return Collections5.m22325m();
        }
        Collection<DeclarationDescriptor> collectionInvoke = m14691v().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            DeclarationDescriptor declarationDescriptor = (DeclarationDescriptor) obj;
            if (declarationDescriptor instanceof ClassDescriptor) {
                Name2 name = ((ClassDescriptor) declarationDescriptor).getName();
                Intrinsics.m19858e(name, "getName(...)");
                if (nameFilter.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: l */
    public Set<Name2> mo14621l(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        if (!kindFilter.m405a(MemberScope2.f295c.m413e())) {
            return Sets2.m22029d();
        }
        Set<String> setInvoke = this.f13016p.invoke();
        if (setInvoke != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(Name2.m23594j((String) it.next()));
            }
            return hashSet;
        }
        InterfaceC5544u interfaceC5544u = this.f13014n;
        if (function1 == null) {
            function1 = functions.m6173a();
        }
        Collection<InterfaceC5530g> collectionMo7800s = interfaceC5544u.mo7800s(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC5530g interfaceC5530g : collectionMo7800s) {
            Name2 name = interfaceC5530g.mo7745I() == EnumC5523D.SOURCE ? null : interfaceC5530g.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: n */
    public Set<Name2> mo14624n(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        return Sets2.m22029d();
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: p */
    public DeclaredMemberIndex2 mo14628p() {
        return DeclaredMemberIndex2.a.f12936a;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: r */
    public void mo14631r(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics.m19859f(result, "result");
        Intrinsics.m19859f(name, "name");
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: t */
    public Set<Name2> mo14635t(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        return Sets2.m22029d();
    }
}
