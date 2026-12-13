package p297e7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope2;
import p044E7.ErrorReporter;
import p070H6._Ranges;
import p071H7.storage4;
import p071H7.storage5;
import p079I6.KDeclarationContainer;
import p080I7.KotlinType2;
import p080I7.TypeUsage;
import p080I7.TypeUtils;
import p089J7.KotlinTypeChecker;
import p133O6.KotlinBuiltIns;
import p133O6.StandardNames;
import p160R6.CallableDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p170S7.SmartSet;
import p170S7.collections;
import p187U6.ClassConstructorDescriptorImpl;
import p187U6.EnumEntrySyntheticClassDescriptor;
import p187U6.PropertyGetterDescriptorImpl;
import p187U6.PropertySetterDescriptorImpl;
import p187U6.SimpleFunctionDescriptorImpl;
import p187U6.ValueParameterDescriptorImpl;
import p223Y6.utils4;
import p232Z6.LookupLocation2;
import p232Z6.LookupLocation3;
import p242a7.ClassicBuiltinSpecialProperties;
import p242a7.JavaClassFinder;
import p242a7.JavaDescriptorVisibilities;
import p242a7.JavaIncompatibilityRulesOverridabilityCondition;
import p242a7.JvmAbi;
import p242a7.JvmAnnotationNames;
import p242a7.SpecialGenericSignatures;
import p242a7.propertiesConventionUtil;
import p242a7.specialBuiltinMembers;
import p242a7.specialBuiltinMembers2;
import p242a7.specialBuiltinMembers3;
import p242a7.utils5;
import p256b7.DescriptorResolverUtils;
import p256b7.SignaturePropagator;
import p266c7.JavaClassConstructorDescriptor;
import p266c7.JavaForKotlinOverridePropertyDescriptor;
import p266c7.JavaMethodDescriptor;
import p266c7.JavaPropertyDescriptor;
import p266c7.util3;
import p287d7.LazyJavaAnnotations2;
import p287d7.context3;
import p287d7.context6;
import p307f7.JavaTypeAttributes;
import p307f7.JavaTypeAttributes2;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5534k;
import p327h7.InterfaceC5537n;
import p327h7.InterfaceC5540q;
import p327h7.InterfaceC5541r;
import p327h7.InterfaceC5546w;
import p327h7.InterfaceC5548y;
import p327h7.javaTypes3;
import p327h7.javaTypes6;
import p337i7.signatureEnhancement;
import p347j7.methodSignatureMapping4;
import p376m6.Tuples;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p386n6.MutableCollections;
import p386n6._Collections;
import p386n6._Sets;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p457u7.DescriptorFactory;
import p457u7.DescriptorUtils;
import p457u7.OverridingUtil;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: e7.g, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaClassMemberScope extends LazyJavaScope {

    /* JADX INFO: renamed from: n */
    public final ClassDescriptor f12979n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC5530g f12980o;

    /* JADX INFO: renamed from: p */
    public final boolean f12981p;

    /* JADX INFO: renamed from: q */
    public final storage5<List<ClassConstructorDescriptor>> f12982q;

    /* JADX INFO: renamed from: r */
    public final storage5<Set<Name2>> f12983r;

    /* JADX INFO: renamed from: s */
    public final storage5<Set<Name2>> f12984s;

    /* JADX INFO: renamed from: t */
    public final storage5<Map<Name2, InterfaceC5537n>> f12985t;

    /* JADX INFO: renamed from: u */
    public final storage4<Name2, ClassDescriptor> f12986u;

    /* JADX INFO: renamed from: e7.g$a */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class a extends Lambda implements Function1<InterfaceC5540q, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f12987e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC5540q it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(!it.mo7760l());
        }
    }

    /* JADX INFO: renamed from: e7.g$b */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public /* synthetic */ class b extends FunctionReference implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public b(Object obj) {
            super(1, obj);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "searchMethodsByNameWithoutBuiltinMagic";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(LazyJavaClassMemberScope.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((LazyJavaClassMemberScope) this.receiver).m14603J0(p9);
        }
    }

    /* JADX INFO: renamed from: e7.g$c */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public /* synthetic */ class c extends FunctionReference implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public c(Object obj) {
            super(1, obj);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(LazyJavaClassMemberScope.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((LazyJavaClassMemberScope) this.receiver).m14604K0(p9);
        }
    }

    /* JADX INFO: renamed from: e7.g$d */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class d extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 it) {
            Intrinsics.m19859f(it, "it");
            return LazyJavaClassMemberScope.this.m14603J0(it);
        }
    }

    /* JADX INFO: renamed from: e7.g$e */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class e extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 it) {
            Intrinsics.m19859f(it, "it");
            return LazyJavaClassMemberScope.this.m14604K0(it);
        }
    }

    /* JADX INFO: renamed from: e7.g$f */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class f extends Lambda implements InterfaceC0107a<List<? extends ClassConstructorDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ context6 f12991i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(context6 context6Var) {
            super(0);
            this.f12991i = context6Var;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends ClassConstructorDescriptor> invoke() {
            Collection<InterfaceC5534k> collectionMo7759g = LazyJavaClassMemberScope.this.f12980o.mo7759g();
            ArrayList arrayList = new ArrayList(collectionMo7759g.size());
            Iterator<InterfaceC5534k> it = collectionMo7759g.iterator();
            while (it.hasNext()) {
                arrayList.add(LazyJavaClassMemberScope.this.m14601H0(it.next()));
            }
            if (LazyJavaClassMemberScope.this.f12980o.mo7765v()) {
                ClassConstructorDescriptor classConstructorDescriptorM14616f0 = LazyJavaClassMemberScope.this.m14616f0();
                String strM19027c = methodSignatureMapping4.m19027c(classConstructorDescriptorM14616f0, false, false, 2, null);
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            arrayList.add(classConstructorDescriptorM14616f0);
                            this.f12991i.m14412a().m14383h().mo10052a(LazyJavaClassMemberScope.this.f12980o, classConstructorDescriptorM14616f0);
                            break;
                        }
                    } while (!Intrinsics.m19854a(methodSignatureMapping4.m19027c((ClassConstructorDescriptor) it2.next(), false, false, 2, null), strM19027c));
                } else {
                    arrayList.add(classConstructorDescriptorM14616f0);
                    this.f12991i.m14412a().m14383h().mo10052a(LazyJavaClassMemberScope.this.f12980o, classConstructorDescriptorM14616f0);
                    break;
                }
            }
            context6 context6Var = this.f12991i;
            context6Var.m14412a().m14398w().mo26389f(context6Var, LazyJavaClassMemberScope.this.mo14593C(), arrayList);
            signatureEnhancement signatureenhancementM14393r = this.f12991i.m14412a().m14393r();
            context6 context6Var2 = this.f12991i;
            LazyJavaClassMemberScope lazyJavaClassMemberScope = LazyJavaClassMemberScope.this;
            boolean zIsEmpty = arrayList.isEmpty();
            List listM22329q = arrayList;
            if (zIsEmpty) {
                listM22329q = Collections5.m22329q(lazyJavaClassMemberScope.m14615e0());
            }
            return _Collections.m21902Z0(signatureenhancementM14393r.m15746g(context6Var2, listM22329q));
        }
    }

    /* JADX INFO: renamed from: e7.g$g */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class g extends Lambda implements InterfaceC0107a<Map<Name2, ? extends InterfaceC5537n>> {
        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Name2, ? extends InterfaceC5537n> invoke() {
            Collection<InterfaceC5537n> collectionMo7756b = LazyJavaClassMemberScope.this.f12980o.mo7756b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionMo7756b) {
                if (((InterfaceC5537n) obj).mo7786G()) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(arrayList, 10)), 16));
            for (Object obj2 : arrayList) {
                linkedHashMap.put(((InterfaceC5537n) obj2).getName(), obj2);
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: e7.g$h */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class h extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context6 f12993e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LazyJavaClassMemberScope f12994i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(context6 context6Var, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
            super(0);
            this.f12993e = context6Var;
            this.f12994i = lazyJavaClassMemberScope;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            context6 context6Var = this.f12993e;
            return _Collections.m21910d1(context6Var.m14412a().m14398w().mo26391h(context6Var, this.f12994i.mo14593C()));
        }
    }

    /* JADX INFO: renamed from: e7.g$i */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class i extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimpleFunctionDescriptor f12995e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LazyJavaClassMemberScope f12996i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(SimpleFunctionDescriptor simpleFunctionDescriptor, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
            super(1);
            this.f12995e = simpleFunctionDescriptor;
            this.f12996i = lazyJavaClassMemberScope;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name2 accessorName) {
            Intrinsics.m19859f(accessorName, "accessorName");
            return Intrinsics.m19854a(this.f12995e.getName(), accessorName) ? CollectionsJVM.m22317e(this.f12995e) : _Collections.m21882H0(this.f12996i.m14603J0(accessorName), this.f12996i.m14604K0(accessorName));
        }
    }

    /* JADX INFO: renamed from: e7.g$j */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class j extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {
        public j() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return _Collections.m21910d1(LazyJavaClassMemberScope.this.f12980o.mo7746K());
        }
    }

    /* JADX INFO: renamed from: e7.g$k */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    public static final class k extends Lambda implements Function1<Name2, ClassDescriptor> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ context6 f12999i;

        /* JADX INFO: renamed from: e7.g$k$a */
        /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
        public static final class a extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LazyJavaClassMemberScope f13000e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyJavaClassMemberScope lazyJavaClassMemberScope) {
                super(0);
                this.f13000e = lazyJavaClassMemberScope;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                return _Sets.m22037l(this.f13000e.mo383b(), this.f13000e.mo385d());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(context6 context6Var) {
            super(1);
            this.f12999i = context6Var;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(Name2 name) {
            Intrinsics.m19859f(name, "name");
            if (((Set) LazyJavaClassMemberScope.this.f12983r.invoke()).contains(name)) {
                JavaClassFinder javaClassFinderM14379d = this.f12999i.m14412a().m14379d();
                ClassId classIdM26263k = DescriptorUtils2.m26263k(LazyJavaClassMemberScope.this.mo14593C());
                Intrinsics.m19856c(classIdM26263k);
                ClassId classIdM23553d = classIdM26263k.m23553d(name);
                Intrinsics.m19858e(classIdM23553d, "createNestedClassId(...)");
                InterfaceC5530g interfaceC5530gMo7371b = javaClassFinderM14379d.mo7371b(new JavaClassFinder.a(classIdM23553d, null, LazyJavaClassMemberScope.this.f12980o, 2, null));
                if (interfaceC5530gMo7371b == null) {
                    return null;
                }
                context6 context6Var = this.f12999i;
                LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(context6Var, LazyJavaClassMemberScope.this.mo14593C(), interfaceC5530gMo7371b, null, 8, null);
                context6Var.m14412a().m14380e().mo8855a(lazyJavaClassDescriptor);
                return lazyJavaClassDescriptor;
            }
            if (!((Set) LazyJavaClassMemberScope.this.f12984s.invoke()).contains(name)) {
                InterfaceC5537n interfaceC5537n = (InterfaceC5537n) ((Map) LazyJavaClassMemberScope.this.f12985t.invoke()).get(name);
                if (interfaceC5537n == null) {
                    return null;
                }
                return EnumEntrySyntheticClassDescriptor.m6734I0(this.f12999i.m14416e(), LazyJavaClassMemberScope.this.mo14593C(), name, this.f12999i.m14416e().mo2302a(new a(LazyJavaClassMemberScope.this)), LazyJavaAnnotations2.m14407a(this.f12999i, interfaceC5537n), this.f12999i.m14412a().m14395t().mo7390a(interfaceC5537n));
            }
            context6 context6Var2 = this.f12999i;
            LazyJavaClassMemberScope lazyJavaClassMemberScope = LazyJavaClassMemberScope.this;
            List<ClassDescriptor> listM22315c = CollectionsJVM.m22315c();
            context6Var2.m14412a().m14398w().mo26390g(context6Var2, lazyJavaClassMemberScope.mo14593C(), name, listM22315c);
            List listM22313a = CollectionsJVM.m22313a(listM22315c);
            int size = listM22313a.size();
            if (size == 0) {
                return null;
            }
            if (size == 1) {
                return (ClassDescriptor) _Collections.m21887M0(listM22313a);
            }
            throw new IllegalStateException(("Multiple classes with same name are generated: " + listM22313a).toString());
        }
    }

    public /* synthetic */ LazyJavaClassMemberScope(context6 context6Var, ClassDescriptor classDescriptor, InterfaceC5530g interfaceC5530g, boolean z9, LazyJavaClassMemberScope lazyJavaClassMemberScope, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context6Var, classDescriptor, interfaceC5530g, z9, (i9 & 16) != 0 ? null : lazyJavaClassMemberScope);
    }

    /* JADX INFO: renamed from: k0 */
    public static /* synthetic */ JavaPropertyDescriptor m14590k0(LazyJavaClassMemberScope lazyJavaClassMemberScope, InterfaceC5541r interfaceC5541r, KotlinType2 kotlinType2, Modality modality, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            kotlinType2 = null;
        }
        return lazyJavaClassMemberScope.m14620j0(interfaceC5541r, kotlinType2, modality);
    }

    /* JADX INFO: renamed from: A0 */
    public final Set<PropertyDescriptor2> m14591A0(Name2 name2) {
        Collection<KotlinType2> collectionM14613c0 = m14613c0();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionM14613c0.iterator();
        while (it.hasNext()) {
            Collection<? extends PropertyDescriptor2> collectionMo384c = ((KotlinType2) it.next()).mo2491o().mo384c(name2, LookupLocation3.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(collectionMo384c, 10));
            Iterator<T> it2 = collectionMo384c.iterator();
            while (it2.hasNext()) {
                arrayList2.add((PropertyDescriptor2) it2.next());
            }
            MutableCollections.m22341C(arrayList, arrayList2);
        }
        return _Collections.m21910d1(arrayList);
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m14592B0(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        String strM19027c = methodSignatureMapping4.m19027c(simpleFunctionDescriptor, false, false, 2, null);
        FunctionDescriptor functionDescriptorMo3423a = functionDescriptor.mo3423a();
        Intrinsics.m19858e(functionDescriptorMo3423a, "getOriginal(...)");
        return Intrinsics.m19854a(strM19027c, methodSignatureMapping4.m19027c(functionDescriptorMo3423a, false, false, 2, null)) && !m14629p0(simpleFunctionDescriptor, functionDescriptor);
    }

    /* JADX INFO: renamed from: C0 */
    public final boolean m14594C0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        List<Name2> listM8739a = propertiesConventionUtil.m8739a(name);
        if (!(listM8739a instanceof Collection) || !listM8739a.isEmpty()) {
            Iterator<T> it = listM8739a.iterator();
            while (it.hasNext()) {
                Set<PropertyDescriptor2> setM14591A0 = m14591A0((Name2) it.next());
                if (!(setM14591A0 instanceof Collection) || !setM14591A0.isEmpty()) {
                    for (PropertyDescriptor2 propertyDescriptor2 : setM14591A0) {
                        if (m14627o0(propertyDescriptor2, new i(simpleFunctionDescriptor, this))) {
                            if (!propertyDescriptor2.mo3435f0()) {
                                String strM23597e = simpleFunctionDescriptor.getName().m23597e();
                                Intrinsics.m19858e(strM23597e, "asString(...)");
                                if (!JvmAbi.m8715d(strM23597e)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (m14630q0(simpleFunctionDescriptor) || m14605L0(simpleFunctionDescriptor) || m14634s0(simpleFunctionDescriptor)) ? false : true;
    }

    /* JADX INFO: renamed from: D0 */
    public final SimpleFunctionDescriptor m14595D0(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1, Collection<? extends SimpleFunctionDescriptor> collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM14618h0;
        FunctionDescriptor functionDescriptorM8823k = specialBuiltinMembers3.m8823k(simpleFunctionDescriptor);
        if (functionDescriptorM8823k == null || (simpleFunctionDescriptorM14618h0 = m14618h0(functionDescriptorM8823k, function1)) == null) {
            return null;
        }
        if (!m14594C0(simpleFunctionDescriptorM14618h0)) {
            simpleFunctionDescriptorM14618h0 = null;
        }
        if (simpleFunctionDescriptorM14618h0 != null) {
            return m14617g0(simpleFunctionDescriptorM14618h0, functionDescriptorM8823k, collection);
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public final SimpleFunctionDescriptor m14596E0(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1, Name2 name2, Collection<? extends SimpleFunctionDescriptor> collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) specialBuiltinMembers.m8748d(simpleFunctionDescriptor);
        if (simpleFunctionDescriptor2 == null) {
            return null;
        }
        String strM8746b = specialBuiltinMembers.m8746b(simpleFunctionDescriptor2);
        Intrinsics.m19856c(strM8746b);
        Name2 name2M23594j = Name2.m23594j(strM8746b);
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        Iterator<? extends SimpleFunctionDescriptor> it = function1.invoke(name2M23594j).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorM14623m0 = m14623m0(it.next(), name2);
            if (m14632r0(simpleFunctionDescriptor2, simpleFunctionDescriptorM14623m0)) {
                return m14617g0(simpleFunctionDescriptorM14623m0, simpleFunctionDescriptor2, collection);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public final SimpleFunctionDescriptor m14597F0(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        if (!simpleFunctionDescriptor.isSuspend()) {
            return null;
        }
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        Iterator<T> it = function1.invoke(name).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorM14625n0 = m14625n0((SimpleFunctionDescriptor) it.next());
            if (simpleFunctionDescriptorM14625n0 == null || !m14629p0(simpleFunctionDescriptorM14625n0, simpleFunctionDescriptor)) {
                simpleFunctionDescriptorM14625n0 = null;
            }
            if (simpleFunctionDescriptorM14625n0 != null) {
                return simpleFunctionDescriptorM14625n0;
            }
        }
        return null;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: G */
    public boolean mo14598G(JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.m19859f(javaMethodDescriptor, "<this>");
        if (this.f12980o.mo7764t()) {
            return false;
        }
        return m14594C0(javaMethodDescriptor);
    }

    /* JADX INFO: renamed from: G0 */
    public void m14599G0(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        utils4.m8298a(m14692w().m14412a().m14387l(), location, mo14593C(), name);
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: H */
    public LazyJavaScope.a mo14600H(InterfaceC5541r method, List<? extends TypeParameterDescriptor> methodTypeParameters, KotlinType2 returnType, List<? extends ValueParameterDescriptor> valueParameters) {
        Intrinsics.m19859f(method, "method");
        Intrinsics.m19859f(methodTypeParameters, "methodTypeParameters");
        Intrinsics.m19859f(returnType, "returnType");
        Intrinsics.m19859f(valueParameters, "valueParameters");
        SignaturePropagator.b bVarMo10059b = m14692w().m14412a().m14394s().mo10059b(method, mo14593C(), returnType, null, valueParameters, methodTypeParameters);
        Intrinsics.m19858e(bVarMo10059b, "resolvePropagatedSignature(...)");
        KotlinType2 kotlinType2M10064d = bVarMo10059b.m10064d();
        Intrinsics.m19858e(kotlinType2M10064d, "getReturnType(...)");
        KotlinType2 kotlinType2M10063c = bVarMo10059b.m10063c();
        List<ValueParameterDescriptor> listM10066f = bVarMo10059b.m10066f();
        Intrinsics.m19858e(listM10066f, "getValueParameters(...)");
        List<TypeParameterDescriptor> listM10065e = bVarMo10059b.m10065e();
        Intrinsics.m19858e(listM10065e, "getTypeParameters(...)");
        boolean zM10067g = bVarMo10059b.m10067g();
        List<String> listM10062b = bVarMo10059b.m10062b();
        Intrinsics.m19858e(listM10062b, "getErrors(...)");
        return new LazyJavaScope.a(kotlinType2M10064d, kotlinType2M10063c, listM10066f, listM10065e, zM10067g, listM10062b);
    }

    /* JADX INFO: renamed from: H0 */
    public final JavaClassConstructorDescriptor m14601H0(InterfaceC5534k interfaceC5534k) {
        ClassDescriptor classDescriptorMo14593C = mo14593C();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM10294q1 = JavaClassConstructorDescriptor.m10294q1(classDescriptorMo14593C, LazyJavaAnnotations2.m14407a(m14692w(), interfaceC5534k), false, m14692w().m14412a().m14395t().mo7390a(interfaceC5534k));
        Intrinsics.m19858e(javaClassConstructorDescriptorM10294q1, "createJavaConstructor(...)");
        context6 context6VarM14369e = context3.m14369e(m14692w(), javaClassConstructorDescriptorM10294q1, interfaceC5534k, classDescriptorMo14593C.mo1816t().size());
        LazyJavaScope.b bVarM14686K = m14686K(context6VarM14369e, javaClassConstructorDescriptorM10294q1, interfaceC5534k.mo7783i());
        List<TypeParameterDescriptor> listMo1816t = classDescriptorMo14593C.mo1816t();
        Intrinsics.m19858e(listMo1816t, "getDeclaredTypeParameters(...)");
        List<InterfaceC5548y> typeParameters = interfaceC5534k.getTypeParameters();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorMo14423a = context6VarM14369e.m14417f().mo14423a((InterfaceC5548y) it.next());
            Intrinsics.m19856c(typeParameterDescriptorMo14423a);
            arrayList.add(typeParameterDescriptorMo14423a);
        }
        javaClassConstructorDescriptorM10294q1.m6723o1(bVarM14686K.m14701a(), utils5.m8784d(interfaceC5534k.getVisibility()), _Collections.m21882H0(listMo1816t, arrayList));
        javaClassConstructorDescriptorM10294q1.mo6762V0(false);
        javaClassConstructorDescriptorM10294q1.mo6763W0(bVarM14686K.m14702b());
        javaClassConstructorDescriptorM10294q1.m6769d1(classDescriptorMo14593C.mo1936r());
        context6VarM14369e.m14412a().m14383h().mo10052a(interfaceC5534k, javaClassConstructorDescriptorM10294q1);
        return javaClassConstructorDescriptorM10294q1;
    }

    /* JADX INFO: renamed from: I0 */
    public final JavaMethodDescriptor m14602I0(InterfaceC5546w interfaceC5546w) {
        JavaMethodDescriptor javaMethodDescriptorM10299m1 = JavaMethodDescriptor.m10299m1(mo14593C(), LazyJavaAnnotations2.m14407a(m14692w(), interfaceC5546w), interfaceC5546w.getName(), m14692w().m14412a().m14395t().mo7390a(interfaceC5546w), true);
        Intrinsics.m19858e(javaMethodDescriptorM10299m1, "createJavaMethod(...)");
        javaMethodDescriptorM10299m1.mo6658l1(null, mo14642z(), Collections5.m22325m(), Collections5.m22325m(), Collections5.m22325m(), m14692w().m14418g().m14959o(interfaceC5546w.getType(), JavaTypeAttributes2.m14944b(TypeUsage.COMMON, false, false, null, 6, null)), Modality.Companion.m5750a(false, false, true), DescriptorVisibilities.f5126e, null);
        javaMethodDescriptorM10299m1.m10302p1(false, false);
        m14692w().m14412a().m14383h().mo10054c(interfaceC5546w, javaMethodDescriptorM10299m1);
        return javaMethodDescriptorM10299m1;
    }

    /* JADX INFO: renamed from: J0 */
    public final Collection<SimpleFunctionDescriptor> m14603J0(Name2 name2) {
        Collection<InterfaceC5541r> collectionMo14538a = m14694y().invoke().mo14538a(name2);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo14538a, 10));
        Iterator<T> it = collectionMo14538a.iterator();
        while (it.hasNext()) {
            arrayList.add(m14684I((InterfaceC5541r) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K0 */
    public final Collection<SimpleFunctionDescriptor> m14604K0(Name2 name2) {
        Set<SimpleFunctionDescriptor> setM14641y0 = m14641y0(name2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM14641y0) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (!specialBuiltinMembers.m8745a(simpleFunctionDescriptor) && specialBuiltinMembers3.m8823k(simpleFunctionDescriptor) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L0 */
    public final boolean m14605L0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        specialBuiltinMembers3 specialbuiltinmembers3 = specialBuiltinMembers3.f7055o;
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        if (!specialbuiltinmembers3.m8826l(name)) {
            return false;
        }
        Name2 name2 = simpleFunctionDescriptor.getName();
        Intrinsics.m19858e(name2, "getName(...)");
        Set<SimpleFunctionDescriptor> setM14641y0 = m14641y0(name2);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setM14641y0.iterator();
        while (it.hasNext()) {
            FunctionDescriptor functionDescriptorM8823k = specialBuiltinMembers3.m8823k((SimpleFunctionDescriptor) it.next());
            if (functionDescriptorM8823k != null) {
                arrayList.add(functionDescriptorM8823k);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (m14592B0(simpleFunctionDescriptor, (FunctionDescriptor) it2.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: V */
    public final void m14606V(List<ValueParameterDescriptor> list, ConstructorDescriptor constructorDescriptor, int i9, InterfaceC5541r interfaceC5541r, KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        Annotations3 annotations3M6144b = Annotations3.f5341b.m6144b();
        Name2 name = interfaceC5541r.getName();
        KotlinType2 kotlinType2M2809n = TypeUtils.m2809n(kotlinType2);
        Intrinsics.m19858e(kotlinType2M2809n, "makeNotNullable(...)");
        list.add(new ValueParameterDescriptorImpl(constructorDescriptor, null, i9, annotations3M6144b, name, kotlinType2M2809n, interfaceC5541r.mo7793L(), false, false, kotlinType3 != null ? TypeUtils.m2809n(kotlinType3) : null, m14692w().m14412a().m14395t().mo7390a(interfaceC5541r)));
    }

    /* JADX INFO: renamed from: W */
    public final void m14607W(Collection<SimpleFunctionDescriptor> collection, Name2 name2, Collection<? extends SimpleFunctionDescriptor> collection2, boolean z9) {
        Collection<? extends SimpleFunctionDescriptor> collectionM10031d = DescriptorResolverUtils.m10031d(name2, collection2, collection, mo14593C(), m14692w().m14412a().m14378c(), m14692w().m14412a().m14386k().mo3075a());
        Intrinsics.m19858e(collectionM10031d, "resolveOverridesForNonStaticMembers(...)");
        if (!z9) {
            collection.addAll(collectionM10031d);
            return;
        }
        List listM21882H0 = _Collections.m21882H0(collection, collectionM10031d);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionM10031d, 10));
        for (SimpleFunctionDescriptor simpleFunctionDescriptorM14617g0 : collectionM10031d) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) specialBuiltinMembers.m8749e(simpleFunctionDescriptorM14617g0);
            if (simpleFunctionDescriptor == null) {
                Intrinsics.m19856c(simpleFunctionDescriptorM14617g0);
            } else {
                Intrinsics.m19856c(simpleFunctionDescriptorM14617g0);
                simpleFunctionDescriptorM14617g0 = m14617g0(simpleFunctionDescriptorM14617g0, simpleFunctionDescriptor, listM21882H0);
            }
            arrayList.add(simpleFunctionDescriptorM14617g0);
        }
        collection.addAll(arrayList);
    }

    /* JADX INFO: renamed from: X */
    public final void m14608X(Name2 name2, Collection<? extends SimpleFunctionDescriptor> collection, Collection<? extends SimpleFunctionDescriptor> collection2, Collection<SimpleFunctionDescriptor> collection3, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        for (SimpleFunctionDescriptor simpleFunctionDescriptor : collection2) {
            collections.m6154a(collection3, m14596E0(simpleFunctionDescriptor, function1, name2, collection));
            collections.m6154a(collection3, m14595D0(simpleFunctionDescriptor, function1, collection));
            collections.m6154a(collection3, m14597F0(simpleFunctionDescriptor, function1));
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m14609Y(Set<? extends PropertyDescriptor2> set, Collection<PropertyDescriptor2> collection, Set<PropertyDescriptor2> set2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        for (PropertyDescriptor2 propertyDescriptor2 : set) {
            JavaPropertyDescriptor javaPropertyDescriptorM14619i0 = m14619i0(propertyDescriptor2, function1);
            if (javaPropertyDescriptorM14619i0 != null) {
                collection.add(javaPropertyDescriptorM14619i0);
                if (set2 != null) {
                    set2.add(propertyDescriptor2);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m14610Z(Name2 name2, Collection<PropertyDescriptor2> collection) {
        InterfaceC5541r interfaceC5541r = (InterfaceC5541r) _Collections.m21888N0(m14694y().invoke().mo14538a(name2));
        if (interfaceC5541r == null) {
            return;
        }
        collection.add(m14590k0(this, interfaceC5541r, null, Modality.FINAL, 2, null));
    }

    @Override // p297e7.LazyJavaScope, p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        m14599G0(name, location);
        return super.mo382a(name, location);
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<Name2> mo14624n(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Collection<KotlinType2> collectionMo2520o = mo14593C().mo1811h().mo2520o();
        Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
        LinkedHashSet<Name2> linkedHashSet = new LinkedHashSet<>();
        Iterator<T> it = collectionMo2520o.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(linkedHashSet, ((KotlinType2) it.next()).mo2491o().mo383b());
        }
        linkedHashSet.addAll(m14694y().invoke().mo14539b());
        linkedHashSet.addAll(m14694y().invoke().mo14542e());
        linkedHashSet.addAll(mo14621l(kindFilter, function1));
        linkedHashSet.addAll(m14692w().m14412a().m14398w().mo26387d(m14692w(), mo14593C()));
        return linkedHashSet;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public DeclaredMemberIndex mo14628p() {
        return new DeclaredMemberIndex(this.f12980o, a.f12987e);
    }

    @Override // p297e7.LazyJavaScope, p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        m14599G0(name, location);
        return super.mo384c(name, location);
    }

    /* JADX INFO: renamed from: c0 */
    public final Collection<KotlinType2> m14613c0() {
        if (!this.f12981p) {
            return m14692w().m14412a().m14386k().mo3076d().mo3055g(mo14593C());
        }
        Collection<KotlinType2> collectionMo2520o = mo14593C().mo1811h().mo2520o();
        Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
        return collectionMo2520o;
    }

    /* JADX INFO: renamed from: d0 */
    public final List<ValueParameterDescriptor> m14614d0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        Tuples tuples;
        Collection<InterfaceC5541r> collectionMo7747M = this.f12980o.mo7747M();
        ArrayList arrayList = new ArrayList(collectionMo7747M.size());
        JavaTypeAttributes javaTypeAttributesM14944b = JavaTypeAttributes2.m14944b(TypeUsage.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionMo7747M) {
            if (Intrinsics.m19854a(((InterfaceC5541r) obj).getName(), JvmAnnotationNames.f6972c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Tuples tuples2 = new Tuples(arrayList2, arrayList3);
        List list = (List) tuples2.m21608a();
        List<InterfaceC5541r> list2 = (List) tuples2.m21609b();
        list.size();
        InterfaceC5541r interfaceC5541r = (InterfaceC5541r) _Collections.m21925o0(list);
        if (interfaceC5541r != null) {
            javaTypes6 returnType = interfaceC5541r.getReturnType();
            if (returnType instanceof javaTypes3) {
                javaTypes3 javatypes3 = (javaTypes3) returnType;
                tuples = new Tuples(m14692w().m14418g().m14957k(javatypes3, javaTypeAttributesM14944b, true), m14692w().m14418g().m14959o(javatypes3.mo7740q(), javaTypeAttributesM14944b));
            } else {
                tuples = new Tuples(m14692w().m14418g().m14959o(returnType, javaTypeAttributesM14944b), null);
            }
            m14606V(arrayList, classConstructorDescriptorImpl, 0, interfaceC5541r, (KotlinType2) tuples.m21608a(), (KotlinType2) tuples.m21609b());
        }
        int i9 = 0;
        int i10 = interfaceC5541r == null ? 0 : 1;
        for (InterfaceC5541r interfaceC5541r2 : list2) {
            m14606V(arrayList, classConstructorDescriptorImpl, i9 + i10, interfaceC5541r2, m14692w().m14418g().m14959o(interfaceC5541r2.getReturnType(), javaTypeAttributesM14944b), null);
            i9++;
        }
        return arrayList;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        storage4<Name2, ClassDescriptor> storage4Var;
        ClassDescriptor classDescriptorInvoke;
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        m14599G0(name, location);
        LazyJavaClassMemberScope lazyJavaClassMemberScope = (LazyJavaClassMemberScope) m14680B();
        return (lazyJavaClassMemberScope == null || (storage4Var = lazyJavaClassMemberScope.f12986u) == null || (classDescriptorInvoke = storage4Var.invoke(name)) == null) ? this.f12986u.invoke(name) : classDescriptorInvoke;
    }

    /* JADX INFO: renamed from: e0 */
    public final ClassConstructorDescriptor m14615e0() {
        boolean zMo7764t = this.f12980o.mo7764t();
        if ((this.f12980o.mo7744H() || !this.f12980o.mo7766w()) && !zMo7764t) {
            return null;
        }
        ClassDescriptor classDescriptorMo14593C = mo14593C();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM10294q1 = JavaClassConstructorDescriptor.m10294q1(classDescriptorMo14593C, Annotations3.f5341b.m6144b(), true, m14692w().m14412a().m14395t().mo7390a(this.f12980o));
        Intrinsics.m19858e(javaClassConstructorDescriptorM10294q1, "createJavaConstructor(...)");
        List<ValueParameterDescriptor> listM14614d0 = zMo7764t ? m14614d0(javaClassConstructorDescriptorM10294q1) : Collections.emptyList();
        javaClassConstructorDescriptorM10294q1.mo6763W0(false);
        javaClassConstructorDescriptorM10294q1.m6722n1(listM14614d0, m14639w0(classDescriptorMo14593C));
        javaClassConstructorDescriptorM10294q1.mo6762V0(true);
        javaClassConstructorDescriptorM10294q1.m6769d1(classDescriptorMo14593C.mo1936r());
        m14692w().m14412a().m14383h().mo10052a(this.f12980o, javaClassConstructorDescriptorM10294q1);
        return javaClassConstructorDescriptorM10294q1;
    }

    /* JADX INFO: renamed from: f0 */
    public final ClassConstructorDescriptor m14616f0() {
        ClassDescriptor classDescriptorMo14593C = mo14593C();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM10294q1 = JavaClassConstructorDescriptor.m10294q1(classDescriptorMo14593C, Annotations3.f5341b.m6144b(), true, m14692w().m14412a().m14395t().mo7390a(this.f12980o));
        Intrinsics.m19858e(javaClassConstructorDescriptorM10294q1, "createJavaConstructor(...)");
        List<ValueParameterDescriptor> listM14622l0 = m14622l0(javaClassConstructorDescriptorM10294q1);
        javaClassConstructorDescriptorM10294q1.mo6763W0(false);
        javaClassConstructorDescriptorM10294q1.m6722n1(listM14622l0, m14639w0(classDescriptorMo14593C));
        javaClassConstructorDescriptorM10294q1.mo6762V0(false);
        javaClassConstructorDescriptorM10294q1.m6769d1(classDescriptorMo14593C.mo1936r());
        return javaClassConstructorDescriptorM10294q1;
    }

    /* JADX INFO: renamed from: g0 */
    public final SimpleFunctionDescriptor m14617g0(SimpleFunctionDescriptor simpleFunctionDescriptor, CallableDescriptor callableDescriptor, Collection<? extends SimpleFunctionDescriptor> collection) {
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return simpleFunctionDescriptor;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : collection) {
            if (!Intrinsics.m19854a(simpleFunctionDescriptor, simpleFunctionDescriptor2) && simpleFunctionDescriptor2.mo5873a0() == null && m14629p0(simpleFunctionDescriptor2, callableDescriptor)) {
                FunctionDescriptor functionDescriptorBuild = simpleFunctionDescriptor.mo3396s().mo3414p().build();
                Intrinsics.m19856c(functionDescriptorBuild);
                return (SimpleFunctionDescriptor) functionDescriptorBuild;
            }
        }
        return simpleFunctionDescriptor;
    }

    /* JADX INFO: renamed from: h0 */
    public final SimpleFunctionDescriptor m14618h0(FunctionDescriptor functionDescriptor, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        Object next;
        Name2 name = functionDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        Iterator<T> it = function1.invoke(name).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!m14592B0((SimpleFunctionDescriptor) next, functionDescriptor));
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) next;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo3396s = simpleFunctionDescriptor.mo3396s();
        List<ValueParameterDescriptor> listMo3437i = functionDescriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo3437i, 10));
        Iterator<T> it2 = listMo3437i.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it2.next()).getType());
        }
        List<ValueParameterDescriptor> listMo3437i2 = simpleFunctionDescriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i2, "getValueParameters(...)");
        aVarMo3396s.mo3402d(util3.m10305a(arrayList, listMo3437i2, functionDescriptor));
        aVarMo3396s.mo3418t();
        aVarMo3396s.mo3406h();
        aVarMo3396s.mo3400b(JavaMethodDescriptor.f8551O, Boolean.TRUE);
        return (SimpleFunctionDescriptor) aVarMo3396s.build();
    }

    /* JADX INFO: renamed from: i0 */
    public final JavaPropertyDescriptor m14619i0(PropertyDescriptor2 propertyDescriptor2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM14638v0;
        PropertySetterDescriptorImpl propertySetterDescriptorImplM25287m = null;
        if (!m14627o0(propertyDescriptor2, function1)) {
            return null;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM14637u0 = m14637u0(propertyDescriptor2, function1);
        Intrinsics.m19856c(simpleFunctionDescriptorM14637u0);
        if (propertyDescriptor2.mo3435f0()) {
            simpleFunctionDescriptorM14638v0 = m14638v0(propertyDescriptor2, function1);
            Intrinsics.m19856c(simpleFunctionDescriptorM14638v0);
        } else {
            simpleFunctionDescriptorM14638v0 = null;
        }
        if (simpleFunctionDescriptorM14638v0 != null) {
            simpleFunctionDescriptorM14638v0.mo1813k();
            simpleFunctionDescriptorM14637u0.mo1813k();
        }
        JavaForKotlinOverridePropertyDescriptor javaForKotlinOverridePropertyDescriptor = new JavaForKotlinOverridePropertyDescriptor(mo14593C(), simpleFunctionDescriptorM14637u0, simpleFunctionDescriptorM14638v0, propertyDescriptor2);
        KotlinType2 returnType = simpleFunctionDescriptorM14637u0.getReturnType();
        Intrinsics.m19856c(returnType);
        javaForKotlinOverridePropertyDescriptor.m6620Y0(returnType, Collections5.m22325m(), mo14642z(), null, Collections5.m22325m());
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM25285k = DescriptorFactory.m25285k(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorM14637u0.getAnnotations(), false, false, false, simpleFunctionDescriptorM14637u0.getSource());
        propertyGetterDescriptorImplM25285k.m6600K0(simpleFunctionDescriptorM14637u0);
        propertyGetterDescriptorImplM25285k.m6647N0(javaForKotlinOverridePropertyDescriptor.getType());
        Intrinsics.m19858e(propertyGetterDescriptorImplM25285k, "apply(...)");
        if (simpleFunctionDescriptorM14638v0 != null) {
            List<ValueParameterDescriptor> listMo3437i = simpleFunctionDescriptorM14638v0.mo3437i();
            Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) _Collections.m21925o0(listMo3437i);
            if (valueParameterDescriptor == null) {
                throw new AssertionError("No parameter found for " + simpleFunctionDescriptorM14638v0);
            }
            propertySetterDescriptorImplM25287m = DescriptorFactory.m25287m(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorM14638v0.getAnnotations(), valueParameterDescriptor.getAnnotations(), false, false, false, simpleFunctionDescriptorM14638v0.getVisibility(), simpleFunctionDescriptorM14638v0.getSource());
            propertySetterDescriptorImplM25287m.m6600K0(simpleFunctionDescriptorM14638v0);
        }
        javaForKotlinOverridePropertyDescriptor.m6614R0(propertyGetterDescriptorImplM25285k, propertySetterDescriptorImplM25287m);
        return javaForKotlinOverridePropertyDescriptor;
    }

    /* JADX INFO: renamed from: j0 */
    public final JavaPropertyDescriptor m14620j0(InterfaceC5541r interfaceC5541r, KotlinType2 kotlinType2, Modality modality) {
        JavaPropertyDescriptor javaPropertyDescriptorM10304c1 = JavaPropertyDescriptor.m10304c1(mo14593C(), LazyJavaAnnotations2.m14407a(m14692w(), interfaceC5541r), modality, utils5.m8784d(interfaceC5541r.getVisibility()), false, interfaceC5541r.getName(), m14692w().m14412a().m14395t().mo7390a(interfaceC5541r), false);
        Intrinsics.m19858e(javaPropertyDescriptorM10304c1, "create(...)");
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM25278d = DescriptorFactory.m25278d(javaPropertyDescriptorM10304c1, Annotations3.f5341b.m6144b());
        Intrinsics.m19858e(propertyGetterDescriptorImplM25278d, "createDefaultGetter(...)");
        javaPropertyDescriptorM10304c1.m6614R0(propertyGetterDescriptorImplM25278d, null);
        KotlinType2 kotlinType2M14689q = kotlinType2 == null ? m14689q(interfaceC5541r, context3.m14370f(m14692w(), javaPropertyDescriptorM10304c1, interfaceC5541r, 0, 4, null)) : kotlinType2;
        javaPropertyDescriptorM10304c1.m6620Y0(kotlinType2M14689q, Collections5.m22325m(), mo14642z(), null, Collections5.m22325m());
        propertyGetterDescriptorImplM25278d.m6647N0(kotlinType2M14689q);
        return javaPropertyDescriptorM10304c1;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: l */
    public Set<Name2> mo14621l(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        return _Sets.m22037l(this.f12983r.invoke(), this.f12985t.invoke().keySet());
    }

    /* JADX INFO: renamed from: l0 */
    public final List<ValueParameterDescriptor> m14622l0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        Collection<InterfaceC5546w> collectionMo7762n = this.f12980o.mo7762n();
        ArrayList arrayList = new ArrayList(collectionMo7762n.size());
        JavaTypeAttributes javaTypeAttributesM14944b = JavaTypeAttributes2.m14944b(TypeUsage.COMMON, false, false, null, 6, null);
        Iterator<InterfaceC5546w> it = collectionMo7762n.iterator();
        int i9 = 0;
        while (true) {
            int i10 = i9;
            if (!it.hasNext()) {
                return arrayList;
            }
            i9 = i10 + 1;
            InterfaceC5546w next = it.next();
            KotlinType2 kotlinType2M14959o = m14692w().m14418g().m14959o(next.getType(), javaTypeAttributesM14944b);
            arrayList.add(new ValueParameterDescriptorImpl(classConstructorDescriptorImpl, null, i10, Annotations3.f5341b.m6144b(), next.getName(), kotlinType2M14959o, false, false, false, next.mo7802h() ? m14692w().m14412a().m14388m().mo3424n().m4928k(kotlinType2M14959o) : null, m14692w().m14412a().m14395t().mo7390a(next)));
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final SimpleFunctionDescriptor m14623m0(SimpleFunctionDescriptor simpleFunctionDescriptor, Name2 name2) {
        FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo3396s = simpleFunctionDescriptor.mo3396s();
        aVarMo3396s.mo3415q(name2);
        aVarMo3396s.mo3418t();
        aVarMo3396s.mo3406h();
        FunctionDescriptor functionDescriptorBuild = aVarMo3396s.build();
        Intrinsics.m19856c(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX INFO: renamed from: n0 */
    public final SimpleFunctionDescriptor m14625n0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        FqName fqNameM23583l;
        FqNameUnsafe fqNameUnsafeM26265m;
        List<ValueParameterDescriptor> listMo3437i = simpleFunctionDescriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) _Collections.m21936z0(listMo3437i);
        if (valueParameterDescriptor != null) {
            ClassifierDescriptor classifierDescriptorMo1839w = valueParameterDescriptor.getType().mo2485J0().mo1839w();
            if (classifierDescriptorMo1839w == null || (fqNameUnsafeM26265m = DescriptorUtils2.m26265m(classifierDescriptorMo1839w)) == null) {
                fqNameM23583l = null;
            } else {
                if (!fqNameUnsafeM26265m.m23577f()) {
                    fqNameUnsafeM26265m = null;
                }
                if (fqNameUnsafeM26265m != null) {
                    fqNameM23583l = fqNameUnsafeM26265m.m23583l();
                } else {
                    fqNameM23583l = null;
                }
            }
            if (!Intrinsics.m19854a(fqNameM23583l, StandardNames.f4081t)) {
                valueParameterDescriptor = null;
            }
            if (valueParameterDescriptor != null) {
                FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo3396s = simpleFunctionDescriptor.mo3396s();
                List<ValueParameterDescriptor> listMo3437i2 = simpleFunctionDescriptor.mo3437i();
                Intrinsics.m19858e(listMo3437i2, "getValueParameters(...)");
                SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) aVarMo3396s.mo3402d(_Collections.m21911e0(listMo3437i2, 1)).mo3407i(valueParameterDescriptor.getType().mo2483H0().get(0).getType()).build();
                SimpleFunctionDescriptorImpl simpleFunctionDescriptorImpl = (SimpleFunctionDescriptorImpl) simpleFunctionDescriptor2;
                if (simpleFunctionDescriptorImpl != null) {
                    simpleFunctionDescriptorImpl.m6770e1(true);
                }
                return simpleFunctionDescriptor2;
            }
        }
        return null;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: o */
    public void mo14626o(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics.m19859f(result, "result");
        Intrinsics.m19859f(name, "name");
        if (this.f12980o.mo7765v() && m14694y().invoke().mo14541d(name) != null) {
            if (result.isEmpty()) {
                InterfaceC5546w interfaceC5546wMo14541d = m14694y().invoke().mo14541d(name);
                Intrinsics.m19856c(interfaceC5546wMo14541d);
                result.add(m14602I0(interfaceC5546wMo14541d));
            } else {
                Iterator<T> it = result.iterator();
                while (it.hasNext()) {
                    if (((SimpleFunctionDescriptor) it.next()).mo3437i().isEmpty()) {
                    }
                }
                InterfaceC5546w interfaceC5546wMo14541d2 = m14694y().invoke().mo14541d(name);
                Intrinsics.m19856c(interfaceC5546wMo14541d2);
                result.add(m14602I0(interfaceC5546wMo14541d2));
            }
        }
        m14692w().m14412a().m14398w().mo26386c(m14692w(), mo14593C(), name, result);
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m14627o0(PropertyDescriptor2 propertyDescriptor2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        if (JavaDescriptorUtil.m14546a(propertyDescriptor2)) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM14637u0 = m14637u0(propertyDescriptor2, function1);
        SimpleFunctionDescriptor simpleFunctionDescriptorM14638v0 = m14638v0(propertyDescriptor2, function1);
        if (simpleFunctionDescriptorM14637u0 == null) {
            return false;
        }
        if (propertyDescriptor2.mo3435f0()) {
            return simpleFunctionDescriptorM14638v0 != null && simpleFunctionDescriptorM14638v0.mo1813k() == simpleFunctionDescriptorM14637u0.mo1813k();
        }
        return true;
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m14629p0(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        OverridingUtil.i.a aVarM25397c = OverridingUtil.f21024f.m25382F(callableDescriptor2, callableDescriptor, true).m25397c();
        Intrinsics.m19858e(aVarM25397c, "getResult(...)");
        return aVarM25397c == OverridingUtil.i.a.OVERRIDABLE && !JavaIncompatibilityRulesOverridabilityCondition.f7083a.m8872a(callableDescriptor2, callableDescriptor);
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m14630q0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SpecialGenericSignatures.a aVar = SpecialGenericSignatures.f7021a;
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        Name2 name2M8765b = aVar.m8765b(name);
        if (name2M8765b == null) {
            return false;
        }
        Set<SimpleFunctionDescriptor> setM14641y0 = m14641y0(name2M8765b);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM14641y0) {
            if (specialBuiltinMembers.m8745a((SimpleFunctionDescriptor) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM14623m0 = m14623m0(simpleFunctionDescriptor, name2M8765b);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (m14632r0((SimpleFunctionDescriptor) it.next(), simpleFunctionDescriptorM14623m0)) {
                return true;
            }
        }
        return false;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: r */
    public void mo14631r(Collection<SimpleFunctionDescriptor> result, Name2 name) {
        Intrinsics.m19859f(result, "result");
        Intrinsics.m19859f(name, "name");
        Set<SimpleFunctionDescriptor> setM14641y0 = m14641y0(name);
        if (!SpecialGenericSignatures.f7021a.m8774k(name) && !specialBuiltinMembers3.f7055o.m8826l(name)) {
            if (!(setM14641y0 instanceof Collection) || !setM14641y0.isEmpty()) {
                Iterator<T> it = setM14641y0.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((FunctionDescriptor) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : setM14641y0) {
                if (m14594C0((SimpleFunctionDescriptor) obj)) {
                    arrayList.add(obj);
                }
            }
            m14607W(result, name, arrayList, false);
            return;
        }
        SmartSet smartSetM6191a = SmartSet.f5378j.m6191a();
        Collection<? extends SimpleFunctionDescriptor> collectionM10031d = DescriptorResolverUtils.m10031d(name, setM14641y0, Collections5.m22325m(), mo14593C(), ErrorReporter.f1100a, m14692w().m14412a().m14386k().mo3075a());
        Intrinsics.m19858e(collectionM10031d, "resolveOverridesForNonStaticMembers(...)");
        m14608X(name, result, collectionM10031d, result, new b(this));
        m14608X(name, result, collectionM10031d, smartSetM6191a, new c(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setM14641y0) {
            if (m14594C0((SimpleFunctionDescriptor) obj2)) {
                arrayList2.add(obj2);
            }
        }
        m14607W(result, name, _Collections.m21882H0(arrayList2, smartSetM6191a), true);
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m14632r0(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        if (specialBuiltinMembers2.f7053o.m8820k(simpleFunctionDescriptor)) {
            functionDescriptor = functionDescriptor.mo3423a();
        }
        Intrinsics.m19856c(functionDescriptor);
        return m14629p0(functionDescriptor, simpleFunctionDescriptor);
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: s */
    public void mo14633s(Name2 name, Collection<PropertyDescriptor2> result) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(result, "result");
        if (this.f12980o.mo7764t()) {
            m14610Z(name, result);
        }
        Set<PropertyDescriptor2> setM14591A0 = m14591A0(name);
        if (setM14591A0.isEmpty()) {
            return;
        }
        SmartSet.b bVar = SmartSet.f5378j;
        SmartSet smartSetM6191a = bVar.m6191a();
        SmartSet smartSetM6191a2 = bVar.m6191a();
        m14609Y(setM14591A0, result, smartSetM6191a, new d());
        m14609Y(_Sets.m22035j(setM14591A0, smartSetM6191a), smartSetM6191a2, null, new e());
        Collection<? extends PropertyDescriptor2> collectionM10031d = DescriptorResolverUtils.m10031d(name, _Sets.m22037l(setM14591A0, smartSetM6191a2), result, mo14593C(), m14692w().m14412a().m14378c(), m14692w().m14412a().m14386k().mo3075a());
        Intrinsics.m19858e(collectionM10031d, "resolveOverridesForNonStaticMembers(...)");
        result.addAll(collectionM10031d);
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m14634s0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM14625n0 = m14625n0(simpleFunctionDescriptor);
        if (simpleFunctionDescriptorM14625n0 == null) {
            return false;
        }
        Name2 name = simpleFunctionDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        Set<SimpleFunctionDescriptor> setM14641y0 = m14641y0(name);
        if ((setM14641y0 instanceof Collection) && setM14641y0.isEmpty()) {
            return false;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : setM14641y0) {
            if (simpleFunctionDescriptor2.isSuspend() && m14629p0(simpleFunctionDescriptorM14625n0, simpleFunctionDescriptor2)) {
                return true;
            }
        }
        return false;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: t */
    public Set<Name2> mo14635t(MemberScope2 kindFilter, Function1<? super Name2, Boolean> function1) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        if (this.f12980o.mo7764t()) {
            return mo383b();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(m14694y().invoke().mo14543f());
        Collection<KotlinType2> collectionMo2520o = mo14593C().mo1811h().mo2520o();
        Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
        Iterator<T> it = collectionMo2520o.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(linkedHashSet, ((KotlinType2) it.next()).mo2491o().mo385d());
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: t0 */
    public final SimpleFunctionDescriptor m14636t0(PropertyDescriptor2 propertyDescriptor2, String str, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        Name2 name2M23594j = Name2.m23594j(str);
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        Iterator<T> it = function1.invoke(name2M23594j).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.mo3437i().size() == 0) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f2458a;
                KotlinType2 returnType = simpleFunctionDescriptor2.getReturnType();
                if (returnType != null && kotlinTypeChecker.mo3045c(returnType, propertyDescriptor2.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    @Override // p297e7.LazyJavaScope
    public String toString() {
        return "Lazy Java member scope for " + this.f12980o.mo7758d();
    }

    /* JADX INFO: renamed from: u0 */
    public final SimpleFunctionDescriptor m14637u0(PropertyDescriptor2 propertyDescriptor2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        PropertyGetterDescriptor getter = propertyDescriptor2.getGetter();
        PropertyGetterDescriptor propertyGetterDescriptor = getter != null ? (PropertyGetterDescriptor) specialBuiltinMembers.m8748d(getter) : null;
        String strM8837a = propertyGetterDescriptor != null ? ClassicBuiltinSpecialProperties.f7064a.m8837a(propertyGetterDescriptor) : null;
        if (strM8837a != null && !specialBuiltinMembers.m8750f(mo14593C(), propertyGetterDescriptor)) {
            return m14636t0(propertyDescriptor2, strM8837a, function1);
        }
        String strM23597e = propertyDescriptor2.getName().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        return m14636t0(propertyDescriptor2, JvmAbi.m8713b(strM23597e), function1);
    }

    /* JADX INFO: renamed from: v0 */
    public final SimpleFunctionDescriptor m14638v0(PropertyDescriptor2 propertyDescriptor2, Function1<? super Name2, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        KotlinType2 returnType;
        String strM23597e = propertyDescriptor2.getName().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        Name2 name2M23594j = Name2.m23594j(JvmAbi.m8716e(strM23597e));
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        Iterator<T> it = function1.invoke(name2M23594j).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.mo3437i().size() == 1 && (returnType = simpleFunctionDescriptor2.getReturnType()) != null && KotlinBuiltIns.m4864C0(returnType)) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f2458a;
                List<ValueParameterDescriptor> listMo3437i = simpleFunctionDescriptor2.mo3437i();
                Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
                if (kotlinTypeChecker.mo3044b(((ValueParameterDescriptor) _Collections.m21887M0(listMo3437i)).getType(), propertyDescriptor2.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    /* JADX INFO: renamed from: w0 */
    public final DescriptorVisibility2 m14639w0(ClassDescriptor classDescriptor) {
        DescriptorVisibility2 visibility = classDescriptor.getVisibility();
        Intrinsics.m19858e(visibility, "getVisibility(...)");
        if (!Intrinsics.m19854a(visibility, JavaDescriptorVisibilities.f7080b)) {
            return visibility;
        }
        DescriptorVisibility2 PROTECTED_AND_PACKAGE = JavaDescriptorVisibilities.f7081c;
        Intrinsics.m19858e(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
        return PROTECTED_AND_PACKAGE;
    }

    /* JADX INFO: renamed from: x0 */
    public final storage5<List<ClassConstructorDescriptor>> m14640x0() {
        return this.f12982q;
    }

    /* JADX INFO: renamed from: y0 */
    public final Set<SimpleFunctionDescriptor> m14641y0(Name2 name2) {
        Collection<KotlinType2> collectionM14613c0 = m14613c0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionM14613c0.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(linkedHashSet, ((KotlinType2) it.next()).mo2491o().mo382a(name2, LookupLocation3.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: z */
    public ReceiverParameterDescriptor mo14642z() {
        return DescriptorUtils.m25317l(mo14593C());
    }

    @Override // p297e7.LazyJavaScope
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo14593C() {
        return this.f12979n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassMemberScope(context6 c9, ClassDescriptor ownerDescriptor, InterfaceC5530g jClass, boolean z9, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        super(c9, lazyJavaClassMemberScope);
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(ownerDescriptor, "ownerDescriptor");
        Intrinsics.m19859f(jClass, "jClass");
        this.f12979n = ownerDescriptor;
        this.f12980o = jClass;
        this.f12981p = z9;
        this.f12982q = c9.m14416e().mo2302a(new f(c9));
        this.f12983r = c9.m14416e().mo2302a(new j());
        this.f12984s = c9.m14416e().mo2302a(new h(c9, this));
        this.f12985t = c9.m14416e().mo2302a(new g());
        this.f12986u = c9.m14416e().mo2310i(new k(c9));
    }
}
