package p228W7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p008A7.KProperty4;
import p009A8.KotlinType2;
import p009A8.TypeUsage;
import p009A8.TypeUtils;
import p068G7.KotlinBuiltIns;
import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p098J7.VariableDescriptor;
import p108K7.Annotations3;
import p109K8.collections;
import p128M7.PropertyDescriptorImpl;
import p128M7.ValueParameterDescriptorImpl;
import p178R7.LookupLocation2;
import p178R7.LookupLocation3;
import p188S7.utils5;
import p208U7.JavaMethodDescriptor;
import p208U7.JavaPropertyDescriptor;
import p218V7.LazyJavaAnnotations2;
import p218V7.context;
import p218V7.context4;
import p238X7.JavaTypeAttributes;
import p238X7.JavaTypeAttributes2;
import p258Z7.InterfaceC2672B;
import p258Z7.InterfaceC2688n;
import p258Z7.InterfaceC2692r;
import p258Z7.InterfaceC2699y;
import p258Z7.javaTypes3;
import p258Z7.javaTypes6;
import p284b8.methodSignatureMapping4;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.IndexedValue;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p368i8.Name2;
import p412m8.DescriptorFactory;
import p412m8.DescriptorUtils;
import p412m8.overridingUtils;
import p434o8.AbstractC9874g;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope;
import p489t8.MemberScope2;
import p489t8.MemberScope3;
import p489t8.MemberScopeImpl;
import p553z8.storage3;
import p553z8.storage4;
import p553z8.storage5;
import p553z8.storage6;
import p553z8.storage7;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W7.j, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LazyJavaScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ KProperty4<Object>[] f11925m = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b */
    public final context4 f11926b;

    /* JADX INFO: renamed from: c */
    public final LazyJavaScope f11927c;

    /* JADX INFO: renamed from: d */
    public final storage5<Collection<DeclarationDescriptor>> f11928d;

    /* JADX INFO: renamed from: e */
    public final storage5<DeclaredMemberIndex2> f11929e;

    /* JADX INFO: renamed from: f */
    public final storage3<Name2, Collection<SimpleFunctionDescriptor>> f11930f;

    /* JADX INFO: renamed from: g */
    public final storage4<Name2, PropertyDescriptor2> f11931g;

    /* JADX INFO: renamed from: h */
    public final storage3<Name2, Collection<SimpleFunctionDescriptor>> f11932h;

    /* JADX INFO: renamed from: i */
    public final storage5 f11933i;

    /* JADX INFO: renamed from: j */
    public final storage5 f11934j;

    /* JADX INFO: renamed from: k */
    public final storage5 f11935k;

    /* JADX INFO: renamed from: l */
    public final storage3<Name2, List<PropertyDescriptor2>> f11936l;

    /* JADX INFO: renamed from: W7.j$a */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final KotlinType2 f11937a;

        /* JADX INFO: renamed from: b */
        public final KotlinType2 f11938b;

        /* JADX INFO: renamed from: c */
        public final List<ValueParameterDescriptor> f11939c;

        /* JADX INFO: renamed from: d */
        public final List<TypeParameterDescriptor> f11940d;

        /* JADX INFO: renamed from: e */
        public final boolean f11941e;

        /* JADX INFO: renamed from: f */
        public final List<String> f11942f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(KotlinType2 returnType, KotlinType2 kotlinType2, List<? extends ValueParameterDescriptor> valueParameters, List<? extends TypeParameterDescriptor> typeParameters, boolean z9, List<String> errors) {
            Intrinsics3.m34267g(returnType, "returnType");
            Intrinsics3.m34267g(valueParameters, "valueParameters");
            Intrinsics3.m34267g(typeParameters, "typeParameters");
            Intrinsics3.m34267g(errors, "errors");
            this.f11937a = returnType;
            this.f11938b = kotlinType2;
            this.f11939c = valueParameters;
            this.f11940d = typeParameters;
            this.f11941e = z9;
            this.f11942f = errors;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m13287a() {
            return this.f11942f;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m13288b() {
            return this.f11941e;
        }

        /* JADX INFO: renamed from: c */
        public final KotlinType2 m13289c() {
            return this.f11938b;
        }

        /* JADX INFO: renamed from: d */
        public final KotlinType2 m13290d() {
            return this.f11937a;
        }

        /* JADX INFO: renamed from: e */
        public final List<TypeParameterDescriptor> m13291e() {
            return this.f11940d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics3.m34262b(this.f11937a, aVar.f11937a) && Intrinsics3.m34262b(this.f11938b, aVar.f11938b) && Intrinsics3.m34262b(this.f11939c, aVar.f11939c) && Intrinsics3.m34262b(this.f11940d, aVar.f11940d) && this.f11941e == aVar.f11941e && Intrinsics3.m34262b(this.f11942f, aVar.f11942f);
        }

        /* JADX INFO: renamed from: f */
        public final List<ValueParameterDescriptor> m13292f() {
            return this.f11939c;
        }

        public int hashCode() {
            int iHashCode = this.f11937a.hashCode() * 31;
            KotlinType2 kotlinType2 = this.f11938b;
            return ((((((((iHashCode + (kotlinType2 == null ? 0 : kotlinType2.hashCode())) * 31) + this.f11939c.hashCode()) * 31) + this.f11940d.hashCode()) * 31) + Boolean.hashCode(this.f11941e)) * 31) + this.f11942f.hashCode();
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.f11937a + ", receiverType=" + this.f11938b + ", valueParameters=" + this.f11939c + ", typeParameters=" + this.f11940d + ", hasStableParameterNames=" + this.f11941e + ", errors=" + this.f11942f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: W7.j$b */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<ValueParameterDescriptor> f11943a;

        /* JADX INFO: renamed from: b */
        public final boolean f11944b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends ValueParameterDescriptor> descriptors, boolean z9) {
            Intrinsics3.m34267g(descriptors, "descriptors");
            this.f11943a = descriptors;
            this.f11944b = z9;
        }

        /* JADX INFO: renamed from: a */
        public final List<ValueParameterDescriptor> m13293a() {
            return this.f11943a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m13294b() {
            return this.f11944b;
        }
    }

    /* JADX INFO: renamed from: W7.j$c */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class c extends Lambda implements InterfaceC10177a<Collection<? extends DeclarationDescriptor>> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<DeclarationDescriptor> invoke() {
            return LazyJavaScope.this.m13280m(MemberScope2.f40024o, MemberScope3.f40049a.m38218a());
        }
    }

    /* JADX INFO: renamed from: W7.j$d */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class d extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return LazyJavaScope.this.mo13213l(MemberScope2.f40029t, null);
        }
    }

    /* JADX INFO: renamed from: W7.j$e */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class e extends Lambda implements Function1<Name2, PropertyDescriptor2> {
        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor2 invoke(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            if (LazyJavaScope.this.m13272B() != null) {
                return (PropertyDescriptor2) LazyJavaScope.this.m13272B().f11931g.invoke(name);
            }
            InterfaceC2688n interfaceC2688nMo13131b = LazyJavaScope.this.m13286y().invoke().mo13131b(name);
            if (interfaceC2688nMo13131b == null || interfaceC2688nMo13131b.mo9797G()) {
                return null;
            }
            return LazyJavaScope.this.m13277J(interfaceC2688nMo13131b);
        }
    }

    /* JADX INFO: renamed from: W7.j$f */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class f extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            if (LazyJavaScope.this.m13272B() != null) {
                return (Collection) LazyJavaScope.this.m13272B().f11930f.invoke(name);
            }
            ArrayList arrayList = new ArrayList();
            for (InterfaceC2692r interfaceC2692r : LazyJavaScope.this.m13286y().invoke().mo13132c(name)) {
                JavaMethodDescriptor javaMethodDescriptorM13276I = LazyJavaScope.this.m13276I(interfaceC2692r);
                if (LazyJavaScope.this.mo13190G(javaMethodDescriptorM13276I)) {
                    LazyJavaScope.this.m13284w().m12752a().m12723h().mo11656d(interfaceC2692r, javaMethodDescriptorM13276I);
                    arrayList.add(javaMethodDescriptorM13276I);
                }
            }
            LazyJavaScope.this.mo13218o(arrayList, name);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: W7.j$g */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class g extends Lambda implements InterfaceC10177a<DeclaredMemberIndex2> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DeclaredMemberIndex2 invoke() {
            return LazyJavaScope.this.mo13220p();
        }
    }

    /* JADX INFO: renamed from: W7.j$h */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class h extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return LazyJavaScope.this.mo13216n(MemberScope2.f40031v, null);
        }
    }

    /* JADX INFO: renamed from: W7.j$i */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class i extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) LazyJavaScope.this.f11930f.invoke(name));
            LazyJavaScope.this.m13279L(linkedHashSet);
            LazyJavaScope.this.mo13223r(linkedHashSet, name);
            return _Collections.m28194Z0(LazyJavaScope.this.m13284w().m12752a().m12733r().m14511g(LazyJavaScope.this.m13284w(), linkedHashSet));
        }
    }

    /* JADX INFO: renamed from: W7.j$j */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class j extends Lambda implements Function1<Name2, List<? extends PropertyDescriptor2>> {
        public j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PropertyDescriptor2> invoke(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            ArrayList arrayList = new ArrayList();
            collections.m7228a(arrayList, LazyJavaScope.this.f11931g.invoke(name));
            LazyJavaScope.this.mo13225s(name, arrayList);
            return DescriptorUtils.m35198t(LazyJavaScope.this.mo13185C()) ? _Collections.m28194Z0(arrayList) : _Collections.m28194Z0(LazyJavaScope.this.m13284w().m12752a().m12733r().m14511g(LazyJavaScope.this.m13284w(), arrayList));
        }
    }

    /* JADX INFO: renamed from: W7.j$k */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class k extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return LazyJavaScope.this.mo13227t(MemberScope2.f40032w, null);
        }
    }

    /* JADX INFO: renamed from: W7.j$l */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class l extends Lambda implements InterfaceC10177a<storage6<? extends AbstractC9874g<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC2688n f11955i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref4<PropertyDescriptorImpl> f11956j;

        /* JADX INFO: renamed from: W7.j$l$a */
        /* JADX INFO: compiled from: LazyJavaScope.kt */
        public static final class a extends Lambda implements InterfaceC10177a<AbstractC9874g<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LazyJavaScope f11957e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC2688n f11958i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<PropertyDescriptorImpl> f11959j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyJavaScope lazyJavaScope, InterfaceC2688n interfaceC2688n, Ref4<PropertyDescriptorImpl> ref4) {
                super(0);
                this.f11957e = lazyJavaScope;
                this.f11958i = interfaceC2688n;
                this.f11959j = ref4;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC9874g<?> invoke() {
                return this.f11957e.m13284w().m12752a().m12722g().mo11652a(this.f11958i, this.f11959j.f36707e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC2688n interfaceC2688n, Ref4<PropertyDescriptorImpl> ref4) {
            super(0);
            this.f11955i = interfaceC2688n;
            this.f11956j = ref4;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final storage6<AbstractC9874g<?>> invoke() {
            return LazyJavaScope.this.m13284w().m12756e().mo40844a(new a(LazyJavaScope.this, this.f11955i, this.f11956j));
        }
    }

    /* JADX INFO: renamed from: W7.j$m */
    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class m extends Lambda implements Function1<SimpleFunctionDescriptor, CallableDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final m f11960e = new m();

        public m() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallableDescriptor invoke(SimpleFunctionDescriptor selectMostSpecificInEachOverridableGroup) {
            Intrinsics3.m34267g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    public /* synthetic */ LazyJavaScope(context4 context4Var, LazyJavaScope lazyJavaScope, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context4Var, (i10 & 2) != 0 ? null : lazyJavaScope);
    }

    /* JADX INFO: renamed from: A */
    public final Set<Name2> m13271A() {
        return (Set) storage7.m40888a(this.f11933i, this, f11925m[0]);
    }

    /* JADX INFO: renamed from: B */
    public final LazyJavaScope m13272B() {
        return this.f11927c;
    }

    /* JADX INFO: renamed from: C */
    public abstract DeclarationDescriptor mo13185C();

    /* JADX INFO: renamed from: D */
    public final Set<Name2> m13273D() {
        return (Set) storage7.m40888a(this.f11934j, this, f11925m[1]);
    }

    /* JADX INFO: renamed from: E */
    public final KotlinType2 m13274E(InterfaceC2688n interfaceC2688n) {
        KotlinType2 kotlinType2M13600o = this.f11926b.m12758g().m13600o(interfaceC2688n.getType(), JavaTypeAttributes2.m13585b(TypeUsage.COMMON, false, false, null, 7, null));
        if ((!KotlinBuiltIns.m3951s0(kotlinType2M13600o) && !KotlinBuiltIns.m3954v0(kotlinType2M13600o)) || !m13275F(interfaceC2688n) || !interfaceC2688n.mo9798O()) {
            return kotlinType2M13600o;
        }
        KotlinType2 kotlinType2M582n = TypeUtils.m582n(kotlinType2M13600o);
        Intrinsics3.m34266f(kotlinType2M582n, "makeNotNullable(...)");
        return kotlinType2M582n;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m13275F(InterfaceC2688n interfaceC2688n) {
        return interfaceC2688n.isFinal() && interfaceC2688n.mo9771l();
    }

    /* JADX INFO: renamed from: G */
    public boolean mo13190G(JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics3.m34267g(javaMethodDescriptor, "<this>");
        return true;
    }

    /* JADX INFO: renamed from: H */
    public abstract a mo13192H(InterfaceC2692r interfaceC2692r, List<? extends TypeParameterDescriptor> list, KotlinType2 kotlinType2, List<? extends ValueParameterDescriptor> list2);

    /* JADX INFO: renamed from: I */
    public final JavaMethodDescriptor m13276I(InterfaceC2692r method) {
        Intrinsics3.m34267g(method, "method");
        JavaMethodDescriptor javaMethodDescriptorM11877m1 = JavaMethodDescriptor.m11877m1(mo13185C(), LazyJavaAnnotations2.m12747a(this.f11926b, method), method.getName(), this.f11926b.m12752a().m12735t().mo9324a(method), this.f11929e.invoke().mo13133d(method.getName()) != null && method.mo9807i().isEmpty());
        Intrinsics3.m34266f(javaMethodDescriptorM11877m1, "createJavaMethod(...)");
        context4 context4VarM12710f = context.m12710f(this.f11926b, javaMethodDescriptorM11877m1, method, 0, 4, null);
        List<InterfaceC2699y> typeParameters = method.getTypeParameters();
        List<? extends TypeParameterDescriptor> arrayList = new ArrayList<>(Iterables2.m28635x(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorMo12763a = context4VarM12710f.m12757f().mo12763a((InterfaceC2699y) it.next());
            Intrinsics3.m34264d(typeParameterDescriptorMo12763a);
            arrayList.add(typeParameterDescriptorMo12763a);
        }
        b bVarM13278K = m13278K(context4VarM12710f, javaMethodDescriptorM11877m1, method.mo9807i());
        a aVarMo13192H = mo13192H(method, arrayList, m13281q(method, context4VarM12710f), bVarM13278K.m13293a());
        KotlinType2 kotlinType2M13289c = aVarMo13192H.m13289c();
        javaMethodDescriptorM11877m1.mo7960l1(kotlinType2M13289c != null ? DescriptorFactory.m35156i(javaMethodDescriptorM11877m1, kotlinType2M13289c, Annotations3.f6132a.m7218b()) : null, mo13234z(), Collections4.m28624m(), aVarMo13192H.m13291e(), aVarMo13192H.m13292f(), aVarMo13192H.m13290d(), Modality.Companion.m6862a(false, method.isAbstract(), !method.isFinal()), utils5.m10913d(method.getVisibility()), aVarMo13192H.m13289c() != null ? MapsJVM.m28275e(Tuples3.m27680a(JavaMethodDescriptor.f10473N, _Collections.m28214l0(bVarM13278K.m13293a()))) : Maps2.m28278h());
        javaMethodDescriptorM11877m1.m11880p1(aVarMo13192H.m13288b(), bVarM13278K.m13294b());
        if (!aVarMo13192H.m13287a().isEmpty()) {
            context4VarM12710f.m12752a().m12734s().mo11659a(javaMethodDescriptorM11877m1, aVarMo13192H.m13287a());
        }
        return javaMethodDescriptorM11877m1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [M7.C, T] */
    /* JADX WARN: Type inference failed for: r1v13, types: [M7.C, T] */
    /* JADX INFO: renamed from: J */
    public final PropertyDescriptor2 m13277J(InterfaceC2688n interfaceC2688n) {
        Ref4 ref4 = new Ref4();
        ?? M13282u = m13282u(interfaceC2688n);
        ref4.f36707e = M13282u;
        M13282u.m7917S0(null, null, null, null);
        ((PropertyDescriptorImpl) ref4.f36707e).m7922Y0(m13274E(interfaceC2688n), Collections4.m28624m(), mo13234z(), null, Collections4.m28624m());
        DeclarationDescriptor declarationDescriptorMo13185C = mo13185C();
        ClassDescriptor classDescriptor = declarationDescriptorMo13185C instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo13185C : null;
        if (classDescriptor != null) {
            context4 context4Var = this.f11926b;
            ref4.f36707e = context4Var.m12752a().m12738w().mo37780b(context4Var, classDescriptor, (PropertyDescriptorImpl) ref4.f36707e);
        }
        T t10 = ref4.f36707e;
        if (DescriptorUtils.m35176K((VariableDescriptor) t10, ((PropertyDescriptorImpl) t10).getType())) {
            ((PropertyDescriptorImpl) ref4.f36707e).m7996I0(new l(interfaceC2688n, ref4));
        }
        this.f11926b.m12752a().m12723h().mo11657e(interfaceC2688n, (PropertyDescriptor2) ref4.f36707e);
        return (PropertyDescriptor2) ref4.f36707e;
    }

    /* JADX INFO: renamed from: K */
    public final b m13278K(context4 context4Var, FunctionDescriptor function, List<? extends InterfaceC2672B> jValueParameters) {
        Tuples tuplesM27680a;
        Name2 name;
        context4 c10 = context4Var;
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(function, "function");
        Intrinsics3.m34267g(jValueParameters, "jValueParameters");
        Iterable<IndexedValue> iterableM28208g1 = _Collections.m28208g1(jValueParameters);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(iterableM28208g1, 10));
        boolean z9 = false;
        for (IndexedValue indexedValue : iterableM28208g1) {
            int index = indexedValue.getIndex();
            InterfaceC2672B interfaceC2672B = (InterfaceC2672B) indexedValue.m28248b();
            Annotations3 annotations3M12747a = LazyJavaAnnotations2.m12747a(c10, interfaceC2672B);
            JavaTypeAttributes javaTypeAttributesM13585b = JavaTypeAttributes2.m13585b(TypeUsage.COMMON, false, false, null, 7, null);
            if (interfaceC2672B.mo9704h()) {
                javaTypes6 type = interfaceC2672B.getType();
                javaTypes3 javatypes3 = type instanceof javaTypes3 ? (javaTypes3) type : null;
                if (javatypes3 == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + interfaceC2672B);
                }
                KotlinType2 kotlinType2M13598k = context4Var.m12758g().m13598k(javatypes3, javaTypeAttributesM13585b, true);
                tuplesM27680a = Tuples3.m27680a(kotlinType2M13598k, context4Var.m12755d().mo1431o().m3987k(kotlinType2M13598k));
            } else {
                tuplesM27680a = Tuples3.m27680a(context4Var.m12758g().m13600o(interfaceC2672B.getType(), javaTypeAttributesM13585b), null);
            }
            KotlinType2 kotlinType2 = (KotlinType2) tuplesM27680a.m27664a();
            KotlinType2 kotlinType3 = (KotlinType2) tuplesM27680a.m27665b();
            if (Intrinsics3.m34262b(function.getName().m29900d(), "equals") && jValueParameters.size() == 1 && Intrinsics3.m34262b(context4Var.m12755d().mo1431o().m3967I(), kotlinType2)) {
                name = Name2.m29897j("other");
            } else {
                name = interfaceC2672B.getName();
                if (name == null) {
                    z9 = true;
                }
                if (name == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append('p');
                    sb.append(index);
                    name = Name2.m29897j(sb.toString());
                    Intrinsics3.m34266f(name, "identifier(...)");
                }
            }
            boolean z10 = z9;
            Name2 name2 = name;
            Intrinsics3.m34264d(name2);
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new ValueParameterDescriptorImpl(function, null, index, annotations3M12747a, name2, kotlinType2, false, false, false, kotlinType3, context4Var.m12752a().m12735t().mo9324a(interfaceC2672B)));
            arrayList = arrayList2;
            z9 = z10;
            c10 = context4Var;
        }
        return new b(_Collections.m28194Z0(arrayList), z9);
    }

    /* JADX INFO: renamed from: L */
    public final void m13279L(Set<SimpleFunctionDescriptor> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strM15870c = methodSignatureMapping4.m15870c((SimpleFunctionDescriptor) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strM15870c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM15870c, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                Collection<? extends SimpleFunctionDescriptor> collectionM35274a = overridingUtils.m35274a(list, m.f11960e);
                set.removeAll(list);
                set.addAll(collectionM35274a);
            }
        }
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return !mo1455d().contains(name) ? Collections4.m28624m() : this.f11936l.invoke(name);
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        return m13271A();
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return !mo1453b().contains(name) ? Collections4.m28624m() : this.f11932h.invoke(name);
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        return m13273D();
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        return m13285x();
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return this.f11928d.invoke();
    }

    /* JADX INFO: renamed from: l */
    public abstract Set<Name2> mo13213l(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1);

    /* JADX INFO: renamed from: m */
    public final List<DeclarationDescriptor> m13280m(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        LookupLocation3 lookupLocation3 = LookupLocation3.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.m38196a(MemberScope2.f40012c.m38202c())) {
            for (Name2 name2 : mo13213l(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name2).booleanValue()) {
                    collections.m7228a(linkedHashSet, mo1456e(name2, lookupLocation3));
                }
            }
        }
        if (kindFilter.m38196a(MemberScope2.f40012c.m38203d()) && !kindFilter.m38197l().contains(MemberScope.a.f40009a)) {
            for (Name2 name3 : mo13216n(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name3).booleanValue()) {
                    linkedHashSet.addAll(mo1454c(name3, lookupLocation3));
                }
            }
        }
        if (kindFilter.m38196a(MemberScope2.f40012c.m38208i()) && !kindFilter.m38197l().contains(MemberScope.a.f40009a)) {
            for (Name2 name4 : mo13227t(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name4).booleanValue()) {
                    linkedHashSet.addAll(mo1452a(name4, lookupLocation3));
                }
            }
        }
        return _Collections.m28194Z0(linkedHashSet);
    }

    /* JADX INFO: renamed from: n */
    public abstract Set<Name2> mo13216n(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1);

    /* JADX INFO: renamed from: o */
    public void mo13218o(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics3.m34267g(result, "result");
        Intrinsics3.m34267g(name, "name");
    }

    /* JADX INFO: renamed from: p */
    public abstract DeclaredMemberIndex2 mo13220p();

    /* JADX INFO: renamed from: q */
    public final KotlinType2 m13281q(InterfaceC2692r method, context4 c10) {
        Intrinsics3.m34267g(method, "method");
        Intrinsics3.m34267g(c10, "c");
        return c10.m12758g().m13600o(method.getReturnType(), JavaTypeAttributes2.m13585b(TypeUsage.COMMON, method.mo9801P().mo9775t(), false, null, 6, null));
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo13223r(Collection<SimpleFunctionDescriptor> collection, Name2 name2);

    /* JADX INFO: renamed from: s */
    public abstract void mo13225s(Name2 name2, Collection<PropertyDescriptor2> collection);

    /* JADX INFO: renamed from: t */
    public abstract Set<Name2> mo13227t(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1);

    public String toString() {
        return "Lazy scope for " + mo13185C();
    }

    /* JADX INFO: renamed from: u */
    public final PropertyDescriptorImpl m13282u(InterfaceC2688n interfaceC2688n) {
        JavaPropertyDescriptor javaPropertyDescriptorM11882c1 = JavaPropertyDescriptor.m11882c1(mo13185C(), LazyJavaAnnotations2.m12747a(this.f11926b, interfaceC2688n), Modality.FINAL, utils5.m10913d(interfaceC2688n.getVisibility()), !interfaceC2688n.isFinal(), interfaceC2688n.getName(), this.f11926b.m12752a().m12735t().mo9324a(interfaceC2688n), m13275F(interfaceC2688n));
        Intrinsics3.m34266f(javaPropertyDescriptorM11882c1, "create(...)");
        return javaPropertyDescriptorM11882c1;
    }

    /* JADX INFO: renamed from: v */
    public final storage5<Collection<DeclarationDescriptor>> m13283v() {
        return this.f11928d;
    }

    /* JADX INFO: renamed from: w */
    public final context4 m13284w() {
        return this.f11926b;
    }

    /* JADX INFO: renamed from: x */
    public final Set<Name2> m13285x() {
        return (Set) storage7.m40888a(this.f11935k, this, f11925m[2]);
    }

    /* JADX INFO: renamed from: y */
    public final storage5<DeclaredMemberIndex2> m13286y() {
        return this.f11929e;
    }

    /* JADX INFO: renamed from: z */
    public abstract ReceiverParameterDescriptor mo13234z();

    public LazyJavaScope(context4 c10, LazyJavaScope lazyJavaScope) {
        Intrinsics3.m34267g(c10, "c");
        this.f11926b = c10;
        this.f11927c = lazyJavaScope;
        this.f11928d = c10.m12756e().mo40850g(new c(), Collections4.m28624m());
        this.f11929e = c10.m12756e().mo40849f(new g());
        this.f11930f = c10.m12756e().mo40851h(new f());
        this.f11931g = c10.m12756e().mo40852i(new e());
        this.f11932h = c10.m12756e().mo40851h(new i());
        this.f11933i = c10.m12756e().mo40849f(new h());
        this.f11934j = c10.m12756e().mo40849f(new k());
        this.f11935k = c10.m12756e().mo40849f(new d());
        this.f11936l = c10.m12756e().mo40851h(new j());
    }
}
