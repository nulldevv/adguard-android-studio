package p228W7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008A7.KDeclarationContainer;
import p009A8.KotlinType2;
import p009A8.TypeUsage;
import p009A8.TypeUtils;
import p019B8.KotlinTypeChecker;
import p068G7.KotlinBuiltIns;
import p068G7.StandardNames;
import p098J7.CallableDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p109K8.SmartSet;
import p109K8.collections;
import p128M7.ClassConstructorDescriptorImpl;
import p128M7.EnumEntrySyntheticClassDescriptor;
import p128M7.PropertyGetterDescriptorImpl;
import p128M7.PropertySetterDescriptorImpl;
import p128M7.SimpleFunctionDescriptorImpl;
import p128M7.ValueParameterDescriptorImpl;
import p168Q7.utils4;
import p178R7.LookupLocation2;
import p178R7.LookupLocation3;
import p188S7.ClassicBuiltinSpecialProperties;
import p188S7.JavaClassFinder;
import p188S7.JavaDescriptorVisibilities;
import p188S7.JavaIncompatibilityRulesOverridabilityCondition;
import p188S7.JvmAbi;
import p188S7.JvmAnnotationNames;
import p188S7.SpecialGenericSignatures;
import p188S7.propertiesConventionUtil;
import p188S7.specialBuiltinMembers;
import p188S7.specialBuiltinMembers2;
import p188S7.specialBuiltinMembers3;
import p188S7.utils5;
import p198T7.DescriptorResolverUtils;
import p198T7.SignaturePropagator;
import p208U7.JavaClassConstructorDescriptor;
import p208U7.JavaForKotlinOverridePropertyDescriptor;
import p208U7.JavaMethodDescriptor;
import p208U7.JavaPropertyDescriptor;
import p208U7.util3;
import p218V7.LazyJavaAnnotations2;
import p218V7.context;
import p218V7.context4;
import p238X7.JavaTypeAttributes;
import p238X7.JavaTypeAttributes2;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2685k;
import p258Z7.InterfaceC2688n;
import p258Z7.InterfaceC2691q;
import p258Z7.InterfaceC2692r;
import p258Z7.InterfaceC2697w;
import p258Z7.InterfaceC2699y;
import p258Z7.javaTypes3;
import p258Z7.javaTypes6;
import p269a8.signatureEnhancement;
import p284b8.methodSignatureMapping4;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p334f7._Collections;
import p334f7._Sets;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p412m8.DescriptorFactory;
import p412m8.DescriptorUtils;
import p412m8.OverridingUtil;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope2;
import p522w8.ErrorReporter;
import p552z7._Ranges;
import p553z8.storage4;
import p553z8.storage5;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W7.g, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaClassMemberScope extends LazyJavaScope {

    /* JADX INFO: renamed from: n */
    public final ClassDescriptor f11877n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC2681g f11878o;

    /* JADX INFO: renamed from: p */
    public final boolean f11879p;

    /* JADX INFO: renamed from: q */
    public final storage5<List<ClassConstructorDescriptor>> f11880q;

    /* JADX INFO: renamed from: r */
    public final storage5<Set<Name2>> f11881r;

    /* JADX INFO: renamed from: s */
    public final storage5<Set<Name2>> f11882s;

    /* JADX INFO: renamed from: t */
    public final storage5<Map<Name2, InterfaceC2688n>> f11883t;

    /* JADX INFO: renamed from: u */
    public final storage4<Name2, ClassDescriptor> f11884u;

    /* JADX INFO: renamed from: W7.g$a */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class a extends Lambda implements Function1<InterfaceC2691q, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f11885e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC2691q it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(!it.mo9771l());
        }
    }

    /* JADX INFO: renamed from: W7.g$b */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public /* synthetic */ class b extends FunctionReference implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public b(Object obj) {
            super(1, obj);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((LazyJavaClassMemberScope) this.receiver).m13195J0(p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "searchMethodsByNameWithoutBuiltinMagic";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(LazyJavaClassMemberScope.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    /* JADX INFO: renamed from: W7.g$c */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public /* synthetic */ class c extends FunctionReference implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public c(Object obj) {
            super(1, obj);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((LazyJavaClassMemberScope) this.receiver).m13196K0(p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(LazyJavaClassMemberScope.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    /* JADX INFO: renamed from: W7.g$d */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class d extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 it) {
            Intrinsics3.m34267g(it, "it");
            return LazyJavaClassMemberScope.this.m13195J0(it);
        }
    }

    /* JADX INFO: renamed from: W7.g$e */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class e extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 it) {
            Intrinsics3.m34267g(it, "it");
            return LazyJavaClassMemberScope.this.m13196K0(it);
        }
    }

    /* JADX INFO: renamed from: W7.g$f */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class f extends Lambda implements InterfaceC10177a<List<? extends ClassConstructorDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ context4 f11889i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(context4 context4Var) {
            super(0);
            this.f11889i = context4Var;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends ClassConstructorDescriptor> invoke() {
            Collection<InterfaceC2685k> collectionMo9770g = LazyJavaClassMemberScope.this.f11878o.mo9770g();
            ArrayList arrayList = new ArrayList(collectionMo9770g.size());
            Iterator<InterfaceC2685k> it = collectionMo9770g.iterator();
            while (it.hasNext()) {
                arrayList.add(LazyJavaClassMemberScope.this.m13193H0(it.next()));
            }
            if (LazyJavaClassMemberScope.this.f11878o.mo9776v()) {
                ClassConstructorDescriptor classConstructorDescriptorM13208f0 = LazyJavaClassMemberScope.this.m13208f0();
                String strM15870c = methodSignatureMapping4.m15870c(classConstructorDescriptorM13208f0, false, false, 2, null);
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            arrayList.add(classConstructorDescriptorM13208f0);
                            this.f11889i.m12752a().m12723h().mo11653a(LazyJavaClassMemberScope.this.f11878o, classConstructorDescriptorM13208f0);
                            break;
                        }
                    } while (!Intrinsics3.m34262b(methodSignatureMapping4.m15870c((ClassConstructorDescriptor) it2.next(), false, false, 2, null), strM15870c));
                } else {
                    arrayList.add(classConstructorDescriptorM13208f0);
                    this.f11889i.m12752a().m12723h().mo11653a(LazyJavaClassMemberScope.this.f11878o, classConstructorDescriptorM13208f0);
                    break;
                }
            }
            context4 context4Var = this.f11889i;
            context4Var.m12752a().m12738w().mo37786h(context4Var, LazyJavaClassMemberScope.this.mo13185C(), arrayList);
            signatureEnhancement signatureenhancementM12733r = this.f11889i.m12752a().m12733r();
            context4 context4Var2 = this.f11889i;
            LazyJavaClassMemberScope lazyJavaClassMemberScope = LazyJavaClassMemberScope.this;
            boolean zIsEmpty = arrayList.isEmpty();
            List listM28628q = arrayList;
            if (zIsEmpty) {
                listM28628q = Collections4.m28628q(lazyJavaClassMemberScope.m13207e0());
            }
            return _Collections.m28194Z0(signatureenhancementM12733r.m14511g(context4Var2, listM28628q));
        }
    }

    /* JADX INFO: renamed from: W7.g$g */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class g extends Lambda implements InterfaceC10177a<Map<Name2, ? extends InterfaceC2688n>> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Name2, ? extends InterfaceC2688n> invoke() {
            Collection<InterfaceC2688n> collectionMo9767b = LazyJavaClassMemberScope.this.f11878o.mo9767b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionMo9767b) {
                if (((InterfaceC2688n) obj).mo9797G()) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(arrayList, 10)), 16));
            for (Object obj2 : arrayList) {
                linkedHashMap.put(((InterfaceC2688n) obj2).getName(), obj2);
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: W7.g$h */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class h extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context4 f11891e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LazyJavaClassMemberScope f11892i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(context4 context4Var, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
            super(0);
            this.f11891e = context4Var;
            this.f11892i = lazyJavaClassMemberScope;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            context4 context4Var = this.f11891e;
            return _Collections.m28202d1(context4Var.m12752a().m12738w().mo37784f(context4Var, this.f11892i.mo13185C()));
        }
    }

    /* JADX INFO: renamed from: W7.g$i */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class i extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimpleFunctionDescriptor f11893e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LazyJavaClassMemberScope f11894i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(SimpleFunctionDescriptor simpleFunctionDescriptor, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
            super(1);
            this.f11893e = simpleFunctionDescriptor;
            this.f11894i = lazyJavaClassMemberScope;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 accessorName) {
            Intrinsics3.m34267g(accessorName, "accessorName");
            return Intrinsics3.m34262b(this.f11893e.getName(), accessorName) ? CollectionsJVM.m28616e(this.f11893e) : _Collections.m28174H0(this.f11894i.m13195J0(accessorName), this.f11894i.m13196K0(accessorName));
        }
    }

    /* JADX INFO: renamed from: W7.g$j */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class j extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {
        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return _Collections.m28202d1(LazyJavaClassMemberScope.this.f11878o.mo9757K());
        }
    }

    /* JADX INFO: renamed from: W7.g$k */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class k extends Lambda implements Function1<Name2, ClassDescriptor> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ context4 f11897i;

        /* JADX INFO: renamed from: W7.g$k$a */
        /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
        public static final class a extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LazyJavaClassMemberScope f11898e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyJavaClassMemberScope lazyJavaClassMemberScope) {
                super(0);
                this.f11898e = lazyJavaClassMemberScope;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                return _Sets.m28329l(this.f11898e.mo1453b(), this.f11898e.mo1455d());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(context4 context4Var) {
            super(1);
            this.f11897i = context4Var;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            if (((Set) LazyJavaClassMemberScope.this.f11881r.invoke()).contains(name)) {
                JavaClassFinder javaClassFinderM12719d = this.f11897i.m12752a().m12719d();
                ClassId classIdM37638k = DescriptorUtils2.m37638k(LazyJavaClassMemberScope.this.mo13185C());
                Intrinsics3.m34264d(classIdM37638k);
                ClassId classIdM29856d = classIdM37638k.m29856d(name);
                Intrinsics3.m34266f(classIdM29856d, "createNestedClassId(...)");
                InterfaceC2681g interfaceC2681gMo9301a = javaClassFinderM12719d.mo9301a(new JavaClassFinder.a(classIdM29856d, null, LazyJavaClassMemberScope.this.f11878o, 2, null));
                if (interfaceC2681gMo9301a == null) {
                    return null;
                }
                context4 context4Var = this.f11897i;
                LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(context4Var, LazyJavaClassMemberScope.this.mo13185C(), interfaceC2681gMo9301a, null, 8, null);
                context4Var.m12752a().m12720e().mo10984a(lazyJavaClassDescriptor);
                return lazyJavaClassDescriptor;
            }
            if (!((Set) LazyJavaClassMemberScope.this.f11882s.invoke()).contains(name)) {
                InterfaceC2688n interfaceC2688n = (InterfaceC2688n) ((Map) LazyJavaClassMemberScope.this.f11883t.invoke()).get(name);
                if (interfaceC2688n == null) {
                    return null;
                }
                return EnumEntrySyntheticClassDescriptor.m8041I0(this.f11897i.m12756e(), LazyJavaClassMemberScope.this.mo13185C(), name, this.f11897i.m12756e().mo40849f(new a(LazyJavaClassMemberScope.this)), LazyJavaAnnotations2.m12747a(this.f11897i, interfaceC2688n), this.f11897i.m12752a().m12735t().mo9324a(interfaceC2688n));
            }
            context4 context4Var2 = this.f11897i;
            LazyJavaClassMemberScope lazyJavaClassMemberScope = LazyJavaClassMemberScope.this;
            List<ClassDescriptor> listM28614c = CollectionsJVM.m28614c();
            context4Var2.m12752a().m12738w().mo37783e(context4Var2, lazyJavaClassMemberScope.mo13185C(), name, listM28614c);
            List listM28612a = CollectionsJVM.m28612a(listM28614c);
            int size = listM28612a.size();
            if (size == 0) {
                return null;
            }
            if (size == 1) {
                return (ClassDescriptor) _Collections.m28179M0(listM28612a);
            }
            throw new IllegalStateException(("Multiple classes with same name are generated: " + listM28612a).toString());
        }
    }

    public /* synthetic */ LazyJavaClassMemberScope(context4 context4Var, ClassDescriptor classDescriptor, InterfaceC2681g interfaceC2681g, boolean z9, LazyJavaClassMemberScope lazyJavaClassMemberScope, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context4Var, classDescriptor, interfaceC2681g, z9, (i10 & 16) != 0 ? null : lazyJavaClassMemberScope);
    }

    /* JADX INFO: renamed from: k0 */
    public static /* synthetic */ JavaPropertyDescriptor m13182k0(LazyJavaClassMemberScope lazyJavaClassMemberScope, InterfaceC2692r interfaceC2692r, KotlinType2 kotlinType2, Modality modality, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            kotlinType2 = null;
        }
        return lazyJavaClassMemberScope.m13212j0(interfaceC2692r, kotlinType2, modality);
    }

    /* JADX INFO: renamed from: A0 */
    public final Set<PropertyDescriptor2> m13183A0(Name2 name2) {
        Collection<KotlinType2> collectionM13205c0 = m13205c0();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionM13205c0.iterator();
        while (it.hasNext()) {
            Collection<? extends PropertyDescriptor2> collectionMo1452a = ((KotlinType2) it.next()).mo259p().mo1452a(name2, LookupLocation3.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(collectionMo1452a, 10));
            Iterator<T> it2 = collectionMo1452a.iterator();
            while (it2.hasNext()) {
                arrayList2.add((PropertyDescriptor2) it2.next());
            }
            MutableCollections.m28640C(arrayList, arrayList2);
        }
        return _Collections.m28202d1(arrayList);
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m13184B0(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        String strM15870c = methodSignatureMapping4.m15870c(simpleFunctionDescriptor, false, false, 2, null);
        FunctionDescriptor functionDescriptorMo1426a = functionDescriptor.mo7899H0();
        Intrinsics3.m34266f(functionDescriptorMo1426a, "getOriginal(...)");
        return Intrinsics3.m34262b(strM15870c, methodSignatureMapping4.m15870c(functionDescriptorMo1426a, false, false, 2, null)) && !m13221p0(simpleFunctionDescriptor, functionDescriptor);
    }

    /* JADX INFO: renamed from: C0 */
    public final boolean m13186C0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        List<Name2> listM10868a = propertiesConventionUtil.m10868a(name);
        if (!(listM10868a instanceof Collection) || !listM10868a.isEmpty()) {
            Iterator<T> it = listM10868a.iterator();
            while (it.hasNext()) {
                Set<PropertyDescriptor2> setM13183A0 = m13183A0((Name2) it.next());
                if (!(setM13183A0 instanceof Collection) || !setM13183A0.isEmpty()) {
                    for (PropertyDescriptor2 propertyDescriptor2 : setM13183A0) {
                        if (m13219o0(propertyDescriptor2, new i(simpleFunctionDescriptor, this))) {
                            if (!propertyDescriptor2.mo1440c0()) {
                                String strM29900d = simpleFunctionDescriptor.getName().m29900d();
                                Intrinsics3.m34266f(strM29900d, "asString(...)");
                                if (!JvmAbi.m10844d(strM29900d)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (m13222q0(simpleFunctionDescriptor) || m13197L0(simpleFunctionDescriptor) || m13226s0(simpleFunctionDescriptor)) ? false : true;
    }

    /* JADX INFO: renamed from: D0 */
    public final SimpleFunctionDescriptor m13187D0(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1, Collection<? extends SimpleFunctionDescriptor> collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM13210h0;
        FunctionDescriptor functionDescriptorM10952k = specialBuiltinMembers3.m10952k(simpleFunctionDescriptor);
        if (functionDescriptorM10952k == null || (simpleFunctionDescriptorM13210h0 = m13210h0(functionDescriptorM10952k, function1)) == null) {
            return null;
        }
        if (!m13186C0(simpleFunctionDescriptorM13210h0)) {
            simpleFunctionDescriptorM13210h0 = null;
        }
        if (simpleFunctionDescriptorM13210h0 != null) {
            return m13209g0(simpleFunctionDescriptorM13210h0, functionDescriptorM10952k, collection);
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public final SimpleFunctionDescriptor m13188E0(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1, Name2 name2, Collection<? extends SimpleFunctionDescriptor> collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) specialBuiltinMembers.m10877d(simpleFunctionDescriptor);
        if (simpleFunctionDescriptor2 == null) {
            return null;
        }
        String strM10875b = specialBuiltinMembers.m10875b(simpleFunctionDescriptor2);
        Intrinsics3.m34264d(strM10875b);
        Name2 name2M29897j = Name2.m29897j(strM10875b);
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        Iterator<? extends SimpleFunctionDescriptor> it = function1.invoke(name2M29897j).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorM13215m0 = m13215m0(it.next(), name2);
            if (m13224r0(simpleFunctionDescriptor2, simpleFunctionDescriptorM13215m0)) {
                return m13209g0(simpleFunctionDescriptorM13215m0, simpleFunctionDescriptor2, collection);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public final SimpleFunctionDescriptor m13189F0(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        if (!simpleFunctionDescriptor.isSuspend()) {
            return null;
        }
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        Iterator<T> it = function1.invoke(name).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorM13217n0 = m13217n0((SimpleFunctionDescriptor) it.next());
            if (simpleFunctionDescriptorM13217n0 == null || !m13221p0(simpleFunctionDescriptorM13217n0, simpleFunctionDescriptor)) {
                simpleFunctionDescriptorM13217n0 = null;
            }
            if (simpleFunctionDescriptorM13217n0 != null) {
                return simpleFunctionDescriptorM13217n0;
            }
        }
        return null;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: G */
    public boolean mo13190G(JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics3.m34267g(javaMethodDescriptor, "<this>");
        if (this.f11878o.mo9775t()) {
            return false;
        }
        return m13186C0(javaMethodDescriptor);
    }

    /* JADX INFO: renamed from: G0 */
    public void m13191G0(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        utils4.m10248a(m13284w().m12752a().m12727l(), location, mo13185C(), name);
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: H */
    public LazyJavaScope.a mo13192H(InterfaceC2692r method, List<? extends TypeParameterDescriptor> methodTypeParameters, KotlinType2 returnType, List<? extends ValueParameterDescriptor> valueParameters) {
        Intrinsics3.m34267g(method, "method");
        Intrinsics3.m34267g(methodTypeParameters, "methodTypeParameters");
        Intrinsics3.m34267g(returnType, "returnType");
        Intrinsics3.m34267g(valueParameters, "valueParameters");
        SignaturePropagator.b bVarMo11660b = m13284w().m12752a().m12734s().mo11660b(method, mo13185C(), returnType, null, valueParameters, methodTypeParameters);
        Intrinsics3.m34266f(bVarMo11660b, "resolvePropagatedSignature(...)");
        KotlinType2 kotlinType2M11665d = bVarMo11660b.m11665d();
        Intrinsics3.m34266f(kotlinType2M11665d, "getReturnType(...)");
        KotlinType2 kotlinType2M11664c = bVarMo11660b.m11664c();
        List<ValueParameterDescriptor> listM11667f = bVarMo11660b.m11667f();
        Intrinsics3.m34266f(listM11667f, "getValueParameters(...)");
        List<TypeParameterDescriptor> listM11666e = bVarMo11660b.m11666e();
        Intrinsics3.m34266f(listM11666e, "getTypeParameters(...)");
        boolean zM11668g = bVarMo11660b.m11668g();
        List<String> listM11663b = bVarMo11660b.m11663b();
        Intrinsics3.m34266f(listM11663b, "getErrors(...)");
        return new LazyJavaScope.a(kotlinType2M11665d, kotlinType2M11664c, listM11667f, listM11666e, zM11668g, listM11663b);
    }

    /* JADX INFO: renamed from: H0 */
    public final JavaClassConstructorDescriptor m13193H0(InterfaceC2685k interfaceC2685k) {
        ClassDescriptor classDescriptorMo13185C = mo13185C();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM11872q1 = JavaClassConstructorDescriptor.m11872q1(classDescriptorMo13185C, LazyJavaAnnotations2.m12747a(m13284w(), interfaceC2685k), false, m13284w().m12752a().m12735t().mo9324a(interfaceC2685k));
        Intrinsics3.m34266f(javaClassConstructorDescriptorM11872q1, "createJavaConstructor(...)");
        context4 context4VarM12709e = context.m12709e(m13284w(), javaClassConstructorDescriptorM11872q1, interfaceC2685k, classDescriptorMo13185C.mo4440t().size());
        LazyJavaScope.b bVarM13278K = m13278K(context4VarM12709e, javaClassConstructorDescriptorM11872q1, interfaceC2685k.mo9794i());
        List<TypeParameterDescriptor> listMo4440t = classDescriptorMo13185C.mo4440t();
        Intrinsics3.m34266f(listMo4440t, "getDeclaredTypeParameters(...)");
        List<InterfaceC2699y> typeParameters = interfaceC2685k.getTypeParameters();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorMo12763a = context4VarM12709e.m12757f().mo12763a((InterfaceC2699y) it.next());
            Intrinsics3.m34264d(typeParameterDescriptorMo12763a);
            arrayList.add(typeParameterDescriptorMo12763a);
        }
        javaClassConstructorDescriptorM11872q1.m8029o1(bVarM13278K.m13293a(), utils5.m10913d(interfaceC2685k.getVisibility()), _Collections.m28174H0(listMo4440t, arrayList));
        javaClassConstructorDescriptorM11872q1.mo8070V0(false);
        javaClassConstructorDescriptorM11872q1.mo8071W0(bVarM13278K.m13294b());
        javaClassConstructorDescriptorM11872q1.m8077d1(classDescriptorMo13185C.mo6912r());
        context4VarM12709e.m12752a().m12723h().mo11653a(interfaceC2685k, javaClassConstructorDescriptorM11872q1);
        return javaClassConstructorDescriptorM11872q1;
    }

    /* JADX INFO: renamed from: I0 */
    public final JavaMethodDescriptor m13194I0(InterfaceC2697w interfaceC2697w) {
        JavaMethodDescriptor javaMethodDescriptorM11877m1 = JavaMethodDescriptor.m11877m1(mo13185C(), LazyJavaAnnotations2.m12747a(m13284w(), interfaceC2697w), interfaceC2697w.getName(), m13284w().m12752a().m12735t().mo9324a(interfaceC2697w), true);
        Intrinsics3.m34266f(javaMethodDescriptorM11877m1, "createJavaMethod(...)");
        javaMethodDescriptorM11877m1.mo7960l1(null, mo13234z(), Collections4.m28624m(), Collections4.m28624m(), Collections4.m28624m(), m13284w().m12758g().m13600o(interfaceC2697w.getType(), JavaTypeAttributes2.m13585b(TypeUsage.COMMON, false, false, null, 6, null)), Modality.Companion.m6862a(false, false, true), DescriptorVisibilities.f5889e, null);
        javaMethodDescriptorM11877m1.m11880p1(false, false);
        m13284w().m12752a().m12723h().mo11656d(interfaceC2697w, javaMethodDescriptorM11877m1);
        return javaMethodDescriptorM11877m1;
    }

    /* JADX INFO: renamed from: J0 */
    public final Collection<SimpleFunctionDescriptor> m13195J0(Name2 name2) {
        Collection<InterfaceC2692r> collectionMo13132c = m13286y().invoke().mo13132c(name2);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo13132c, 10));
        Iterator<T> it = collectionMo13132c.iterator();
        while (it.hasNext()) {
            arrayList.add(m13276I((InterfaceC2692r) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K0 */
    public final Collection<SimpleFunctionDescriptor> m13196K0(Name2 name2) {
        Set<SimpleFunctionDescriptor> setM13233y0 = m13233y0(name2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM13233y0) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (!specialBuiltinMembers.m10874a(simpleFunctionDescriptor) && specialBuiltinMembers3.m10952k(simpleFunctionDescriptor) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L0 */
    public final boolean m13197L0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        specialBuiltinMembers3 specialbuiltinmembers3 = specialBuiltinMembers3.f9491o;
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        if (!specialbuiltinmembers3.m10955l(name)) {
            return false;
        }
        Name2 name2 = simpleFunctionDescriptor.getName();
        Intrinsics3.m34266f(name2, "getName(...)");
        Set<SimpleFunctionDescriptor> setM13233y0 = m13233y0(name2);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setM13233y0.iterator();
        while (it.hasNext()) {
            FunctionDescriptor functionDescriptorM10952k = specialBuiltinMembers3.m10952k((SimpleFunctionDescriptor) it.next());
            if (functionDescriptorM10952k != null) {
                arrayList.add(functionDescriptorM10952k);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (m13184B0(simpleFunctionDescriptor, (FunctionDescriptor) it2.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: V */
    public final void m13198V(List<ValueParameterDescriptor> list, ConstructorDescriptor constructorDescriptor, int i10, InterfaceC2692r interfaceC2692r, KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        Annotations3 annotations3M7218b = Annotations3.f6132a.m7218b();
        Name2 name = interfaceC2692r.getName();
        KotlinType2 kotlinType2M582n = TypeUtils.m582n(kotlinType2);
        Intrinsics3.m34266f(kotlinType2M582n, "makeNotNullable(...)");
        list.add(new ValueParameterDescriptorImpl(constructorDescriptor, null, i10, annotations3M7218b, name, kotlinType2M582n, interfaceC2692r.mo9804L(), false, false, kotlinType3 != null ? TypeUtils.m582n(kotlinType3) : null, m13284w().m12752a().m12735t().mo9324a(interfaceC2692r)));
    }

    /* JADX INFO: renamed from: W */
    public final void m13199W(Collection<SimpleFunctionDescriptor> collection, Name2 name2, Collection<? extends SimpleFunctionDescriptor> collection2, boolean z9) {
        Collection<? extends SimpleFunctionDescriptor> collectionM11632d = DescriptorResolverUtils.m11632d(name2, collection2, collection, mo13185C(), m13284w().m12752a().m12718c(), m13284w().m12752a().m12726k().mo889a());
        Intrinsics3.m34266f(collectionM11632d, "resolveOverridesForNonStaticMembers(...)");
        if (!z9) {
            collection.addAll(collectionM11632d);
            return;
        }
        List listM28174H0 = _Collections.m28174H0(collection, collectionM11632d);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionM11632d, 10));
        for (SimpleFunctionDescriptor simpleFunctionDescriptorM13209g0 : collectionM11632d) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) specialBuiltinMembers.m10878e(simpleFunctionDescriptorM13209g0);
            if (simpleFunctionDescriptor == null) {
                Intrinsics3.m34264d(simpleFunctionDescriptorM13209g0);
            } else {
                Intrinsics3.m34264d(simpleFunctionDescriptorM13209g0);
                simpleFunctionDescriptorM13209g0 = m13209g0(simpleFunctionDescriptorM13209g0, simpleFunctionDescriptor, listM28174H0);
            }
            arrayList.add(simpleFunctionDescriptorM13209g0);
        }
        collection.addAll(arrayList);
    }

    /* JADX INFO: renamed from: X */
    public final void m13200X(Name2 name2, Collection<? extends SimpleFunctionDescriptor> collection, Collection<? extends SimpleFunctionDescriptor> collection2, Collection<SimpleFunctionDescriptor> collection3, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        for (SimpleFunctionDescriptor simpleFunctionDescriptor : collection2) {
            collections.m7228a(collection3, m13188E0(simpleFunctionDescriptor, function1, name2, collection));
            collections.m7228a(collection3, m13187D0(simpleFunctionDescriptor, function1, collection));
            collections.m7228a(collection3, m13189F0(simpleFunctionDescriptor, function1));
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m13201Y(Set<? extends PropertyDescriptor2> set, Collection<PropertyDescriptor2> collection, Set<PropertyDescriptor2> set2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        for (PropertyDescriptor2 propertyDescriptor2 : set) {
            JavaPropertyDescriptor javaPropertyDescriptorM13211i0 = m13211i0(propertyDescriptor2, function1);
            if (javaPropertyDescriptorM13211i0 != null) {
                collection.add(javaPropertyDescriptorM13211i0);
                if (set2 != null) {
                    set2.add(propertyDescriptor2);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m13202Z(Name2 name2, Collection<PropertyDescriptor2> collection) {
        InterfaceC2692r interfaceC2692r = (InterfaceC2692r) _Collections.m28180N0(m13286y().invoke().mo13132c(name2));
        if (interfaceC2692r == null) {
            return;
        }
        collection.add(m13182k0(this, interfaceC2692r, null, Modality.FINAL, 2, null));
    }

    @Override // p228W7.LazyJavaScope, p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        m13191G0(name, location);
        return super.mo1452a(name, location);
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<Name2> mo13216n(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Collection<KotlinType2> collectionMo288p = mo13185C().mo4437h().mo288p();
        Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
        LinkedHashSet<Name2> linkedHashSet = new LinkedHashSet<>();
        Iterator<T> it = collectionMo288p.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(linkedHashSet, ((KotlinType2) it.next()).mo259p().mo1453b());
        }
        linkedHashSet.addAll(m13286y().invoke().mo13130a());
        linkedHashSet.addAll(m13286y().invoke().mo13134e());
        linkedHashSet.addAll(mo13213l(kindFilter, function1));
        linkedHashSet.addAll(m13284w().m12752a().m12738w().mo37782d(m13284w(), mo13185C()));
        return linkedHashSet;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public DeclaredMemberIndex mo13220p() {
        return new DeclaredMemberIndex(this.f11878o, a.f11885e);
    }

    @Override // p228W7.LazyJavaScope, p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        m13191G0(name, location);
        return super.mo1454c(name, location);
    }

    /* JADX INFO: renamed from: c0 */
    public final Collection<KotlinType2> m13205c0() {
        if (!this.f11879p) {
            return m13284w().m12752a().m12726k().mo890d().mo869g(mo13185C());
        }
        Collection<KotlinType2> collectionMo288p = mo13185C().mo4437h().mo288p();
        Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
        return collectionMo288p;
    }

    /* JADX INFO: renamed from: d0 */
    public final List<ValueParameterDescriptor> m13206d0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        Tuples tuples;
        Collection<InterfaceC2692r> collectionMo9758M = this.f11878o.mo9758M();
        ArrayList arrayList = new ArrayList(collectionMo9758M.size());
        JavaTypeAttributes javaTypeAttributesM13585b = JavaTypeAttributes2.m13585b(TypeUsage.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionMo9758M) {
            if (Intrinsics3.m34262b(((InterfaceC2692r) obj).getName(), JvmAnnotationNames.f9408c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Tuples tuples2 = new Tuples(arrayList2, arrayList3);
        List list = (List) tuples2.m27664a();
        List<InterfaceC2692r> list2 = (List) tuples2.m27665b();
        list.size();
        InterfaceC2692r interfaceC2692r = (InterfaceC2692r) _Collections.m28216n0(list);
        if (interfaceC2692r != null) {
            javaTypes6 returnType = interfaceC2692r.getReturnType();
            if (returnType instanceof javaTypes3) {
                javaTypes3 javatypes3 = (javaTypes3) returnType;
                tuples = new Tuples(m13284w().m12758g().m13598k(javatypes3, javaTypeAttributesM13585b, true), m13284w().m12758g().m13600o(javatypes3.mo9751q(), javaTypeAttributesM13585b));
            } else {
                tuples = new Tuples(m13284w().m12758g().m13600o(returnType, javaTypeAttributesM13585b), null);
            }
            m13198V(arrayList, classConstructorDescriptorImpl, 0, interfaceC2692r, (KotlinType2) tuples.m27664a(), (KotlinType2) tuples.m27665b());
        }
        int i10 = 0;
        int i11 = interfaceC2692r == null ? 0 : 1;
        for (InterfaceC2692r interfaceC2692r2 : list2) {
            m13198V(arrayList, classConstructorDescriptorImpl, i10 + i11, interfaceC2692r2, m13284w().m12758g().m13600o(interfaceC2692r2.getReturnType(), javaTypeAttributesM13585b), null);
            i10++;
        }
        return arrayList;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        storage4<Name2, ClassDescriptor> storage4Var;
        ClassDescriptor classDescriptorInvoke;
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        m13191G0(name, location);
        LazyJavaClassMemberScope lazyJavaClassMemberScope = (LazyJavaClassMemberScope) m13272B();
        return (lazyJavaClassMemberScope == null || (storage4Var = lazyJavaClassMemberScope.f11884u) == null || (classDescriptorInvoke = storage4Var.invoke(name)) == null) ? this.f11884u.invoke(name) : classDescriptorInvoke;
    }

    /* JADX INFO: renamed from: e0 */
    public final ClassConstructorDescriptor m13207e0() {
        boolean zMo9775t = this.f11878o.mo9775t();
        if ((this.f11878o.mo9755H() || !this.f11878o.mo9777w()) && !zMo9775t) {
            return null;
        }
        ClassDescriptor classDescriptorMo13185C = mo13185C();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM11872q1 = JavaClassConstructorDescriptor.m11872q1(classDescriptorMo13185C, Annotations3.f6132a.m7218b(), true, m13284w().m12752a().m12735t().mo9324a(this.f11878o));
        Intrinsics3.m34266f(javaClassConstructorDescriptorM11872q1, "createJavaConstructor(...)");
        List<ValueParameterDescriptor> listM13206d0 = zMo9775t ? m13206d0(javaClassConstructorDescriptorM11872q1) : Collections.emptyList();
        javaClassConstructorDescriptorM11872q1.mo8071W0(false);
        javaClassConstructorDescriptorM11872q1.m8028n1(listM13206d0, m13231w0(classDescriptorMo13185C));
        javaClassConstructorDescriptorM11872q1.mo8070V0(true);
        javaClassConstructorDescriptorM11872q1.m8077d1(classDescriptorMo13185C.mo6912r());
        m13284w().m12752a().m12723h().mo11653a(this.f11878o, javaClassConstructorDescriptorM11872q1);
        return javaClassConstructorDescriptorM11872q1;
    }

    /* JADX INFO: renamed from: f0 */
    public final ClassConstructorDescriptor m13208f0() {
        ClassDescriptor classDescriptorMo13185C = mo13185C();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM11872q1 = JavaClassConstructorDescriptor.m11872q1(classDescriptorMo13185C, Annotations3.f6132a.m7218b(), true, m13284w().m12752a().m12735t().mo9324a(this.f11878o));
        Intrinsics3.m34266f(javaClassConstructorDescriptorM11872q1, "createJavaConstructor(...)");
        List<ValueParameterDescriptor> listM13214l0 = m13214l0(javaClassConstructorDescriptorM11872q1);
        javaClassConstructorDescriptorM11872q1.mo8071W0(false);
        javaClassConstructorDescriptorM11872q1.m8028n1(listM13214l0, m13231w0(classDescriptorMo13185C));
        javaClassConstructorDescriptorM11872q1.mo8070V0(false);
        javaClassConstructorDescriptorM11872q1.m8077d1(classDescriptorMo13185C.mo6912r());
        return javaClassConstructorDescriptorM11872q1;
    }

    /* JADX INFO: renamed from: g0 */
    public final SimpleFunctionDescriptor m13209g0(SimpleFunctionDescriptor simpleFunctionDescriptor, CallableDescriptor callableDescriptor, Collection<? extends SimpleFunctionDescriptor> collection) {
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return simpleFunctionDescriptor;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : collection) {
            if (!Intrinsics3.m34262b(simpleFunctionDescriptor, simpleFunctionDescriptor2) && simpleFunctionDescriptor2.mo6993Y() == null && m13221p0(simpleFunctionDescriptor2, callableDescriptor)) {
                FunctionDescriptor functionDescriptorBuild = simpleFunctionDescriptor.mo1401s().mo1417o().build();
                Intrinsics3.m34264d(functionDescriptorBuild);
                return (SimpleFunctionDescriptor) functionDescriptorBuild;
            }
        }
        return simpleFunctionDescriptor;
    }

    /* JADX INFO: renamed from: h0 */
    public final SimpleFunctionDescriptor m13210h0(FunctionDescriptor functionDescriptor, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        Object next;
        Name2 name = functionDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        Iterator<T> it = function1.invoke(name).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!m13184B0((SimpleFunctionDescriptor) next, functionDescriptor));
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) next;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo1401s = simpleFunctionDescriptor.mo1401s();
        List<ValueParameterDescriptor> listMo1444i = functionDescriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo1444i, 10));
        Iterator<T> it2 = listMo1444i.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it2.next()).getType());
        }
        List<ValueParameterDescriptor> listMo1444i2 = simpleFunctionDescriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i2, "getValueParameters(...)");
        aVarMo1401s.mo1405c(util3.m11883a(arrayList, listMo1444i2, functionDescriptor));
        aVarMo1401s.mo1422t();
        aVarMo1401s.mo1407e();
        aVarMo1401s.mo1408f(JavaMethodDescriptor.f10474O, Boolean.TRUE);
        return (SimpleFunctionDescriptor) aVarMo1401s.build();
    }

    /* JADX INFO: renamed from: i0 */
    public final JavaPropertyDescriptor m13211i0(PropertyDescriptor2 propertyDescriptor2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM13230v0;
        PropertySetterDescriptorImpl propertySetterDescriptorImplM35160m = null;
        if (!m13219o0(propertyDescriptor2, function1)) {
            return null;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM13229u0 = m13229u0(propertyDescriptor2, function1);
        Intrinsics3.m34264d(simpleFunctionDescriptorM13229u0);
        if (propertyDescriptor2.mo1440c0()) {
            simpleFunctionDescriptorM13230v0 = m13230v0(propertyDescriptor2, function1);
            Intrinsics3.m34264d(simpleFunctionDescriptorM13230v0);
        } else {
            simpleFunctionDescriptorM13230v0 = null;
        }
        if (simpleFunctionDescriptorM13230v0 != null) {
            simpleFunctionDescriptorM13230v0.mo1448k();
            simpleFunctionDescriptorM13229u0.mo1448k();
        }
        JavaForKotlinOverridePropertyDescriptor javaForKotlinOverridePropertyDescriptor = new JavaForKotlinOverridePropertyDescriptor(mo13185C(), simpleFunctionDescriptorM13229u0, simpleFunctionDescriptorM13230v0, propertyDescriptor2);
        KotlinType2 returnType = simpleFunctionDescriptorM13229u0.getReturnType();
        Intrinsics3.m34264d(returnType);
        javaForKotlinOverridePropertyDescriptor.m7922Y0(returnType, Collections4.m28624m(), mo13234z(), null, Collections4.m28624m());
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM35158k = DescriptorFactory.m35158k(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorM13229u0.getAnnotations(), false, false, false, simpleFunctionDescriptorM13229u0.getSource());
        propertyGetterDescriptorImplM35158k.m7902K0(simpleFunctionDescriptorM13229u0);
        propertyGetterDescriptorImplM35158k.m7949N0(javaForKotlinOverridePropertyDescriptor.getType());
        Intrinsics3.m34266f(propertyGetterDescriptorImplM35158k, "apply(...)");
        if (simpleFunctionDescriptorM13230v0 != null) {
            List<ValueParameterDescriptor> listMo1444i = simpleFunctionDescriptorM13230v0.mo1444i();
            Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) _Collections.m28216n0(listMo1444i);
            if (valueParameterDescriptor == null) {
                throw new AssertionError("No parameter found for " + simpleFunctionDescriptorM13230v0);
            }
            propertySetterDescriptorImplM35160m = DescriptorFactory.m35160m(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorM13230v0.getAnnotations(), valueParameterDescriptor.getAnnotations(), false, false, false, simpleFunctionDescriptorM13230v0.getVisibility(), simpleFunctionDescriptorM13230v0.getSource());
            propertySetterDescriptorImplM35160m.m7902K0(simpleFunctionDescriptorM13230v0);
        }
        javaForKotlinOverridePropertyDescriptor.m7916R0(propertyGetterDescriptorImplM35158k, propertySetterDescriptorImplM35160m);
        return javaForKotlinOverridePropertyDescriptor;
    }

    /* JADX INFO: renamed from: j0 */
    public final JavaPropertyDescriptor m13212j0(InterfaceC2692r interfaceC2692r, KotlinType2 kotlinType2, Modality modality) {
        JavaPropertyDescriptor javaPropertyDescriptorM11882c1 = JavaPropertyDescriptor.m11882c1(mo13185C(), LazyJavaAnnotations2.m12747a(m13284w(), interfaceC2692r), modality, utils5.m10913d(interfaceC2692r.getVisibility()), false, interfaceC2692r.getName(), m13284w().m12752a().m12735t().mo9324a(interfaceC2692r), false);
        Intrinsics3.m34266f(javaPropertyDescriptorM11882c1, "create(...)");
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM35151d = DescriptorFactory.m35151d(javaPropertyDescriptorM11882c1, Annotations3.f6132a.m7218b());
        Intrinsics3.m34266f(propertyGetterDescriptorImplM35151d, "createDefaultGetter(...)");
        javaPropertyDescriptorM11882c1.m7916R0(propertyGetterDescriptorImplM35151d, null);
        KotlinType2 kotlinType2M13281q = kotlinType2 == null ? m13281q(interfaceC2692r, context.m12710f(m13284w(), javaPropertyDescriptorM11882c1, interfaceC2692r, 0, 4, null)) : kotlinType2;
        javaPropertyDescriptorM11882c1.m7922Y0(kotlinType2M13281q, Collections4.m28624m(), mo13234z(), null, Collections4.m28624m());
        propertyGetterDescriptorImplM35151d.m7949N0(kotlinType2M13281q);
        return javaPropertyDescriptorM11882c1;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: l */
    public Set<Name2> mo13213l(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        return _Sets.m28329l(this.f11881r.invoke(), this.f11883t.invoke().keySet());
    }

    /* JADX INFO: renamed from: l0 */
    public final List<ValueParameterDescriptor> m13214l0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        Collection<InterfaceC2697w> collectionMo9773n = this.f11878o.mo9773n();
        ArrayList arrayList = new ArrayList(collectionMo9773n.size());
        JavaTypeAttributes javaTypeAttributesM13585b = JavaTypeAttributes2.m13585b(TypeUsage.COMMON, false, false, null, 6, null);
        Iterator<InterfaceC2697w> it = collectionMo9773n.iterator();
        int i10 = 0;
        while (true) {
            int i11 = i10;
            if (!it.hasNext()) {
                return arrayList;
            }
            i10 = i11 + 1;
            InterfaceC2697w next = it.next();
            KotlinType2 kotlinType2M13600o = m13284w().m12758g().m13600o(next.getType(), javaTypeAttributesM13585b);
            arrayList.add(new ValueParameterDescriptorImpl(classConstructorDescriptorImpl, null, i11, Annotations3.f6132a.m7218b(), next.getName(), kotlinType2M13600o, false, false, false, next.mo9813h() ? m13284w().m12752a().m12728m().mo1431o().m3987k(kotlinType2M13600o) : null, m13284w().m12752a().m12735t().mo9324a(next)));
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final SimpleFunctionDescriptor m13215m0(SimpleFunctionDescriptor simpleFunctionDescriptor, Name2 name2) {
        FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo1401s = simpleFunctionDescriptor.mo1401s();
        aVarMo1401s.mo1418p(name2);
        aVarMo1401s.mo1422t();
        aVarMo1401s.mo1407e();
        FunctionDescriptor functionDescriptorBuild = aVarMo1401s.build();
        Intrinsics3.m34264d(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX INFO: renamed from: n0 */
    public final SimpleFunctionDescriptor m13217n0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        FqName fqNameM29886l;
        FqNameUnsafe fqNameUnsafeM37640m;
        List<ValueParameterDescriptor> listMo1444i = simpleFunctionDescriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) _Collections.m28227y0(listMo1444i);
        if (valueParameterDescriptor != null) {
            ClassifierDescriptor classifierDescriptorMo290r = valueParameterDescriptor.getType().mo253J0().mo290r();
            if (classifierDescriptorMo290r == null || (fqNameUnsafeM37640m = DescriptorUtils2.m37640m(classifierDescriptorMo290r)) == null) {
                fqNameM29886l = null;
            } else {
                if (!fqNameUnsafeM37640m.m29880f()) {
                    fqNameUnsafeM37640m = null;
                }
                if (fqNameUnsafeM37640m != null) {
                    fqNameM29886l = fqNameUnsafeM37640m.m29886l();
                } else {
                    fqNameM29886l = null;
                }
            }
            if (!Intrinsics3.m34262b(fqNameM29886l, StandardNames.f2747t)) {
                valueParameterDescriptor = null;
            }
            if (valueParameterDescriptor != null) {
                FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo1401s = simpleFunctionDescriptor.mo1401s();
                List<ValueParameterDescriptor> listMo1444i2 = simpleFunctionDescriptor.mo1444i();
                Intrinsics3.m34266f(listMo1444i2, "getValueParameters(...)");
                SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) aVarMo1401s.mo1405c(_Collections.m28203e0(listMo1444i2, 1)).mo1421s(valueParameterDescriptor.getType().mo251H0().get(0).getType()).build();
                SimpleFunctionDescriptorImpl simpleFunctionDescriptorImpl = (SimpleFunctionDescriptorImpl) simpleFunctionDescriptor2;
                if (simpleFunctionDescriptorImpl != null) {
                    simpleFunctionDescriptorImpl.m8078e1(true);
                }
                return simpleFunctionDescriptor2;
            }
        }
        return null;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: o */
    public void mo13218o(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics3.m34267g(result, "result");
        Intrinsics3.m34267g(name, "name");
        if (this.f11878o.mo9776v() && m13286y().invoke().mo13133d(name) != null) {
            if (result.isEmpty()) {
                InterfaceC2697w interfaceC2697wMo13133d = m13286y().invoke().mo13133d(name);
                Intrinsics3.m34264d(interfaceC2697wMo13133d);
                result.add(m13194I0(interfaceC2697wMo13133d));
            } else {
                Iterator<T> it = result.iterator();
                while (it.hasNext()) {
                    if (((SimpleFunctionDescriptor) it.next()).mo1444i().isEmpty()) {
                    }
                }
                InterfaceC2697w interfaceC2697wMo13133d2 = m13286y().invoke().mo13133d(name);
                Intrinsics3.m34264d(interfaceC2697wMo13133d2);
                result.add(m13194I0(interfaceC2697wMo13133d2));
            }
        }
        m13284w().m12752a().m12738w().mo37781c(m13284w(), mo13185C(), name, result);
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m13219o0(PropertyDescriptor2 propertyDescriptor2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        if (JavaDescriptorUtil.m13138a(propertyDescriptor2)) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM13229u0 = m13229u0(propertyDescriptor2, function1);
        SimpleFunctionDescriptor simpleFunctionDescriptorM13230v0 = m13230v0(propertyDescriptor2, function1);
        if (simpleFunctionDescriptorM13229u0 == null) {
            return false;
        }
        if (propertyDescriptor2.mo1440c0()) {
            return simpleFunctionDescriptorM13230v0 != null && simpleFunctionDescriptorM13230v0.mo1448k() == simpleFunctionDescriptorM13229u0.mo1448k();
        }
        return true;
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m13221p0(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        OverridingUtil.i.a aVarM35270c = OverridingUtil.f37450f.m35255F(callableDescriptor2, callableDescriptor, true).m35270c();
        Intrinsics3.m34266f(aVarM35270c, "getResult(...)");
        return aVarM35270c == OverridingUtil.i.a.OVERRIDABLE && !JavaIncompatibilityRulesOverridabilityCondition.f9519a.m11001a(callableDescriptor2, callableDescriptor);
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m13222q0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SpecialGenericSignatures.a aVar = SpecialGenericSignatures.f9457a;
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        Name2 name2M10894b = aVar.m10894b(name);
        if (name2M10894b == null) {
            return false;
        }
        Set<SimpleFunctionDescriptor> setM13233y0 = m13233y0(name2M10894b);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM13233y0) {
            if (specialBuiltinMembers.m10874a((SimpleFunctionDescriptor) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM13215m0 = m13215m0(simpleFunctionDescriptor, name2M10894b);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (m13224r0((SimpleFunctionDescriptor) it.next(), simpleFunctionDescriptorM13215m0)) {
                return true;
            }
        }
        return false;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: r */
    public void mo13223r(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics3.m34267g(result, "result");
        Intrinsics3.m34267g(name, "name");
        Set<SimpleFunctionDescriptor> setM13233y0 = m13233y0(name);
        if (!SpecialGenericSignatures.f9457a.m10903k(name) && !specialBuiltinMembers3.f9491o.m10955l(name)) {
            if (!(setM13233y0 instanceof Collection) || !setM13233y0.isEmpty()) {
                Iterator<T> it = setM13233y0.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((FunctionDescriptor) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : setM13233y0) {
                if (m13186C0((SimpleFunctionDescriptor) obj)) {
                    arrayList.add(obj);
                }
            }
            m13199W(result, name, arrayList, false);
            return;
        }
        SmartSet smartSetM7265a = SmartSet.f6169j.m7265a();
        Collection<? extends SimpleFunctionDescriptor> collectionM11632d = DescriptorResolverUtils.m11632d(name, setM13233y0, Collections4.m28624m(), mo13185C(), ErrorReporter.f41642a, m13284w().m12752a().m12726k().mo889a());
        Intrinsics3.m34266f(collectionM11632d, "resolveOverridesForNonStaticMembers(...)");
        m13200X(name, result, collectionM11632d, result, new b(this));
        m13200X(name, result, collectionM11632d, smartSetM7265a, new c(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setM13233y0) {
            if (m13186C0((SimpleFunctionDescriptor) obj2)) {
                arrayList2.add(obj2);
            }
        }
        m13199W(result, name, _Collections.m28174H0(arrayList2, smartSetM7265a), true);
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m13224r0(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        if (specialBuiltinMembers2.f9489o.m10949k(simpleFunctionDescriptor)) {
            functionDescriptor = functionDescriptor.mo7899H0();
        }
        Intrinsics3.m34264d(functionDescriptor);
        return m13221p0(functionDescriptor, simpleFunctionDescriptor);
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: s */
    public void mo13225s(Name2 name, Collection<PropertyDescriptor2> result) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(result, "result");
        if (this.f11878o.mo9775t()) {
            m13202Z(name, result);
        }
        Set<PropertyDescriptor2> setM13183A0 = m13183A0(name);
        if (setM13183A0.isEmpty()) {
            return;
        }
        SmartSet.b bVar = SmartSet.f6169j;
        SmartSet smartSetM7265a = bVar.m7265a();
        SmartSet smartSetM7265a2 = bVar.m7265a();
        m13201Y(setM13183A0, result, smartSetM7265a, new d());
        m13201Y(_Sets.m28327j(setM13183A0, smartSetM7265a), smartSetM7265a2, null, new e());
        Collection<? extends PropertyDescriptor2> collectionM11632d = DescriptorResolverUtils.m11632d(name, _Sets.m28329l(setM13183A0, smartSetM7265a2), result, mo13185C(), m13284w().m12752a().m12718c(), m13284w().m12752a().m12726k().mo889a());
        Intrinsics3.m34266f(collectionM11632d, "resolveOverridesForNonStaticMembers(...)");
        result.addAll(collectionM11632d);
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m13226s0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM13217n0 = m13217n0(simpleFunctionDescriptor);
        if (simpleFunctionDescriptorM13217n0 == null) {
            return false;
        }
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        Set<SimpleFunctionDescriptor> setM13233y0 = m13233y0(name);
        if ((setM13233y0 instanceof Collection) && setM13233y0.isEmpty()) {
            return false;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : setM13233y0) {
            if (simpleFunctionDescriptor2.isSuspend() && m13221p0(simpleFunctionDescriptorM13217n0, simpleFunctionDescriptor2)) {
                return true;
            }
        }
        return false;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: t */
    public Set<Name2> mo13227t(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        if (this.f11878o.mo9775t()) {
            return mo1453b();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(m13286y().invoke().mo13135f());
        Collection<KotlinType2> collectionMo288p = mo13185C().mo4437h().mo288p();
        Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
        Iterator<T> it = collectionMo288p.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(linkedHashSet, ((KotlinType2) it.next()).mo259p().mo1455d());
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: t0 */
    public final SimpleFunctionDescriptor m13228t0(PropertyDescriptor2 propertyDescriptor2, String str, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        Name2 name2M29897j = Name2.m29897j(str);
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        Iterator<T> it = function1.invoke(name2M29897j).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.mo1444i().size() == 0) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f560a;
                KotlinType2 returnType = simpleFunctionDescriptor2.getReturnType();
                if (returnType != null && kotlinTypeChecker.mo858b(returnType, propertyDescriptor2.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    @Override // p228W7.LazyJavaScope
    public String toString() {
        return "Lazy Java member scope for " + this.f11878o.mo9769d();
    }

    /* JADX INFO: renamed from: u0 */
    public final SimpleFunctionDescriptor m13229u0(PropertyDescriptor2 propertyDescriptor2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        PropertyGetterDescriptor getter = propertyDescriptor2.getGetter();
        PropertyGetterDescriptor propertyGetterDescriptor = getter != null ? (PropertyGetterDescriptor) specialBuiltinMembers.m10877d(getter) : null;
        String strM10966a = propertyGetterDescriptor != null ? ClassicBuiltinSpecialProperties.f9500a.m10966a(propertyGetterDescriptor) : null;
        if (strM10966a != null && !specialBuiltinMembers.m10879f(mo13185C(), propertyGetterDescriptor)) {
            return m13228t0(propertyDescriptor2, strM10966a, function1);
        }
        String strM29900d = propertyDescriptor2.getName().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        return m13228t0(propertyDescriptor2, JvmAbi.m10842b(strM29900d), function1);
    }

    /* JADX INFO: renamed from: v0 */
    public final SimpleFunctionDescriptor m13230v0(PropertyDescriptor2 propertyDescriptor2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        KotlinType2 returnType;
        String strM29900d = propertyDescriptor2.getName().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        Name2 name2M29897j = Name2.m29897j(JvmAbi.m10845e(strM29900d));
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        Iterator<T> it = function1.invoke(name2M29897j).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.mo1444i().size() == 1 && (returnType = simpleFunctionDescriptor2.getReturnType()) != null && KotlinBuiltIns.m3923C0(returnType)) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f560a;
                List<ValueParameterDescriptor> listMo1444i = simpleFunctionDescriptor2.mo1444i();
                Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
                if (kotlinTypeChecker.mo859c(((ValueParameterDescriptor) _Collections.m28179M0(listMo1444i)).getType(), propertyDescriptor2.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    /* JADX INFO: renamed from: w0 */
    public final DescriptorVisibility2 m13231w0(ClassDescriptor classDescriptor) {
        DescriptorVisibility2 visibility = classDescriptor.getVisibility();
        Intrinsics3.m34266f(visibility, "getVisibility(...)");
        if (!Intrinsics3.m34262b(visibility, JavaDescriptorVisibilities.f9516b)) {
            return visibility;
        }
        DescriptorVisibility2 PROTECTED_AND_PACKAGE = JavaDescriptorVisibilities.f9517c;
        Intrinsics3.m34266f(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
        return PROTECTED_AND_PACKAGE;
    }

    /* JADX INFO: renamed from: x0 */
    public final storage5<List<ClassConstructorDescriptor>> m13232x0() {
        return this.f11880q;
    }

    /* JADX INFO: renamed from: y0 */
    public final Set<SimpleFunctionDescriptor> m13233y0(Name2 name2) {
        Collection<KotlinType2> collectionM13205c0 = m13205c0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionM13205c0.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(linkedHashSet, ((KotlinType2) it.next()).mo259p().mo1454c(name2, LookupLocation3.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: z */
    public ReceiverParameterDescriptor mo13234z() {
        return DescriptorUtils.m35190l(mo13185C());
    }

    @Override // p228W7.LazyJavaScope
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo13185C() {
        return this.f11877n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassMemberScope(context4 c10, ClassDescriptor ownerDescriptor, InterfaceC2681g jClass, boolean z9, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        super(c10, lazyJavaClassMemberScope);
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(ownerDescriptor, "ownerDescriptor");
        Intrinsics3.m34267g(jClass, "jClass");
        this.f11877n = ownerDescriptor;
        this.f11878o = jClass;
        this.f11879p = z9;
        this.f11880q = c10.m12756e().mo40849f(new f(c10));
        this.f11881r = c10.m12756e().mo40849f(new j());
        this.f11882s = c10.m12756e().mo40849f(new h(c10, this));
        this.f11883t = c10.m12756e().mo40849f(new g());
        this.f11884u = c10.m12756e().mo40852i(new k(c10));
    }
}
