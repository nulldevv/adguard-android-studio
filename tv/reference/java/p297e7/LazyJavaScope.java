package p297e7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope;
import p017B7.MemberScope2;
import p017B7.MemberScope3;
import p017B7.MemberScopeImpl;
import p071H7.storage3;
import p071H7.storage4;
import p071H7.storage5;
import p071H7.storage6;
import p071H7.storage7;
import p079I6.KProperty4;
import p080I7.KotlinType2;
import p080I7.TypeUsage;
import p080I7.TypeUtils;
import p133O6.KotlinBuiltIns;
import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p160R6.VariableDescriptor;
import p169S6.Annotations3;
import p170S7.collections;
import p187U6.PropertyDescriptorImpl;
import p187U6.ValueParameterDescriptorImpl;
import p232Z6.LookupLocation2;
import p232Z6.LookupLocation3;
import p242a7.utils5;
import p266c7.JavaMethodDescriptor;
import p266c7.JavaPropertyDescriptor;
import p287d7.LazyJavaAnnotations2;
import p287d7.context3;
import p287d7.context6;
import p307f7.JavaTypeAttributes;
import p307f7.JavaTypeAttributes2;
import p327h7.InterfaceC5521B;
import p327h7.InterfaceC5537n;
import p327h7.InterfaceC5541r;
import p327h7.InterfaceC5548y;
import p327h7.javaTypes3;
import p327h7.javaTypes6;
import p347j7.methodSignatureMapping4;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.IndexedValue;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p386n6._Collections;
import p417q7.Name2;
import p457u7.DescriptorFactory;
import p457u7.DescriptorUtils;
import p457u7.overridingUtils;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: e7.j, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LazyJavaScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ KProperty4<Object>[] f13027m = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b */
    public final context6 f13028b;

    /* JADX INFO: renamed from: c */
    public final LazyJavaScope f13029c;

    /* JADX INFO: renamed from: d */
    public final storage5<Collection<DeclarationDescriptor>> f13030d;

    /* JADX INFO: renamed from: e */
    public final storage5<DeclaredMemberIndex2> f13031e;

    /* JADX INFO: renamed from: f */
    public final storage3<Name2, Collection<SimpleFunctionDescriptor>> f13032f;

    /* JADX INFO: renamed from: g */
    public final storage4<Name2, PropertyDescriptor2> f13033g;

    /* JADX INFO: renamed from: h */
    public final storage3<Name2, Collection<SimpleFunctionDescriptor>> f13034h;

    /* JADX INFO: renamed from: i */
    public final storage5 f13035i;

    /* JADX INFO: renamed from: j */
    public final storage5 f13036j;

    /* JADX INFO: renamed from: k */
    public final storage5 f13037k;

    /* JADX INFO: renamed from: l */
    public final storage3<Name2, List<PropertyDescriptor2>> f13038l;

    /* JADX INFO: renamed from: e7.j$a */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final KotlinType2 f13039a;

        /* JADX INFO: renamed from: b */
        public final KotlinType2 f13040b;

        /* JADX INFO: renamed from: c */
        public final List<ValueParameterDescriptor> f13041c;

        /* JADX INFO: renamed from: d */
        public final List<TypeParameterDescriptor> f13042d;

        /* JADX INFO: renamed from: e */
        public final boolean f13043e;

        /* JADX INFO: renamed from: f */
        public final List<String> f13044f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(KotlinType2 returnType, KotlinType2 kotlinType2, List<? extends ValueParameterDescriptor> valueParameters, List<? extends TypeParameterDescriptor> typeParameters, boolean z9, List<String> errors) {
            Intrinsics.m19859f(returnType, "returnType");
            Intrinsics.m19859f(valueParameters, "valueParameters");
            Intrinsics.m19859f(typeParameters, "typeParameters");
            Intrinsics.m19859f(errors, "errors");
            this.f13039a = returnType;
            this.f13040b = kotlinType2;
            this.f13041c = valueParameters;
            this.f13042d = typeParameters;
            this.f13043e = z9;
            this.f13044f = errors;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m14695a() {
            return this.f13044f;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m14696b() {
            return this.f13043e;
        }

        /* JADX INFO: renamed from: c */
        public final KotlinType2 m14697c() {
            return this.f13040b;
        }

        /* JADX INFO: renamed from: d */
        public final KotlinType2 m14698d() {
            return this.f13039a;
        }

        /* JADX INFO: renamed from: e */
        public final List<TypeParameterDescriptor> m14699e() {
            return this.f13042d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m19854a(this.f13039a, aVar.f13039a) && Intrinsics.m19854a(this.f13040b, aVar.f13040b) && Intrinsics.m19854a(this.f13041c, aVar.f13041c) && Intrinsics.m19854a(this.f13042d, aVar.f13042d) && this.f13043e == aVar.f13043e && Intrinsics.m19854a(this.f13044f, aVar.f13044f);
        }

        /* JADX INFO: renamed from: f */
        public final List<ValueParameterDescriptor> m14700f() {
            return this.f13041c;
        }

        public int hashCode() {
            int iHashCode = this.f13039a.hashCode() * 31;
            KotlinType2 kotlinType2 = this.f13040b;
            return ((((((((iHashCode + (kotlinType2 == null ? 0 : kotlinType2.hashCode())) * 31) + this.f13041c.hashCode()) * 31) + this.f13042d.hashCode()) * 31) + Boolean.hashCode(this.f13043e)) * 31) + this.f13044f.hashCode();
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.f13039a + ", receiverType=" + this.f13040b + ", valueParameters=" + this.f13041c + ", typeParameters=" + this.f13042d + ", hasStableParameterNames=" + this.f13043e + ", errors=" + this.f13044f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: e7.j$b */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<ValueParameterDescriptor> f13045a;

        /* JADX INFO: renamed from: b */
        public final boolean f13046b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends ValueParameterDescriptor> descriptors, boolean z9) {
            Intrinsics.m19859f(descriptors, "descriptors");
            this.f13045a = descriptors;
            this.f13046b = z9;
        }

        /* JADX INFO: renamed from: a */
        public final List<ValueParameterDescriptor> m14701a() {
            return this.f13045a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m14702b() {
            return this.f13046b;
        }
    }

    /* JADX INFO: renamed from: e7.j$c */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class c extends Lambda implements InterfaceC0107a<Collection<? extends DeclarationDescriptor>> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<DeclarationDescriptor> invoke() {
            return LazyJavaScope.this.m14688m(MemberScope2.f307o, MemberScope3.f332a.m430a());
        }
    }

    /* JADX INFO: renamed from: e7.j$d */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class d extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return LazyJavaScope.this.mo14621l(MemberScope2.f312t, null);
        }
    }

    /* JADX INFO: renamed from: e7.j$e */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class e extends Lambda implements Function1<Name2, PropertyDescriptor2> {
        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor2 invoke(Name2 name) {
            Intrinsics.m19859f(name, "name");
            if (LazyJavaScope.this.m14680B() != null) {
                return (PropertyDescriptor2) LazyJavaScope.this.m14680B().f13033g.invoke(name);
            }
            InterfaceC5537n interfaceC5537nMo14540c = LazyJavaScope.this.m14694y().invoke().mo14540c(name);
            if (interfaceC5537nMo14540c == null || interfaceC5537nMo14540c.mo7786G()) {
                return null;
            }
            return LazyJavaScope.this.m14685J(interfaceC5537nMo14540c);
        }
    }

    /* JADX INFO: renamed from: e7.j$f */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class f extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 name) {
            Intrinsics.m19859f(name, "name");
            if (LazyJavaScope.this.m14680B() != null) {
                return (Collection) LazyJavaScope.this.m14680B().f13032f.invoke(name);
            }
            ArrayList arrayList = new ArrayList();
            for (InterfaceC5541r interfaceC5541r : LazyJavaScope.this.m14694y().invoke().mo14538a(name)) {
                JavaMethodDescriptor javaMethodDescriptorM14684I = LazyJavaScope.this.m14684I(interfaceC5541r);
                if (LazyJavaScope.this.mo14598G(javaMethodDescriptorM14684I)) {
                    LazyJavaScope.this.m14692w().m14412a().m14383h().mo10054c(interfaceC5541r, javaMethodDescriptorM14684I);
                    arrayList.add(javaMethodDescriptorM14684I);
                }
            }
            LazyJavaScope.this.mo14626o(arrayList, name);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: e7.j$g */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class g extends Lambda implements InterfaceC0107a<DeclaredMemberIndex2> {
        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DeclaredMemberIndex2 invoke() {
            return LazyJavaScope.this.mo14628p();
        }
    }

    /* JADX INFO: renamed from: e7.j$h */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class h extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {
        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return LazyJavaScope.this.mo14624n(MemberScope2.f314v, null);
        }
    }

    /* JADX INFO: renamed from: e7.j$i */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class i extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public i() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 name) {
            Intrinsics.m19859f(name, "name");
            LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) LazyJavaScope.this.f13032f.invoke(name));
            LazyJavaScope.this.m14687L(linkedHashSet);
            LazyJavaScope.this.mo14631r(linkedHashSet, name);
            return _Collections.m21902Z0(LazyJavaScope.this.m14692w().m14412a().m14393r().m15746g(LazyJavaScope.this.m14692w(), linkedHashSet));
        }
    }

    /* JADX INFO: renamed from: e7.j$j */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class j extends Lambda implements Function1<Name2, List<? extends PropertyDescriptor2>> {
        public j() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PropertyDescriptor2> invoke(Name2 name) {
            Intrinsics.m19859f(name, "name");
            ArrayList arrayList = new ArrayList();
            collections.m6154a(arrayList, LazyJavaScope.this.f13033g.invoke(name));
            LazyJavaScope.this.mo14633s(name, arrayList);
            return DescriptorUtils.m25325t(LazyJavaScope.this.mo14593C()) ? _Collections.m21902Z0(arrayList) : _Collections.m21902Z0(LazyJavaScope.this.m14692w().m14412a().m14393r().m15746g(LazyJavaScope.this.m14692w(), arrayList));
        }
    }

    /* JADX INFO: renamed from: e7.j$k */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class k extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {
        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return LazyJavaScope.this.mo14635t(MemberScope2.f315w, null);
        }
    }

    /* JADX INFO: renamed from: e7.j$l */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class l extends Lambda implements InterfaceC0107a<storage6<? extends AbstractC7384g<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC5537n f13057i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref3<PropertyDescriptorImpl> f13058j;

        /* JADX INFO: renamed from: e7.j$l$a */
        /* JADX INFO: compiled from: LazyJavaScope.kt */
        public static final class a extends Lambda implements InterfaceC0107a<AbstractC7384g<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LazyJavaScope f13059e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC5537n f13060i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref3<PropertyDescriptorImpl> f13061j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyJavaScope lazyJavaScope, InterfaceC5537n interfaceC5537n, Ref3<PropertyDescriptorImpl> ref3) {
                super(0);
                this.f13059e = lazyJavaScope;
                this.f13060i = interfaceC5537n;
                this.f13061j = ref3;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC7384g<?> invoke() {
                return this.f13059e.m14692w().m14412a().m14382g().mo10051a(this.f13060i, this.f13061j.f16745e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC5537n interfaceC5537n, Ref3<PropertyDescriptorImpl> ref3) {
            super(0);
            this.f13057i = interfaceC5537n;
            this.f13058j = ref3;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final storage6<AbstractC7384g<?>> invoke() {
            return LazyJavaScope.this.m14692w().m14416e().mo2305d(new a(LazyJavaScope.this, this.f13057i, this.f13058j));
        }
    }

    /* JADX INFO: renamed from: e7.j$m */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class m extends Lambda implements Function1<SimpleFunctionDescriptor, CallableDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final m f13062e = new m();

        public m() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallableDescriptor invoke(SimpleFunctionDescriptor selectMostSpecificInEachOverridableGroup) {
            Intrinsics.m19859f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    public /* synthetic */ LazyJavaScope(context6 context6Var, LazyJavaScope lazyJavaScope, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context6Var, (i9 & 2) != 0 ? null : lazyJavaScope);
    }

    /* JADX INFO: renamed from: A */
    public final Set<Name2> m14679A() {
        return (Set) storage7.m2346a(this.f13035i, this, f13027m[0]);
    }

    /* JADX INFO: renamed from: B */
    public final LazyJavaScope m14680B() {
        return this.f13029c;
    }

    /* JADX INFO: renamed from: C */
    public abstract DeclarationDescriptor mo14593C();

    /* JADX INFO: renamed from: D */
    public final Set<Name2> m14681D() {
        return (Set) storage7.m2346a(this.f13036j, this, f13027m[1]);
    }

    /* JADX INFO: renamed from: E */
    public final KotlinType2 m14682E(InterfaceC5537n interfaceC5537n) {
        KotlinType2 kotlinType2M14959o = this.f13028b.m14418g().m14959o(interfaceC5537n.getType(), JavaTypeAttributes2.m14944b(TypeUsage.COMMON, false, false, null, 7, null));
        if ((!KotlinBuiltIns.m4892s0(kotlinType2M14959o) && !KotlinBuiltIns.m4895v0(kotlinType2M14959o)) || !m14683F(interfaceC5537n) || !interfaceC5537n.mo7787O()) {
            return kotlinType2M14959o;
        }
        KotlinType2 kotlinType2M2809n = TypeUtils.m2809n(kotlinType2M14959o);
        Intrinsics.m19858e(kotlinType2M2809n, "makeNotNullable(...)");
        return kotlinType2M2809n;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m14683F(InterfaceC5537n interfaceC5537n) {
        return interfaceC5537n.isFinal() && interfaceC5537n.mo7760l();
    }

    /* JADX INFO: renamed from: G */
    public boolean mo14598G(JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.m19859f(javaMethodDescriptor, "<this>");
        return true;
    }

    /* JADX INFO: renamed from: H */
    public abstract a mo14600H(InterfaceC5541r interfaceC5541r, List<? extends TypeParameterDescriptor> list, KotlinType2 kotlinType2, List<? extends ValueParameterDescriptor> list2);

    /* JADX INFO: renamed from: I */
    public final JavaMethodDescriptor m14684I(InterfaceC5541r method) {
        Intrinsics.m19859f(method, "method");
        JavaMethodDescriptor javaMethodDescriptorM10299m1 = JavaMethodDescriptor.m10299m1(mo14593C(), LazyJavaAnnotations2.m14407a(this.f13028b, method), method.getName(), this.f13028b.m14412a().m14395t().mo7390a(method), this.f13031e.invoke().mo14541d(method.getName()) != null && method.mo7796i().isEmpty());
        Intrinsics.m19858e(javaMethodDescriptorM10299m1, "createJavaMethod(...)");
        context6 context6VarM14370f = context3.m14370f(this.f13028b, javaMethodDescriptorM10299m1, method, 0, 4, null);
        List<InterfaceC5548y> typeParameters = method.getTypeParameters();
        List<? extends TypeParameterDescriptor> arrayList = new ArrayList<>(Iterables2.m22336x(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorMo14423a = context6VarM14370f.m14417f().mo14423a((InterfaceC5548y) it.next());
            Intrinsics.m19856c(typeParameterDescriptorMo14423a);
            arrayList.add(typeParameterDescriptorMo14423a);
        }
        b bVarM14686K = m14686K(context6VarM14370f, javaMethodDescriptorM10299m1, method.mo7796i());
        a aVarMo14600H = mo14600H(method, arrayList, m14689q(method, context6VarM14370f), bVarM14686K.m14701a());
        KotlinType2 kotlinType2M14697c = aVarMo14600H.m14697c();
        javaMethodDescriptorM10299m1.mo6658l1(kotlinType2M14697c != null ? DescriptorFactory.m25283i(javaMethodDescriptorM10299m1, kotlinType2M14697c, Annotations3.f5341b.m6144b()) : null, mo14642z(), Collections5.m22325m(), aVarMo14600H.m14699e(), aVarMo14600H.m14700f(), aVarMo14600H.m14698d(), Modality.Companion.m5750a(false, method.isAbstract(), !method.isFinal()), utils5.m8784d(method.getVisibility()), aVarMo14600H.m14697c() != null ? MapsJVM.m21983e(Tuples3.m21624a(JavaMethodDescriptor.f8550N, _Collections.m21923m0(bVarM14686K.m14701a()))) : Maps2.m21986h());
        javaMethodDescriptorM10299m1.m10302p1(aVarMo14600H.m14696b(), bVarM14686K.m14702b());
        if (!aVarMo14600H.m14695a().isEmpty()) {
            context6VarM14370f.m14412a().m14394s().mo10058a(javaMethodDescriptorM10299m1, aVarMo14600H.m14695a());
        }
        return javaMethodDescriptorM10299m1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, U6.C] */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, U6.C] */
    /* JADX INFO: renamed from: J */
    public final PropertyDescriptor2 m14685J(InterfaceC5537n interfaceC5537n) {
        Ref3 ref3 = new Ref3();
        ?? M14690u = m14690u(interfaceC5537n);
        ref3.f16745e = M14690u;
        M14690u.m6615S0(null, null, null, null);
        ((PropertyDescriptorImpl) ref3.f16745e).m6620Y0(m14682E(interfaceC5537n), Collections5.m22325m(), mo14642z(), null, Collections5.m22325m());
        DeclarationDescriptor declarationDescriptorMo14593C = mo14593C();
        ClassDescriptor classDescriptor = declarationDescriptorMo14593C instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo14593C : null;
        if (classDescriptor != null) {
            context6 context6Var = this.f13028b;
            ref3.f16745e = context6Var.m14412a().m14398w().mo26384a(context6Var, classDescriptor, (PropertyDescriptorImpl) ref3.f16745e);
        }
        T t9 = ref3.f16745e;
        if (DescriptorUtils.m25303K((VariableDescriptor) t9, ((PropertyDescriptorImpl) t9).getType())) {
            ((PropertyDescriptorImpl) ref3.f16745e).m6692I0(new l(interfaceC5537n, ref3));
        }
        this.f13028b.m14412a().m14383h().mo10053b(interfaceC5537n, (PropertyDescriptor2) ref3.f16745e);
        return (PropertyDescriptor2) ref3.f16745e;
    }

    /* JADX INFO: renamed from: K */
    public final b m14686K(context6 context6Var, FunctionDescriptor function, List<? extends InterfaceC5521B> jValueParameters) {
        Tuples tuplesM21624a;
        Name2 name;
        context6 c9 = context6Var;
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(function, "function");
        Intrinsics.m19859f(jValueParameters, "jValueParameters");
        Iterable<IndexedValue> iterableM21916g1 = _Collections.m21916g1(jValueParameters);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(iterableM21916g1, 10));
        boolean z9 = false;
        for (IndexedValue indexedValue : iterableM21916g1) {
            int index = indexedValue.getIndex();
            InterfaceC5521B interfaceC5521B = (InterfaceC5521B) indexedValue.m21956b();
            Annotations3 annotations3M14407a = LazyJavaAnnotations2.m14407a(c9, interfaceC5521B);
            JavaTypeAttributes javaTypeAttributesM14944b = JavaTypeAttributes2.m14944b(TypeUsage.COMMON, false, false, null, 7, null);
            if (interfaceC5521B.mo7693h()) {
                javaTypes6 type = interfaceC5521B.getType();
                javaTypes3 javatypes3 = type instanceof javaTypes3 ? (javaTypes3) type : null;
                if (javatypes3 == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + interfaceC5521B);
                }
                KotlinType2 kotlinType2M14957k = context6Var.m14418g().m14957k(javatypes3, javaTypeAttributesM14944b, true);
                tuplesM21624a = Tuples3.m21624a(kotlinType2M14957k, context6Var.m14415d().mo3424n().m4928k(kotlinType2M14957k));
            } else {
                tuplesM21624a = Tuples3.m21624a(context6Var.m14418g().m14959o(interfaceC5521B.getType(), javaTypeAttributesM14944b), null);
            }
            KotlinType2 kotlinType2 = (KotlinType2) tuplesM21624a.m21608a();
            KotlinType2 kotlinType3 = (KotlinType2) tuplesM21624a.m21609b();
            if (Intrinsics.m19854a(function.getName().m23597e(), "equals") && jValueParameters.size() == 1 && Intrinsics.m19854a(context6Var.m14415d().mo3424n().m4908I(), kotlinType2)) {
                name = Name2.m23594j("other");
            } else {
                name = interfaceC5521B.getName();
                if (name == null) {
                    z9 = true;
                }
                if (name == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append('p');
                    sb.append(index);
                    name = Name2.m23594j(sb.toString());
                    Intrinsics.m19858e(name, "identifier(...)");
                }
            }
            boolean z10 = z9;
            Name2 name2 = name;
            Intrinsics.m19856c(name2);
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new ValueParameterDescriptorImpl(function, null, index, annotations3M14407a, name2, kotlinType2, false, false, false, kotlinType3, context6Var.m14412a().m14395t().mo7390a(interfaceC5521B)));
            arrayList = arrayList2;
            z9 = z10;
            c9 = context6Var;
        }
        return new b(_Collections.m21902Z0(arrayList), z9);
    }

    /* JADX INFO: renamed from: L */
    public final void m14687L(Set<SimpleFunctionDescriptor> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strM19027c = methodSignatureMapping4.m19027c((SimpleFunctionDescriptor) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strM19027c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM19027c, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                Collection<? extends SimpleFunctionDescriptor> collectionM25401a = overridingUtils.m25401a(list, m.f13062e);
                set.removeAll(list);
                set.addAll(collectionM25401a);
            }
        }
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return !mo383b().contains(name) ? Collections5.m22325m() : this.f13034h.invoke(name);
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        return m14679A();
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return !mo385d().contains(name) ? Collections5.m22325m() : this.f13038l.invoke(name);
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        return m14681D();
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        return m14693x();
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return this.f13030d.invoke();
    }

    /* JADX INFO: renamed from: l */
    public abstract Set<Name2> mo14621l(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1);

    /* JADX INFO: renamed from: m */
    public final List<DeclarationDescriptor> m14688m(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        LookupLocation3 lookupLocation3 = LookupLocation3.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.m405a(MemberScope2.f295c.m411c())) {
            for (Name2 name2 : mo14621l(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name2).booleanValue()) {
                    collections.m6154a(linkedHashSet, mo386e(name2, lookupLocation3));
                }
            }
        }
        if (kindFilter.m405a(MemberScope2.f295c.m412d()) && !kindFilter.m406l().contains(MemberScope.a.f292a)) {
            for (Name2 name3 : mo14624n(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name3).booleanValue()) {
                    linkedHashSet.addAll(mo382a(name3, lookupLocation3));
                }
            }
        }
        if (kindFilter.m405a(MemberScope2.f295c.m417i()) && !kindFilter.m406l().contains(MemberScope.a.f292a)) {
            for (Name2 name4 : mo14635t(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name4).booleanValue()) {
                    linkedHashSet.addAll(mo384c(name4, lookupLocation3));
                }
            }
        }
        return _Collections.m21902Z0(linkedHashSet);
    }

    /* JADX INFO: renamed from: n */
    public abstract Set<Name2> mo14624n(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1);

    /* JADX INFO: renamed from: o */
    public void mo14626o(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics.m19859f(result, "result");
        Intrinsics.m19859f(name, "name");
    }

    /* JADX INFO: renamed from: p */
    public abstract DeclaredMemberIndex2 mo14628p();

    /* JADX INFO: renamed from: q */
    public final KotlinType2 m14689q(InterfaceC5541r method, context6 c9) {
        Intrinsics.m19859f(method, "method");
        Intrinsics.m19859f(c9, "c");
        return c9.m14418g().m14959o(method.getReturnType(), JavaTypeAttributes2.m14944b(TypeUsage.COMMON, method.mo7790P().mo7764t(), false, null, 6, null));
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo14631r(Collection<SimpleFunctionDescriptor> collection, Name2 name2);

    /* JADX INFO: renamed from: s */
    public abstract void mo14633s(Name2 name2, Collection<PropertyDescriptor2> collection);

    /* JADX INFO: renamed from: t */
    public abstract Set<Name2> mo14635t(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1);

    public String toString() {
        return "Lazy scope for " + mo14593C();
    }

    /* JADX INFO: renamed from: u */
    public final PropertyDescriptorImpl m14690u(InterfaceC5537n interfaceC5537n) {
        JavaPropertyDescriptor javaPropertyDescriptorM10304c1 = JavaPropertyDescriptor.m10304c1(mo14593C(), LazyJavaAnnotations2.m14407a(this.f13028b, interfaceC5537n), Modality.FINAL, utils5.m8784d(interfaceC5537n.getVisibility()), !interfaceC5537n.isFinal(), interfaceC5537n.getName(), this.f13028b.m14412a().m14395t().mo7390a(interfaceC5537n), m14683F(interfaceC5537n));
        Intrinsics.m19858e(javaPropertyDescriptorM10304c1, "create(...)");
        return javaPropertyDescriptorM10304c1;
    }

    /* JADX INFO: renamed from: v */
    public final storage5<Collection<DeclarationDescriptor>> m14691v() {
        return this.f13030d;
    }

    /* JADX INFO: renamed from: w */
    public final context6 m14692w() {
        return this.f13028b;
    }

    /* JADX INFO: renamed from: x */
    public final Set<Name2> m14693x() {
        return (Set) storage7.m2346a(this.f13037k, this, f13027m[2]);
    }

    /* JADX INFO: renamed from: y */
    public final storage5<DeclaredMemberIndex2> m14694y() {
        return this.f13031e;
    }

    /* JADX INFO: renamed from: z */
    public abstract ReceiverParameterDescriptor mo14642z();

    public LazyJavaScope(context6 c9, LazyJavaScope lazyJavaScope) {
        Intrinsics.m19859f(c9, "c");
        this.f13028b = c9;
        this.f13029c = lazyJavaScope;
        this.f13030d = c9.m14416e().mo2307f(new c(), Collections5.m22325m());
        this.f13031e = c9.m14416e().mo2302a(new g());
        this.f13032f = c9.m14416e().mo2308g(new f());
        this.f13033g = c9.m14416e().mo2310i(new e());
        this.f13034h = c9.m14416e().mo2308g(new i());
        this.f13035i = c9.m14416e().mo2302a(new h());
        this.f13036j = c9.m14416e().mo2302a(new k());
        this.f13037k = c9.m14416e().mo2302a(new d());
        this.f13038l = c9.m14416e().mo2308g(new j());
    }
}
