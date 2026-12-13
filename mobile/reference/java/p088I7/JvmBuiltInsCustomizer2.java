package p088I7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p008A7.KProperty4;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.SpecialTypes;
import p009A8.TypeSubstitutor;
import p068G7.KotlinBuiltIns;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.ModalityUtils;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p098J7.SimpleFunctionDescriptor;
import p098J7.SourceElement;
import p098J7.ValueParameterDescriptor;
import p098J7.descriptorUtil;
import p098J7.findClassInModule;
import p108K7.Annotations3;
import p108K7.annotationUtil;
import p109K8.DFS;
import p109K8.SmartSet;
import p118L7.AdditionalClassPartsProvider;
import p118L7.PlatformDependentDeclarationFilter;
import p118L7.PlatformDependentDeclarationFilter2;
import p128M7.ClassDescriptorImpl;
import p128M7.PackageFragmentDescriptorImpl;
import p178R7.LookupLocation3;
import p198T7.JavaResolverCache;
import p228W7.LazyJavaClassDescriptor;
import p228W7.LazyJavaClassMemberScope;
import p284b8.SignatureBuildingComponents;
import p284b8.methodSignatureBuildingUtils;
import p284b8.methodSignatureMapping4;
import p313d8.C7965i;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Sets2;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p412m8.OverridingUtil;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p522w8.NameResolverUtil;
import p543y8.DeserializedClassDescriptor;
import p553z8.StorageManager;
import p553z8.storage;
import p553z8.storage3;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I7.i, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInsCustomizer2 implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ KProperty4<Object>[] f5496i = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JvmBuiltInsCustomizer2.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JvmBuiltInsCustomizer2.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JvmBuiltInsCustomizer2.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};

    /* JADX INFO: renamed from: a */
    public final ModuleDescriptor f5497a;

    /* JADX INFO: renamed from: b */
    public final JavaToKotlinClassMapper f5498b;

    /* JADX INFO: renamed from: c */
    public final storage5 f5499c;

    /* JADX INFO: renamed from: d */
    public final KotlinType2 f5500d;

    /* JADX INFO: renamed from: e */
    public final storage5 f5501e;

    /* JADX INFO: renamed from: f */
    public final storage<FqName, ClassDescriptor> f5502f;

    /* JADX INFO: renamed from: g */
    public final storage5 f5503g;

    /* JADX INFO: renamed from: h */
    public final storage3<Tuples<String, String>, Annotations3> f5504h;

    /* JADX INFO: renamed from: I7.i$a */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public enum a {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    }

    /* JADX INFO: renamed from: I7.i$b */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5505a;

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
            f5505a = iArr;
        }
    }

    /* JADX INFO: renamed from: I7.i$c */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class c extends Lambda implements InterfaceC10177a<KotlinType4> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageManager f5507i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(StorageManager storageManager) {
            super(0);
            this.f5507i = storageManager;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke() {
            return findClassInModule.m6989c(JvmBuiltInsCustomizer2.this.m6446u().m6419a(), JvmBuiltInClassDescriptorFactory.f5471d.m6411a(), new NotFoundClasses(this.f5507i, JvmBuiltInsCustomizer2.this.m6446u().m6419a())).mo6912r();
        }
    }

    /* JADX INFO: renamed from: I7.i$d */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class d extends PackageFragmentDescriptorImpl {
        public d(ModuleDescriptor moduleDescriptor, FqName fqName) {
            super(moduleDescriptor, fqName);
        }

        @Override // p098J7.PackageFragmentDescriptor
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public MemberScope3.b mo6451p() {
            return MemberScope3.b.f40053b;
        }
    }

    /* JADX INFO: renamed from: I7.i$e */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class e extends Lambda implements InterfaceC10177a<KotlinType2> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            KotlinType4 kotlinType4M3985i = JvmBuiltInsCustomizer2.this.f5497a.mo1431o().m3985i();
            Intrinsics3.m34266f(kotlinType4M3985i, "getAnyType(...)");
            return kotlinType4M3985i;
        }
    }

    /* JADX INFO: renamed from: I7.i$f */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class f extends Lambda implements Function1<Tuples<? extends String, ? extends String>, Annotations3> {
        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Annotations3 invoke(Tuples<String, String> tuples) {
            Intrinsics3.m34267g(tuples, "<name for destructuring parameter 0>");
            String strM27664a = tuples.m27664a();
            String strM27665b = tuples.m27665b();
            return Annotations3.f6132a.m7217a(CollectionsJVM.m28616e(annotationUtil.m7212a(JvmBuiltInsCustomizer2.this.f5497a.mo1431o(), CoreConstants.SINGLE_QUOTE_CHAR + strM27664a + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + strM27665b + "()' stdlib extension instead", strM27665b + "()", "HIDDEN", false)));
        }
    }

    /* JADX INFO: renamed from: I7.i$g */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class g extends Lambda implements InterfaceC10177a<ClassDescriptor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LazyJavaClassDescriptor f5510e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ClassDescriptor f5511i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(LazyJavaClassDescriptor lazyJavaClassDescriptor, ClassDescriptor classDescriptor) {
            super(0);
            this.f5510e = lazyJavaClassDescriptor;
            this.f5511i = classDescriptor;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke() {
            LazyJavaClassDescriptor lazyJavaClassDescriptor = this.f5510e;
            JavaResolverCache EMPTY = JavaResolverCache.f10143a;
            Intrinsics3.m34266f(EMPTY, "EMPTY");
            return lazyJavaClassDescriptor.m13163K0(EMPTY, this.f5511i);
        }
    }

    /* JADX INFO: renamed from: I7.i$h */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class h extends Lambda implements Function1<MemberScope3, Collection<? extends SimpleFunctionDescriptor>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Name2 f5512e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Name2 name2) {
            super(1);
            this.f5512e = name2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(MemberScope3 it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo1454c(this.f5512e, LookupLocation3.FROM_BUILTINS);
        }
    }

    /* JADX INFO: renamed from: I7.i$i */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class i extends DFS.b<ClassDescriptor, a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f5513a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Ref4<a> f5514b;

        public i(String str, Ref4<a> ref4) {
            this.f5513a = str;
            this.f5514b = ref4;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [I7.i$a, T] */
        /* JADX WARN: Type inference failed for: r0v5, types: [I7.i$a, T] */
        /* JADX WARN: Type inference failed for: r0v6, types: [I7.i$a, T] */
        /* JADX WARN: Type inference failed for: r0v7, types: [I7.i$a, T] */
        @Override // p109K8.DFS.b, p109K8.DFS.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo6457c(ClassDescriptor javaClassDescriptor) {
            Intrinsics3.m34267g(javaClassDescriptor, "javaClassDescriptor");
            String strM15867a = methodSignatureBuildingUtils.m15867a(SignatureBuildingComponents.f14322a, javaClassDescriptor, this.f5513a);
            JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f5520a;
            if (jvmBuiltInsSignatures.m6470f().contains(strM15867a)) {
                this.f5514b.f36707e = a.HIDDEN;
            } else if (jvmBuiltInsSignatures.m6473i().contains(strM15867a)) {
                this.f5514b.f36707e = a.VISIBLE;
            } else if (jvmBuiltInsSignatures.m6467c().contains(strM15867a)) {
                this.f5514b.f36707e = a.DEPRECATED_LIST_METHODS;
            } else if (jvmBuiltInsSignatures.m6468d().contains(strM15867a)) {
                this.f5514b.f36707e = a.DROP;
            }
            return this.f5514b.f36707e == null;
        }

        @Override // p109K8.DFS.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a mo6456a() {
            a aVar = this.f5514b.f36707e;
            return aVar == null ? a.NOT_CONSIDERED : aVar;
        }
    }

    /* JADX INFO: renamed from: I7.i$j */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class j extends Lambda implements Function1<CallableMemberDescriptor, Boolean> {
        public j() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0021  */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            boolean z9;
            if (callableMemberDescriptor.mo1446j() == CallableMemberDescriptor.a.DECLARATION) {
                JavaToKotlinClassMapper javaToKotlinClassMapper = JvmBuiltInsCustomizer2.this.f5498b;
                DeclarationDescriptor declarationDescriptorMo1427b = callableMemberDescriptor.mo1427b();
                Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                if (javaToKotlinClassMapper.m6400c((ClassDescriptor) declarationDescriptorMo1427b)) {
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

    /* JADX INFO: renamed from: I7.i$k */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class k extends Lambda implements InterfaceC10177a<Annotations3> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Annotations3 invoke() {
            return Annotations3.f6132a.m7217a(CollectionsJVM.m28616e(annotationUtil.m7213b(JvmBuiltInsCustomizer2.this.f5497a.mo1431o(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null)));
        }
    }

    public JvmBuiltInsCustomizer2(ModuleDescriptor moduleDescriptor, StorageManager storageManager, InterfaceC10177a<JvmBuiltIns.b> settingsComputation) {
        Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(settingsComputation, "settingsComputation");
        this.f5497a = moduleDescriptor;
        this.f5498b = JavaToKotlinClassMapper.f5470a;
        this.f5499c = storageManager.mo40849f(settingsComputation);
        this.f5500d = m6439l(storageManager);
        this.f5501e = storageManager.mo40849f(new c(storageManager));
        this.f5502f = storageManager.mo40847d();
        this.f5503g = storageManager.mo40849f(new k());
        this.f5504h = storageManager.mo40851h(new f());
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m6430o(ConstructorDescriptor constructorDescriptor, TypeSubstitutor typeSubstitutor, ConstructorDescriptor constructorDescriptor2) {
        return OverridingUtil.m35250x(constructorDescriptor, constructorDescriptor2.mo1395c(typeSubstitutor)) == OverridingUtil.i.a.OVERRIDABLE;
    }

    /* JADX INFO: renamed from: s */
    public static final Iterable m6431s(JvmBuiltInsCustomizer2 this$0, ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(this$0, "this$0");
        Collection<KotlinType2> collectionMo288p = classDescriptor.mo4437h().mo288p();
        Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionMo288p.iterator();
        while (it.hasNext()) {
            ClassifierDescriptor classifierDescriptorMo290r = ((KotlinType2) it.next()).mo253J0().mo290r();
            ClassDescriptor classDescriptorM6443q = null;
            ClassifierDescriptor classifierDescriptorMo1426a = classifierDescriptorMo290r != null ? classifierDescriptorMo290r.mo1426a() : null;
            ClassDescriptor classDescriptor2 = classifierDescriptorMo1426a instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1426a : null;
            if (classDescriptor2 != null && (classDescriptorM6443q = this$0.m6443q(classDescriptor2)) == null) {
                classDescriptorM6443q = classDescriptor2;
            }
            if (classDescriptorM6443q != null) {
                arrayList.add(classDescriptorM6443q);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: w */
    public static final Iterable m6432w(CallableMemberDescriptor callableMemberDescriptor) {
        return callableMemberDescriptor.mo1426a().mo1441e();
    }

    @Override // p118L7.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: a */
    public Collection<KotlinType2> mo6433a(ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        FqNameUnsafe fqNameUnsafeM37640m = DescriptorUtils2.m37640m(classDescriptor);
        JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f5520a;
        if (!jvmBuiltInsSignatures.m6474j(fqNameUnsafeM37640m)) {
            return jvmBuiltInsSignatures.m6475k(fqNameUnsafeM37640m) ? CollectionsJVM.m28616e(this.f5500d) : Collections4.m28624m();
        }
        KotlinType4 kotlinType4M6441n = m6441n();
        Intrinsics3.m34266f(kotlinType4M6441n, "<get-cloneableType>(...)");
        return Collections4.m28627p(kotlinType4M6441n, this.f5500d);
    }

    @Override // p118L7.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: b */
    public Collection<SimpleFunctionDescriptor> mo6434b(Name2 name, ClassDescriptor classDescriptor) {
        Annotations3 annotations3Invoke;
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        if (Intrinsics3.m34262b(name, CloneableClassScope.f5446e.m6373a()) && (classDescriptor instanceof DeserializedClassDescriptor) && KotlinBuiltIns.m3937e0(classDescriptor)) {
            DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) classDescriptor;
            List<C7965i> listM26620I0 = deserializedClassDescriptor.m40474X0().m26620I0();
            Intrinsics3.m34266f(listM26620I0, "getFunctionList(...)");
            if (!(listM26620I0 instanceof Collection) || !listM26620I0.isEmpty()) {
                Iterator<T> it = listM26620I0.iterator();
                while (it.hasNext()) {
                    if (Intrinsics3.m34262b(NameResolverUtil.m39716b(deserializedClassDescriptor.m40473W0().m39681g(), ((C7965i) it.next()).m26898e0()), CloneableClassScope.f5446e.m6373a())) {
                        return Collections4.m28624m();
                    }
                }
            }
            return CollectionsJVM.m28616e(m6438k(deserializedClassDescriptor, (SimpleFunctionDescriptor) _Collections.m28178L0(m6441n().mo259p().mo1454c(name, LookupLocation3.FROM_BUILTINS))));
        }
        if (!m6446u().m6420b()) {
            return Collections4.m28624m();
        }
        Collection<SimpleFunctionDescriptor> collectionM6440m = m6440m(classDescriptor, new h(name));
        ArrayList arrayList = new ArrayList();
        for (SimpleFunctionDescriptor simpleFunctionDescriptor : collectionM6440m) {
            DeclarationDescriptor declarationDescriptorMo1427b = simpleFunctionDescriptor.mo1427b();
            Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            FunctionDescriptor functionDescriptorMo1395c = simpleFunctionDescriptor.mo1395c(mappingUtil.m6476a((ClassDescriptor) declarationDescriptorMo1427b, classDescriptor).m517c());
            Intrinsics3.m34265e(functionDescriptorMo1395c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo1401s = ((SimpleFunctionDescriptor) functionDescriptorMo1395c).mo1401s();
            aVarMo1401s.mo1412j(classDescriptor);
            aVarMo1401s.mo1406d(classDescriptor.mo6914F0());
            aVarMo1401s.mo1407e();
            int i10 = b.f5505a[m6444r(simpleFunctionDescriptor).ordinal()];
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = null;
            if (i10 != 1) {
                if (i10 == 2) {
                    Name2 name2 = simpleFunctionDescriptor.getName();
                    if (Intrinsics3.m34262b(name2, JvmBuiltInsCustomizer3.f5517a)) {
                        annotations3Invoke = this.f5504h.invoke(Tuples3.m27680a(simpleFunctionDescriptor.getName().m29900d(), "first"));
                    } else {
                        if (!Intrinsics3.m34262b(name2, JvmBuiltInsCustomizer3.f5518b)) {
                            throw new IllegalStateException(("Unexpected name: " + simpleFunctionDescriptor.getName()).toString());
                        }
                        annotations3Invoke = this.f5504h.invoke(Tuples3.m27680a(simpleFunctionDescriptor.getName().m29900d(), "last"));
                    }
                    aVarMo1401s.mo1416n(annotations3Invoke);
                } else if (i10 == 3) {
                    aVarMo1401s.mo1416n(m6445t());
                } else if (i10 != 4) {
                }
                FunctionDescriptor functionDescriptorBuild = aVarMo1401s.build();
                Intrinsics3.m34264d(functionDescriptorBuild);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild;
            } else if (!ModalityUtils.m6863a(classDescriptor)) {
                aVarMo1401s.mo1410h();
                FunctionDescriptor functionDescriptorBuild2 = aVarMo1401s.build();
                Intrinsics3.m34264d(functionDescriptorBuild2);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild2;
            }
            if (simpleFunctionDescriptor2 != null) {
                arrayList.add(simpleFunctionDescriptor2);
            }
        }
        return arrayList;
    }

    @Override // p118L7.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: c */
    public Collection<ClassConstructorDescriptor> mo6435c(ClassDescriptor classDescriptor) {
        ClassDescriptor classDescriptorM6397f;
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        if (classDescriptor.mo4438j() != ClassKind.CLASS || !m6446u().m6420b()) {
            return Collections4.m28624m();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM6443q = m6443q(classDescriptor);
        if (lazyJavaClassDescriptorM6443q != null && (classDescriptorM6397f = JavaToKotlinClassMapper.m6397f(this.f5498b, DescriptorUtils2.m37639l(lazyJavaClassDescriptorM6443q), JvmBuiltInsCustomizer.f5448h.m6376a(), null, 4, null)) != null) {
            TypeSubstitutor typeSubstitutorM517c = mappingUtil.m6476a(classDescriptorM6397f, lazyJavaClassDescriptorM6443q).m517c();
            List<ClassConstructorDescriptor> listMo4436g = lazyJavaClassDescriptorM6443q.mo4436g();
            ArrayList<ClassConstructorDescriptor> arrayList = new ArrayList();
            for (Object obj : listMo4436g) {
                ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) obj;
                if (classConstructorDescriptor.getVisibility().m6986d()) {
                    Collection<ClassConstructorDescriptor> collectionMo4436g = classDescriptorM6397f.mo4436g();
                    Intrinsics3.m34266f(collectionMo4436g, "getConstructors(...)");
                    if (!(collectionMo4436g instanceof Collection) || !collectionMo4436g.isEmpty()) {
                        Iterator<T> it = collectionMo4436g.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ClassConstructorDescriptor classConstructorDescriptor2 = (ClassConstructorDescriptor) it.next();
                                Intrinsics3.m34264d(classConstructorDescriptor2);
                                if (m6430o(classConstructorDescriptor2, typeSubstitutorM517c, classConstructorDescriptor)) {
                                }
                            }
                        }
                    }
                    if (!m6448x(classConstructorDescriptor, classDescriptor) && !KotlinBuiltIns.m3943k0(classConstructorDescriptor) && !JvmBuiltInsSignatures.f5520a.m6469e().contains(methodSignatureBuildingUtils.m15867a(SignatureBuildingComponents.f14322a, lazyJavaClassDescriptorM6443q, methodSignatureMapping4.m15870c(classConstructorDescriptor, false, false, 3, null)))) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            for (ClassConstructorDescriptor classConstructorDescriptor3 : arrayList) {
                FunctionDescriptor.a<? extends FunctionDescriptor> aVarMo1401s = classConstructorDescriptor3.mo1401s();
                aVarMo1401s.mo1412j(classDescriptor);
                aVarMo1401s.mo1421s(classDescriptor.mo6912r());
                aVarMo1401s.mo1407e();
                aVarMo1401s.mo1404b(typeSubstitutorM517c.m545j());
                if (!JvmBuiltInsSignatures.f5520a.m6472h().contains(methodSignatureBuildingUtils.m15867a(SignatureBuildingComponents.f14322a, lazyJavaClassDescriptorM6443q, methodSignatureMapping4.m15870c(classConstructorDescriptor3, false, false, 3, null)))) {
                    aVarMo1401s.mo1416n(m6445t());
                }
                FunctionDescriptor functionDescriptorBuild = aVarMo1401s.build();
                Intrinsics3.m34265e(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                arrayList2.add((ClassConstructorDescriptor) functionDescriptorBuild);
            }
            return arrayList2;
        }
        return Collections4.m28624m();
    }

    @Override // p118L7.PlatformDependentDeclarationFilter
    /* JADX INFO: renamed from: d */
    public boolean mo6436d(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        LazyJavaClassDescriptor lazyJavaClassDescriptorM6443q = m6443q(classDescriptor);
        if (lazyJavaClassDescriptorM6443q == null || !functionDescriptor.getAnnotations().mo7215E0(PlatformDependentDeclarationFilter2.m7726a())) {
            return true;
        }
        if (!m6446u().m6420b()) {
            return false;
        }
        String strM15870c = methodSignatureMapping4.m15870c(functionDescriptor, false, false, 3, null);
        LazyJavaClassMemberScope lazyJavaClassMemberScopeMo6917x0 = lazyJavaClassDescriptorM6443q.mo6917x0();
        Name2 name = functionDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        Collection<SimpleFunctionDescriptor> collectionMo1454c = lazyJavaClassMemberScopeMo6917x0.mo1454c(name, LookupLocation3.FROM_BUILTINS);
        if (!(collectionMo1454c instanceof Collection) || !collectionMo1454c.isEmpty()) {
            Iterator<T> it = collectionMo1454c.iterator();
            while (it.hasNext()) {
                if (Intrinsics3.m34262b(methodSignatureMapping4.m15870c((SimpleFunctionDescriptor) it.next(), false, false, 3, null), strM15870c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final SimpleFunctionDescriptor m6438k(DeserializedClassDescriptor deserializedClassDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor) {
        FunctionDescriptor.a<? extends SimpleFunctionDescriptor> aVarMo1401s = simpleFunctionDescriptor.mo1401s();
        aVarMo1401s.mo1412j(deserializedClassDescriptor);
        aVarMo1401s.mo1413k(DescriptorVisibilities.f5889e);
        aVarMo1401s.mo1421s(deserializedClassDescriptor.mo6912r());
        aVarMo1401s.mo1406d(deserializedClassDescriptor.mo6914F0());
        FunctionDescriptor functionDescriptorBuild = aVarMo1401s.build();
        Intrinsics3.m34264d(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    /* JADX INFO: renamed from: l */
    public final KotlinType2 m6439l(StorageManager storageManager) {
        ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new d(this.f5497a, new FqName("java.io")), Name2.m29897j("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, CollectionsJVM.m28616e(new SpecialTypes(storageManager, new e())), SourceElement.f5860a, false, storageManager);
        classDescriptorImpl.m8032H0(MemberScope3.b.f40053b, Sets2.m28321d(), null);
        KotlinType4 kotlinType4Mo6912r = classDescriptorImpl.mo6912r();
        Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
        return kotlinType4Mo6912r;
    }

    /* JADX INFO: renamed from: m */
    public final Collection<SimpleFunctionDescriptor> m6440m(ClassDescriptor classDescriptor, Function1<? super MemberScope3, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        LazyJavaClassDescriptor lazyJavaClassDescriptorM6443q = m6443q(classDescriptor);
        if (lazyJavaClassDescriptorM6443q == null) {
            return Collections4.m28624m();
        }
        Collection<ClassDescriptor> collectionM6403g = this.f5498b.m6403g(DescriptorUtils2.m37639l(lazyJavaClassDescriptorM6443q), JvmBuiltInsCustomizer.f5448h.m6376a());
        ClassDescriptor classDescriptor2 = (ClassDescriptor) _Collections.m28226x0(collectionM6403g);
        if (classDescriptor2 == null) {
            return Collections4.m28624m();
        }
        SmartSet.b bVar = SmartSet.f6169j;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionM6403g, 10));
        Iterator<T> it = collectionM6403g.iterator();
        while (it.hasNext()) {
            arrayList.add(DescriptorUtils2.m37639l((ClassDescriptor) it.next()));
        }
        SmartSet smartSetM7266b = bVar.m7266b(arrayList);
        boolean zM6400c = this.f5498b.m6400c(classDescriptor);
        MemberScope3 memberScope3Mo6917x0 = this.f5502f.mo40835a(DescriptorUtils2.m37639l(lazyJavaClassDescriptorM6443q), new g(lazyJavaClassDescriptorM6443q, classDescriptor2)).mo6917x0();
        Intrinsics3.m34266f(memberScope3Mo6917x0, "getUnsubstitutedMemberScope(...)");
        Collection<? extends SimpleFunctionDescriptor> collectionInvoke = function1.invoke(memberScope3Mo6917x0);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionInvoke) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (simpleFunctionDescriptor.mo1446j() == CallableMemberDescriptor.a.DECLARATION && simpleFunctionDescriptor.getVisibility().m6986d() && !KotlinBuiltIns.m3943k0(simpleFunctionDescriptor)) {
                Collection<? extends FunctionDescriptor> collectionMo1441e = simpleFunctionDescriptor.mo1441e();
                Intrinsics3.m34266f(collectionMo1441e, "getOverriddenDescriptors(...)");
                if (!(collectionMo1441e instanceof Collection) || !collectionMo1441e.isEmpty()) {
                    Iterator<T> it2 = collectionMo1441e.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            DeclarationDescriptor declarationDescriptorMo1427b = ((FunctionDescriptor) it2.next()).mo1427b();
                            Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
                            if (smartSetM7266b.contains(DescriptorUtils2.m37639l(declarationDescriptorMo1427b))) {
                            }
                        }
                    }
                }
                if (!m6447v(simpleFunctionDescriptor, zM6400c)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    public final KotlinType4 m6441n() {
        return (KotlinType4) storage7.m40888a(this.f5501e, this, f5496i[1]);
    }

    @Override // p118L7.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Set<Name2> mo6437e(ClassDescriptor classDescriptor) {
        LazyJavaClassMemberScope lazyJavaClassMemberScopeMo6917x0;
        Set<Name2> setMo1453b;
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        if (!m6446u().m6420b()) {
            return Sets2.m28321d();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM6443q = m6443q(classDescriptor);
        return (lazyJavaClassDescriptorM6443q == null || (lazyJavaClassMemberScopeMo6917x0 = lazyJavaClassDescriptorM6443q.mo6917x0()) == null || (setMo1453b = lazyJavaClassMemberScopeMo6917x0.mo1453b()) == null) ? Sets2.m28321d() : setMo1453b;
    }

    /* JADX INFO: renamed from: q */
    public final LazyJavaClassDescriptor m6443q(ClassDescriptor classDescriptor) {
        ClassId classIdM6390n;
        FqName fqNameM29854b;
        if (KotlinBuiltIns.m3929a0(classDescriptor) || !KotlinBuiltIns.m3922B0(classDescriptor)) {
            return null;
        }
        FqNameUnsafe fqNameUnsafeM37640m = DescriptorUtils2.m37640m(classDescriptor);
        if (!fqNameUnsafeM37640m.m29880f() || (classIdM6390n = JavaToKotlinClassMap.f5450a.m6390n(fqNameUnsafeM37640m)) == null || (fqNameM29854b = classIdM6390n.m29854b()) == null) {
            return null;
        }
        ClassDescriptor classDescriptorM6962d = descriptorUtil.m6962d(m6446u().m6419a(), fqNameM29854b, LookupLocation3.FROM_BUILTINS);
        if (classDescriptorM6962d instanceof LazyJavaClassDescriptor) {
            return (LazyJavaClassDescriptor) classDescriptorM6962d;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final a m6444r(FunctionDescriptor functionDescriptor) {
        DeclarationDescriptor declarationDescriptorMo1427b = functionDescriptor.mo1427b();
        Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Object objM7236b = DFS.m7236b(CollectionsJVM.m28616e((ClassDescriptor) declarationDescriptorMo1427b), new C0917h(this), new i(methodSignatureMapping4.m15870c(functionDescriptor, false, false, 3, null), new Ref4()));
        Intrinsics3.m34266f(objM7236b, "dfs(...)");
        return (a) objM7236b;
    }

    /* JADX INFO: renamed from: t */
    public final Annotations3 m6445t() {
        return (Annotations3) storage7.m40888a(this.f5503g, this, f5496i[2]);
    }

    /* JADX INFO: renamed from: u */
    public final JvmBuiltIns.b m6446u() {
        return (JvmBuiltIns.b) storage7.m40888a(this.f5499c, this, f5496i[0]);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m6447v(SimpleFunctionDescriptor simpleFunctionDescriptor, boolean z9) {
        DeclarationDescriptor declarationDescriptorMo1427b = simpleFunctionDescriptor.mo1427b();
        Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strM15870c = methodSignatureMapping4.m15870c(simpleFunctionDescriptor, false, false, 3, null);
        if (z9 ^ JvmBuiltInsSignatures.f5520a.m6471g().contains(methodSignatureBuildingUtils.m15867a(SignatureBuildingComponents.f14322a, (ClassDescriptor) declarationDescriptorMo1427b, strM15870c))) {
            return true;
        }
        Boolean boolM7239e = DFS.m7239e(CollectionsJVM.m28616e(simpleFunctionDescriptor), C0916g.f5494a, new j());
        Intrinsics3.m34266f(boolM7239e, "ifAny(...)");
        return boolM7239e.booleanValue();
    }

    /* JADX INFO: renamed from: x */
    public final boolean m6448x(ConstructorDescriptor constructorDescriptor, ClassDescriptor classDescriptor) {
        if (constructorDescriptor.mo1444i().size() == 1) {
            List<ValueParameterDescriptor> listMo1444i = constructorDescriptor.mo1444i();
            Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
            ClassifierDescriptor classifierDescriptorMo290r = ((ValueParameterDescriptor) _Collections.m28179M0(listMo1444i)).getType().mo253J0().mo290r();
            if (Intrinsics3.m34262b(classifierDescriptorMo290r != null ? DescriptorUtils2.m37640m(classifierDescriptorMo290r) : null, DescriptorUtils2.m37640m(classDescriptor))) {
                return true;
            }
        }
        return false;
    }
}
