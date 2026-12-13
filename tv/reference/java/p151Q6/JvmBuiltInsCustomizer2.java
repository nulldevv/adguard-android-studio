package p151Q6;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p044E7.NameResolverUtil;
import p062G7.DeserializedClassDescriptor;
import p071H7.StorageManager;
import p071H7.storage;
import p071H7.storage3;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.SpecialTypes;
import p080I7.TypeSubstitutor;
import p133O6.KotlinBuiltIns;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.ModalityUtils;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p160R6.SimpleFunctionDescriptor;
import p160R6.SourceElement;
import p160R6.ValueParameterDescriptor;
import p160R6.descriptorUtil;
import p160R6.findClassInModule;
import p169S6.Annotations3;
import p169S6.annotationUtil;
import p170S7.DFS;
import p170S7.SmartSet;
import p178T6.AdditionalClassPartsProvider;
import p178T6.PlatformDependentDeclarationFilter;
import p178T6.PlatformDependentDeclarationFilter2;
import p187U6.ClassDescriptorImpl;
import p187U6.PackageFragmentDescriptorImpl;
import p232Z6.LookupLocation3;
import p256b7.JavaResolverCache;
import p297e7.LazyJavaClassDescriptor;
import p297e7.LazyJavaClassMemberScope;
import p347j7.SignatureBuildingComponents;
import p347j7.methodSignatureBuildingUtils;
import p347j7.methodSignatureMapping4;
import p367l7.C6535i;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.Sets2;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p457u7.OverridingUtil;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q6.i, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInsCustomizer2 implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ KProperty4<Object>[] f4927i = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(JvmBuiltInsCustomizer2.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(JvmBuiltInsCustomizer2.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(JvmBuiltInsCustomizer2.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};

    /* JADX INFO: renamed from: a */
    public final ModuleDescriptor f4928a;

    /* JADX INFO: renamed from: b */
    public final JavaToKotlinClassMapper f4929b;

    /* JADX INFO: renamed from: c */
    public final storage5 f4930c;

    /* JADX INFO: renamed from: d */
    public final KotlinType2 f4931d;

    /* JADX INFO: renamed from: e */
    public final storage5 f4932e;

    /* JADX INFO: renamed from: f */
    public final storage<FqName, ClassDescriptor> f4933f;

    /* JADX INFO: renamed from: g */
    public final storage5 f4934g;

    /* JADX INFO: renamed from: h */
    public final storage3<Tuples<String, String>, Annotations3> f4935h;

    /* JADX INFO: renamed from: Q6.i$a */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public enum a {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    }

    /* JADX INFO: renamed from: Q6.i$b */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4936a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f4936a = iArr;
        }
    }

    /* JADX INFO: renamed from: Q6.i$c */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class c extends Lambda implements InterfaceC0107a<KotlinType4> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageManager f4938i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(StorageManager storageManager) {
            super(0);
            this.f4938i = storageManager;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke() {
            return findClassInModule.m5868c(JvmBuiltInsCustomizer2.this.m5597u().m5570a(), JvmBuiltInClassDescriptorFactory.f4902d.m5562a(), new NotFoundClasses(this.f4938i, JvmBuiltInsCustomizer2.this.m5597u().m5570a())).mo1936r();
        }
    }

    /* JADX INFO: renamed from: Q6.i$d */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class d extends PackageFragmentDescriptorImpl {
        public d(ModuleDescriptor moduleDescriptor, FqName fqName) {
            super(moduleDescriptor, fqName);
        }

        @Override // p160R6.PackageFragmentDescriptor
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public MemberScope3.b mo1327o() {
            return MemberScope3.b.f336b;
        }
    }

    /* JADX INFO: renamed from: Q6.i$e */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class e extends Lambda implements InterfaceC0107a<KotlinType2> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            KotlinType4 kotlinType4M4926i = JvmBuiltInsCustomizer2.this.f4928a.mo3424n().m4926i();
            Intrinsics.m19858e(kotlinType4M4926i, "getAnyType(...)");
            return kotlinType4M4926i;
        }
    }

    /* JADX INFO: renamed from: Q6.i$f */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class f extends Lambda implements Function1<Tuples<? extends String, ? extends String>, Annotations3> {
        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Annotations3 invoke(Tuples<String, String> tuples) {
            Intrinsics.m19859f(tuples, "<name for destructuring parameter 0>");
            String strM21608a = tuples.m21608a();
            String strM21609b = tuples.m21609b();
            return Annotations3.f5341b.m6143a(CollectionsJVM.m22317e(annotationUtil.m6140a(JvmBuiltInsCustomizer2.this.f4928a.mo3424n(), CoreConstants.SINGLE_QUOTE_CHAR + strM21608a + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + strM21609b + "()' stdlib extension instead", strM21609b + "()", "HIDDEN", false)));
        }
    }

    /* JADX INFO: renamed from: Q6.i$g */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class g extends Lambda implements InterfaceC0107a<ClassDescriptor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LazyJavaClassDescriptor f4941e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ClassDescriptor f4942i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(LazyJavaClassDescriptor lazyJavaClassDescriptor, ClassDescriptor classDescriptor) {
            super(0);
            this.f4941e = lazyJavaClassDescriptor;
            this.f4942i = classDescriptor;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke() {
            LazyJavaClassDescriptor lazyJavaClassDescriptor = this.f4941e;
            JavaResolverCache EMPTY = JavaResolverCache.f8332a;
            Intrinsics.m19858e(EMPTY, "EMPTY");
            return lazyJavaClassDescriptor.m14571K0(EMPTY, this.f4942i);
        }
    }

    /* JADX INFO: renamed from: Q6.i$h */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class h extends Lambda implements Function1<MemberScope3, Collection<? extends SimpleFunctionDescriptor>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Name2 f4943e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Name2 name2) {
            super(1);
            this.f4943e = name2;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(MemberScope3 it) {
            Intrinsics.m19859f(it, "it");
            return it.mo382a(this.f4943e, LookupLocation3.FROM_BUILTINS);
        }
    }

    /* JADX INFO: renamed from: Q6.i$i */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class i extends DFS.b<ClassDescriptor, a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f4944a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Ref3<a> f4945b;

        public i(String str, Ref3<a> ref3) {
            this.f4944a = str;
            this.f4945b = ref3;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [Q6.i$a, T] */
        /* JADX WARN: Type inference failed for: r0v5, types: [Q6.i$a, T] */
        /* JADX WARN: Type inference failed for: r0v6, types: [Q6.i$a, T] */
        /* JADX WARN: Type inference failed for: r0v7, types: [Q6.i$a, T] */
        @Override // p170S7.DFS.b, p170S7.DFS.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo5607c(ClassDescriptor javaClassDescriptor) {
            Intrinsics.m19859f(javaClassDescriptor, "javaClassDescriptor");
            String strM19024a = methodSignatureBuildingUtils.m19024a(SignatureBuildingComponents.f16287a, javaClassDescriptor, this.f4944a);
            JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f4951a;
            if (jvmBuiltInsSignatures.m5619f().contains(strM19024a)) {
                this.f4945b.f16745e = a.HIDDEN;
            } else if (jvmBuiltInsSignatures.m5622i().contains(strM19024a)) {
                this.f4945b.f16745e = a.VISIBLE;
            } else if (jvmBuiltInsSignatures.m5616c().contains(strM19024a)) {
                this.f4945b.f16745e = a.DEPRECATED_LIST_METHODS;
            } else if (jvmBuiltInsSignatures.m5617d().contains(strM19024a)) {
                this.f4945b.f16745e = a.DROP;
            }
            return this.f4945b.f16745e == null;
        }

        @Override // p170S7.DFS.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a mo5606a() {
            a aVar = this.f4945b.f16745e;
            return aVar == null ? a.NOT_CONSIDERED : aVar;
        }
    }

    /* JADX INFO: renamed from: Q6.i$j */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class j extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {
        public j() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0021  */
        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            boolean z9;
            if (callableMemberDescriptor.mo3439j() == CallableMemberDescriptor.a.DECLARATION) {
                JavaToKotlinClassMapper javaToKotlinClassMapper = JvmBuiltInsCustomizer2.this.f4929b;
                DeclarationDescriptor declarationDescriptorMo1806b = callableMemberDescriptor.mo1806b();
                Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                if (javaToKotlinClassMapper.m5551c((ClassDescriptor) declarationDescriptorMo1806b)) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            } else {
                z9 = false;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: Q6.i$k */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class k extends Lambda implements InterfaceC0107a<Annotations3> {
        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Annotations3 invoke() {
            return Annotations3.f5341b.m6143a(CollectionsJVM.m22317e(annotationUtil.m6141b(JvmBuiltInsCustomizer2.this.f4928a.mo3424n(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null)));
        }
    }

    public JvmBuiltInsCustomizer2(ModuleDescriptor moduleDescriptor, StorageManager storageManager, InterfaceC0107a<JvmBuiltIns.b> settingsComputation) {
        Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(settingsComputation, "settingsComputation");
        this.f4928a = moduleDescriptor;
        this.f4929b = JavaToKotlinClassMapper.f4901a;
        this.f4930c = storageManager.mo2302a(settingsComputation);
        this.f4931d = m5590l(storageManager);
        this.f4932e = storageManager.mo2302a(new c(storageManager));
        this.f4933f = storageManager.mo2304c();
        this.f4934g = storageManager.mo2302a(new k());
        this.f4935h = storageManager.mo2308g(new f());
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m5581o(ConstructorDescriptor constructorDescriptor, TypeSubstitutor typeSubstitutor, ConstructorDescriptor constructorDescriptor2) {
        return OverridingUtil.m25377x(constructorDescriptor, constructorDescriptor2.mo1933c(typeSubstitutor)) == OverridingUtil.i.a.OVERRIDABLE;
    }

    /* JADX INFO: renamed from: s */
    public static final Iterable m5582s(JvmBuiltInsCustomizer2 this$0, ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(this$0, "this$0");
        Collection<KotlinType2> collectionMo2520o = classDescriptor.mo1811h().mo2520o();
        Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionMo2520o.iterator();
        while (it.hasNext()) {
            ClassifierDescriptor classifierDescriptorMo1839w = ((KotlinType2) it.next()).mo2485J0().mo1839w();
            ClassDescriptor classDescriptorM5594q = null;
            ClassifierDescriptor classifierDescriptorMo3423a = classifierDescriptorMo1839w != null ? classifierDescriptorMo1839w.mo3423a() : null;
            ClassDescriptor classDescriptor2 = classifierDescriptorMo3423a instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo3423a : null;
            if (classDescriptor2 != null && (classDescriptorM5594q = this$0.m5594q(classDescriptor2)) == null) {
                classDescriptorM5594q = classDescriptor2;
            }
            if (classDescriptorM5594q != null) {
                arrayList.add(classDescriptorM5594q);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: w */
    public static final Iterable m5583w(CallableMemberDescriptor callableMemberDescriptor) {
        return callableMemberDescriptor.mo3423a().mo3434e();
    }

    @Override // p178T6.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: a */
    public Collection<ClassConstructorDescriptor> mo5584a(ClassDescriptor classDescriptor) {
        ClassDescriptor classDescriptorM5548f;
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        if (classDescriptor.mo1812j() != ClassKind.CLASS || !m5597u().m5571b()) {
            return Collections5.m22325m();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM5594q = m5594q(classDescriptor);
        if (lazyJavaClassDescriptorM5594q != null && (classDescriptorM5548f = JavaToKotlinClassMapper.m5548f(this.f4929b, DescriptorUtils2.m26264l(lazyJavaClassDescriptorM5594q), JvmBuiltInsCustomizer.f4879h.m5527a(), null, 4, null)) != null) {
            TypeSubstitutor typeSubstitutorM2744c = mappingUtil.m5625a(classDescriptorM5548f, lazyJavaClassDescriptorM5594q).m2744c();
            List<ClassConstructorDescriptor> listMo1810g = lazyJavaClassDescriptorM5594q.mo1810g();
            ArrayList<ClassConstructorDescriptor> arrayList = new ArrayList();
            for (Object obj : listMo1810g) {
                ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) obj;
                if (classConstructorDescriptor.getVisibility().m5865d()) {
                    Collection<ClassConstructorDescriptor> collectionMo1810g = classDescriptorM5548f.mo1810g();
                    Intrinsics.m19858e(collectionMo1810g, "getConstructors(...)");
                    if (!(collectionMo1810g instanceof Collection) || !collectionMo1810g.isEmpty()) {
                        Iterator<T> it = collectionMo1810g.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ClassConstructorDescriptor classConstructorDescriptor2 = (ClassConstructorDescriptor) it.next();
                                Intrinsics.m19856c(classConstructorDescriptor2);
                                if (m5581o(classConstructorDescriptor2, typeSubstitutorM2744c, classConstructorDescriptor)) {
                                }
                            }
                        }
                    }
                    if (!m5599x(classConstructorDescriptor, classDescriptor) && !KotlinBuiltIns.m4884k0(classConstructorDescriptor) && !JvmBuiltInsSignatures.f4951a.m5618e().contains(methodSignatureBuildingUtils.m19024a(SignatureBuildingComponents.f16287a, lazyJavaClassDescriptorM5594q, methodSignatureMapping4.m19027c(classConstructorDescriptor, false, false, 3, null)))) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
            for (ClassConstructorDescriptor classConstructorDescriptor3 : arrayList) {
                FunctionDescriptor.a<? extends FunctionDescriptor> aVarMo3396s = classConstructorDescriptor3.mo3396s();
                aVarMo3396s.mo3411m(classDescriptor);
                aVarMo3396s.mo3407i(classDescriptor.mo1936r());
                aVarMo3396s.mo3406h();
                aVarMo3396s.mo3404f(typeSubstitutorM2744c.m2772j());
                if (!JvmBuiltInsSignatures.f4951a.m5621h().contains(methodSignatureBuildingUtils.m19024a(SignatureBuildingComponents.f16287a, lazyJavaClassDescriptorM5594q, methodSignatureMapping4.m19027c(classConstructorDescriptor3, false, false, 3, null)))) {
                    aVarMo3396s.mo3408j(m5596t());
                }
                FunctionDescriptor functionDescriptorBuild = aVarMo3396s.build();
                Intrinsics.m19857d(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                arrayList2.add((ClassConstructorDescriptor) functionDescriptorBuild);
            }
            return arrayList2;
        }
        return Collections5.m22325m();
    }

    @Override // p178T6.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: b */
    public Collection<KotlinType2> mo5585b(ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        FqNameUnsafe fqNameUnsafeM26265m = DescriptorUtils2.m26265m(classDescriptor);
        JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f4951a;
        if (!jvmBuiltInsSignatures.m5623j(fqNameUnsafeM26265m)) {
            return jvmBuiltInsSignatures.m5624k(fqNameUnsafeM26265m) ? CollectionsJVM.m22317e(this.f4931d) : Collections5.m22325m();
        }
        KotlinType4 kotlinType4M5592n = m5592n();
        Intrinsics.m19858e(kotlinType4M5592n, "<get-cloneableType>(...)");
        return Collections5.m22328p(kotlinType4M5592n, this.f4931d);
    }

    @Override // p178T6.PlatformDependentDeclarationFilter
    /* JADX INFO: renamed from: c */
    public boolean mo5586c(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        LazyJavaClassDescriptor lazyJavaClassDescriptorM5594q = m5594q(classDescriptor);
        if (lazyJavaClassDescriptorM5594q == null || !functionDescriptor.getAnnotations().mo1765T(PlatformDependentDeclarationFilter2.m6383a())) {
            return true;
        }
        if (!m5597u().m5571b()) {
            return false;
        }
        String strM19027c = methodSignatureMapping4.m19027c(functionDescriptor, false, false, 3, null);
        LazyJavaClassMemberScope lazyJavaClassMemberScopeMo5796B0 = lazyJavaClassDescriptorM5594q.mo5796B0();
        Name2 name = functionDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        Collection<SimpleFunctionDescriptor> collectionMo382a = lazyJavaClassMemberScopeMo5796B0.mo382a(name, LookupLocation3.FROM_BUILTINS);
        if (!(collectionMo382a instanceof Collection) || !collectionMo382a.isEmpty()) {
            Iterator<T> it = collectionMo382a.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m19854a(methodSignatureMapping4.m19027c((SimpleFunctionDescriptor) it.next(), false, false, 3, null), strM19027c)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p178T6.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: d */
    public Collection<SimpleFunctionDescriptor> mo5587d(Name2 name, ClassDescriptor classDescriptor) {
        Annotations3 annotations3Invoke;
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        if (Intrinsics.m19854a(name, CloneableClassScope.f4877e.m5524a()) && (classDescriptor instanceof DeserializedClassDescriptor) && KotlinBuiltIns.m4878e0(classDescriptor)) {
            DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) classDescriptor;
            List<C6535i> listM20233I0 = deserializedClassDescriptor.m1802X0().m20233I0();
            Intrinsics.m19858e(listM20233I0, "getFunctionList(...)");
            if (!(listM20233I0 instanceof Collection) || !listM20233I0.isEmpty()) {
                Iterator<T> it = listM20233I0.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m19854a(NameResolverUtil.m1357b(deserializedClassDescriptor.m1801W0().m1317g(), ((C6535i) it.next()).m20511e0()), CloneableClassScope.f4877e.m5524a())) {
                        return Collections5.m22325m();
                    }
                }
            }
            return CollectionsJVM.m22317e(m5589k(deserializedClassDescriptor, (SimpleFunctionDescriptor) _Collections.m21886L0(m5592n().mo2491o().mo382a(name, LookupLocation3.FROM_BUILTINS))));
        }
        if (!m5597u().m5571b()) {
            return Collections5.m22325m();
        }
        Collection<SimpleFunctionDescriptor> collectionM5591m = m5591m(classDescriptor, new h(name));
        ArrayList arrayList = new ArrayList();
        for (SimpleFunctionDescriptor simpleFunctionDescriptor : collectionM5591m) {
            DeclarationDescriptor declarationDescriptorMo1806b = simpleFunctionDescriptor.mo1806b();
            Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            FunctionDescriptor functionDescriptorMo1933c = simpleFunctionDescriptor.mo1933c(mappingUtil.m5625a((ClassDescriptor) declarationDescriptorMo1806b, classDescriptor).m2744c());
            Intrinsics.m19857d(functionDescriptorMo1933c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo3396s = ((SimpleFunctionDescriptor) functionDescriptorMo1933c).mo3396s();
            aVarMo3396s.mo3411m(classDescriptor);
            aVarMo3396s.mo3412n(classDescriptor.mo5798F0());
            aVarMo3396s.mo3406h();
            int i9 = b.f4936a[m5595r(simpleFunctionDescriptor).ordinal()];
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = null;
            if (i9 != 1) {
                if (i9 == 2) {
                    Name2 name2 = simpleFunctionDescriptor.getName();
                    if (Intrinsics.m19854a(name2, JvmBuiltInsCustomizer3.f4948a)) {
                        annotations3Invoke = this.f4935h.invoke(Tuples3.m21624a(simpleFunctionDescriptor.getName().m23597e(), "first"));
                    } else {
                        if (!Intrinsics.m19854a(name2, JvmBuiltInsCustomizer3.f4949b)) {
                            throw new IllegalStateException(("Unexpected name: " + simpleFunctionDescriptor.getName()).toString());
                        }
                        annotations3Invoke = this.f4935h.invoke(Tuples3.m21624a(simpleFunctionDescriptor.getName().m23597e(), "last"));
                    }
                    aVarMo3396s.mo3408j(annotations3Invoke);
                } else if (i9 == 3) {
                    aVarMo3396s.mo3408j(m5596t());
                } else if (i9 != 4) {
                }
                FunctionDescriptor functionDescriptorBuild = aVarMo3396s.build();
                Intrinsics.m19856c(functionDescriptorBuild);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild;
            } else if (!ModalityUtils.m5751a(classDescriptor)) {
                aVarMo3396s.mo3409k();
                FunctionDescriptor functionDescriptorBuild2 = aVarMo3396s.build();
                Intrinsics.m19856c(functionDescriptorBuild2);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild2;
            }
            if (simpleFunctionDescriptor2 != null) {
                arrayList.add(simpleFunctionDescriptor2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final SimpleFunctionDescriptor m5589k(DeserializedClassDescriptor deserializedClassDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor) {
        FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo3396s = simpleFunctionDescriptor.mo3396s();
        aVarMo3396s.mo3411m(deserializedClassDescriptor);
        aVarMo3396s.mo3401c(DescriptorVisibilities.f5126e);
        aVarMo3396s.mo3407i(deserializedClassDescriptor.mo1936r());
        aVarMo3396s.mo3412n(deserializedClassDescriptor.mo5798F0());
        FunctionDescriptor functionDescriptorBuild = aVarMo3396s.build();
        Intrinsics.m19856c(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    /* JADX INFO: renamed from: l */
    public final KotlinType2 m5590l(StorageManager storageManager) {
        ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new d(this.f4928a, new FqName("java.io")), Name2.m23594j("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, CollectionsJVM.m22317e(new SpecialTypes(storageManager, new e())), SourceElement.f5097a, false, storageManager);
        classDescriptorImpl.m6726H0(MemberScope3.b.f336b, Sets2.m22029d(), null);
        KotlinType4 kotlinType4Mo1936r = classDescriptorImpl.mo1936r();
        Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
        return kotlinType4Mo1936r;
    }

    /* JADX INFO: renamed from: m */
    public final Collection<SimpleFunctionDescriptor> m5591m(ClassDescriptor classDescriptor, Function1<? super MemberScope3, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        LazyJavaClassDescriptor lazyJavaClassDescriptorM5594q = m5594q(classDescriptor);
        if (lazyJavaClassDescriptorM5594q == null) {
            return Collections5.m22325m();
        }
        Collection<ClassDescriptor> collectionM5554g = this.f4929b.m5554g(DescriptorUtils2.m26264l(lazyJavaClassDescriptorM5594q), JvmBuiltInsCustomizer.f4879h.m5527a());
        ClassDescriptor classDescriptor2 = (ClassDescriptor) _Collections.m21935y0(collectionM5554g);
        if (classDescriptor2 == null) {
            return Collections5.m22325m();
        }
        SmartSet.b bVar = SmartSet.f5378j;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionM5554g, 10));
        Iterator<T> it = collectionM5554g.iterator();
        while (it.hasNext()) {
            arrayList.add(DescriptorUtils2.m26264l((ClassDescriptor) it.next()));
        }
        SmartSet smartSetM6192b = bVar.m6192b(arrayList);
        boolean zM5551c = this.f4929b.m5551c(classDescriptor);
        MemberScope3 memberScope3Mo5796B0 = this.f4933f.mo2293a(DescriptorUtils2.m26264l(lazyJavaClassDescriptorM5594q), new g(lazyJavaClassDescriptorM5594q, classDescriptor2)).mo5796B0();
        Intrinsics.m19858e(memberScope3Mo5796B0, "getUnsubstitutedMemberScope(...)");
        Collection<? extends SimpleFunctionDescriptor> collectionInvoke = function1.invoke(memberScope3Mo5796B0);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionInvoke) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (simpleFunctionDescriptor.mo3439j() == CallableMemberDescriptor.a.DECLARATION && simpleFunctionDescriptor.getVisibility().m5865d() && !KotlinBuiltIns.m4884k0(simpleFunctionDescriptor)) {
                Collection<? extends FunctionDescriptor> collectionMo3434e = simpleFunctionDescriptor.mo3434e();
                Intrinsics.m19858e(collectionMo3434e, "getOverriddenDescriptors(...)");
                if (!(collectionMo3434e instanceof Collection) || !collectionMo3434e.isEmpty()) {
                    Iterator<T> it2 = collectionMo3434e.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            DeclarationDescriptor declarationDescriptorMo1806b = ((FunctionDescriptor) it2.next()).mo1806b();
                            Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
                            if (smartSetM6192b.contains(DescriptorUtils2.m26264l(declarationDescriptorMo1806b))) {
                            }
                        }
                    }
                }
                if (!m5598v(simpleFunctionDescriptor, zM5551c)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    public final KotlinType4 m5592n() {
        return (KotlinType4) storage7.m2346a(this.f4932e, this, f4927i[1]);
    }

    @Override // p178T6.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Set<Name2> mo5588e(ClassDescriptor classDescriptor) {
        LazyJavaClassMemberScope lazyJavaClassMemberScopeMo5796B0;
        Set<Name2> setMo383b;
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        if (!m5597u().m5571b()) {
            return Sets2.m22029d();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM5594q = m5594q(classDescriptor);
        return (lazyJavaClassDescriptorM5594q == null || (lazyJavaClassMemberScopeMo5796B0 = lazyJavaClassDescriptorM5594q.mo5796B0()) == null || (setMo383b = lazyJavaClassMemberScopeMo5796B0.mo383b()) == null) ? Sets2.m22029d() : setMo383b;
    }

    /* JADX INFO: renamed from: q */
    public final LazyJavaClassDescriptor m5594q(ClassDescriptor classDescriptor) {
        ClassId classIdM5541n;
        FqName fqNameM23551b;
        if (KotlinBuiltIns.m4870a0(classDescriptor) || !KotlinBuiltIns.m4863B0(classDescriptor)) {
            return null;
        }
        FqNameUnsafe fqNameUnsafeM26265m = DescriptorUtils2.m26265m(classDescriptor);
        if (!fqNameUnsafeM26265m.m23577f() || (classIdM5541n = JavaToKotlinClassMap.f4881a.m5541n(fqNameUnsafeM26265m)) == null || (fqNameM23551b = classIdM5541n.m23551b()) == null) {
            return null;
        }
        ClassDescriptor classDescriptorM5841d = descriptorUtil.m5841d(m5597u().m5570a(), fqNameM23551b, LookupLocation3.FROM_BUILTINS);
        if (classDescriptorM5841d instanceof LazyJavaClassDescriptor) {
            return (LazyJavaClassDescriptor) classDescriptorM5841d;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final a m5595r(FunctionDescriptor functionDescriptor) {
        DeclarationDescriptor declarationDescriptorMo1806b = functionDescriptor.mo1806b();
        Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Object objM6162b = DFS.m6162b(CollectionsJVM.m22317e((ClassDescriptor) declarationDescriptorMo1806b), new C1254h(this), new i(methodSignatureMapping4.m19027c(functionDescriptor, false, false, 3, null), new Ref3()));
        Intrinsics.m19858e(objM6162b, "dfs(...)");
        return (a) objM6162b;
    }

    /* JADX INFO: renamed from: t */
    public final Annotations3 m5596t() {
        return (Annotations3) storage7.m2346a(this.f4934g, this, f4927i[2]);
    }

    /* JADX INFO: renamed from: u */
    public final JvmBuiltIns.b m5597u() {
        return (JvmBuiltIns.b) storage7.m2346a(this.f4930c, this, f4927i[0]);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m5598v(SimpleFunctionDescriptor simpleFunctionDescriptor, boolean z9) {
        DeclarationDescriptor declarationDescriptorMo1806b = simpleFunctionDescriptor.mo1806b();
        Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strM19027c = methodSignatureMapping4.m19027c(simpleFunctionDescriptor, false, false, 3, null);
        if (z9 ^ JvmBuiltInsSignatures.f4951a.m5620g().contains(methodSignatureBuildingUtils.m19024a(SignatureBuildingComponents.f16287a, (ClassDescriptor) declarationDescriptorMo1806b, strM19027c))) {
            return true;
        }
        Boolean boolM6165e = DFS.m6165e(CollectionsJVM.m22317e(simpleFunctionDescriptor), C1253g.f4925a, new j());
        Intrinsics.m19858e(boolM6165e, "ifAny(...)");
        return boolM6165e.booleanValue();
    }

    /* JADX INFO: renamed from: x */
    public final boolean m5599x(ConstructorDescriptor constructorDescriptor, ClassDescriptor classDescriptor) {
        if (constructorDescriptor.mo3437i().size() == 1) {
            List<ValueParameterDescriptor> listMo3437i = constructorDescriptor.mo3437i();
            Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
            ClassifierDescriptor classifierDescriptorMo1839w = ((ValueParameterDescriptor) _Collections.m21887M0(listMo3437i)).getType().mo2485J0().mo1839w();
            if (Intrinsics.m19854a(classifierDescriptorMo1839w != null ? DescriptorUtils2.m26265m(classifierDescriptorMo1839w) : null, DescriptorUtils2.m26265m(classDescriptor))) {
                return true;
            }
        }
        return false;
    }
}
