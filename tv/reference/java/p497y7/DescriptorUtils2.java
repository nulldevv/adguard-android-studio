package p497y7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p017B7.MemberScope3;
import p079I6.KDeclarationContainer;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p089J7.KotlinTypeRefiner;
import p089J7.KotlinTypeRefiner2;
import p089J7.KotlinTypeRefiner3;
import p089J7.KotlinTypeRefiner4;
import p133O6.KotlinBuiltIns;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.ClassifierDescriptorWithTypeParameters;
import p160R6.DeclarationDescriptor;
import p160R6.InlineClassRepresentation;
import p160R6.ModuleDescriptor;
import p160R6.MultiFieldValueClassRepresentation;
import p160R6.PackageFragmentDescriptor;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.ValueClassRepresentation;
import p160R6.ValueParameterDescriptor;
import p169S6.AnnotationDescriptor;
import p170S7.DFS;
import p188U7.C1583n;
import p188U7.Sequence2;
import p188U7._Sequences;
import p232Z6.LookupLocation2;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p457u7.DescriptorUtils;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y7.c, reason: use source file name */
/* JADX INFO: compiled from: DescriptorUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorUtils2 {

    /* JADX INFO: renamed from: a */
    public static final Name2 f21864a;

    /* JADX INFO: renamed from: y7.c$a */
    /* JADX INFO: compiled from: DescriptorUtils.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<ValueParameterDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f21865e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        public final String getName() {
            return "declaresDefaultValue";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(ValueParameterDescriptor.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "declaresDefaultValue()Z";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ValueParameterDescriptor p9) {
            Intrinsics.m19859f(p9, "p0");
            return Boolean.valueOf(p9.mo5816q0());
        }
    }

    /* JADX INFO: renamed from: y7.c$b */
    /* JADX INFO: compiled from: DescriptorUtils.kt */
    public static final class b extends DFS.b<CallableMemberDescriptor, CallableMemberDescriptor> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref3<CallableMemberDescriptor> f21866a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1<CallableMemberDescriptor, Boolean> f21867b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Ref3<CallableMemberDescriptor> ref3, Function1<? super CallableMemberDescriptor, Boolean> function1) {
            this.f21866a = ref3;
            this.f21867b = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p170S7.DFS.b, p170S7.DFS.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo6167b(CallableMemberDescriptor current) {
            Intrinsics.m19859f(current, "current");
            if (this.f21866a.f16745e == null && this.f21867b.invoke(current).booleanValue()) {
                this.f21866a.f16745e = current;
            }
        }

        @Override // p170S7.DFS.b, p170S7.DFS.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean mo5607c(CallableMemberDescriptor current) {
            Intrinsics.m19859f(current, "current");
            return this.f21866a.f16745e == null;
        }

        @Override // p170S7.DFS.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public CallableMemberDescriptor mo5606a() {
            return this.f21866a.f16745e;
        }
    }

    /* JADX INFO: renamed from: y7.c$c */
    /* JADX INFO: compiled from: DescriptorUtils.kt */
    public static final class c extends Lambda implements Function1<DeclarationDescriptor, DeclarationDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final c f21868e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DeclarationDescriptor invoke(DeclarationDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return it.mo1806b();
        }
    }

    static {
        Name2 name2M23594j = Name2.m23594j("value");
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        f21864a = name2M23594j;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m26255c(ValueParameterDescriptor valueParameterDescriptor) {
        Intrinsics.m19859f(valueParameterDescriptor, "<this>");
        Boolean boolM6165e = DFS.m6165e(CollectionsJVM.m22317e(valueParameterDescriptor), C7594a.f21862a, a.f21865e);
        Intrinsics.m19858e(boolM6165e, "ifAny(...)");
        return boolM6165e.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final Iterable m26256d(ValueParameterDescriptor valueParameterDescriptor) {
        Collection<ValueParameterDescriptor> collectionMo3434e = valueParameterDescriptor.mo3434e();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo3434e, 10));
        Iterator<T> it = collectionMo3434e.iterator();
        while (it.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it.next()).mo3423a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final CallableMemberDescriptor m26257e(CallableMemberDescriptor callableMemberDescriptor, boolean z9, Function1<? super CallableMemberDescriptor, Boolean> predicate) {
        Intrinsics.m19859f(callableMemberDescriptor, "<this>");
        Intrinsics.m19859f(predicate, "predicate");
        return (CallableMemberDescriptor) DFS.m6162b(CollectionsJVM.m22317e(callableMemberDescriptor), new C7595b(z9), new b(new Ref3(), predicate));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ CallableMemberDescriptor m26258f(CallableMemberDescriptor callableMemberDescriptor, boolean z9, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        return m26257e(callableMemberDescriptor, z9, function1);
    }

    /* JADX INFO: renamed from: g */
    public static final Iterable m26259g(boolean z9, CallableMemberDescriptor callableMemberDescriptor) {
        if (z9) {
            callableMemberDescriptor = callableMemberDescriptor != null ? callableMemberDescriptor.mo3423a() : null;
        }
        Collection<? extends CallableMemberDescriptor> collectionMo3434e = callableMemberDescriptor != null ? callableMemberDescriptor.mo3434e() : null;
        return collectionMo3434e == null ? Collections5.m22325m() : collectionMo3434e;
    }

    /* JADX INFO: renamed from: h */
    public static final FqName m26260h(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        FqNameUnsafe fqNameUnsafeM26265m = m26265m(declarationDescriptor);
        if (!fqNameUnsafeM26265m.m23577f()) {
            fqNameUnsafeM26265m = null;
        }
        if (fqNameUnsafeM26265m != null) {
            return fqNameUnsafeM26265m.m23583l();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final ClassDescriptor m26261i(AnnotationDescriptor annotationDescriptor) {
        Intrinsics.m19859f(annotationDescriptor, "<this>");
        ClassifierDescriptor classifierDescriptorMo1837q = annotationDescriptor.getType().mo2485J0().mo1837q();
        if (classifierDescriptorMo1837q instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo1837q;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinBuiltIns m26262j(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        return m26268p(declarationDescriptor).mo3424n();
    }

    /* JADX INFO: renamed from: k */
    public static final ClassId m26263k(ClassifierDescriptor classifierDescriptor) {
        DeclarationDescriptor declarationDescriptorMo1806b;
        ClassId classIdM26263k;
        if (classifierDescriptor == null || (declarationDescriptorMo1806b = classifierDescriptor.mo1806b()) == null) {
            return null;
        }
        if (declarationDescriptorMo1806b instanceof PackageFragmentDescriptor) {
            return new ClassId(((PackageFragmentDescriptor) declarationDescriptorMo1806b).mo5767d(), classifierDescriptor.getName());
        }
        if (!(declarationDescriptorMo1806b instanceof ClassifierDescriptorWithTypeParameters) || (classIdM26263k = m26263k((ClassifierDescriptor) declarationDescriptorMo1806b)) == null) {
            return null;
        }
        return classIdM26263k.m23553d(classifierDescriptor.getName());
    }

    /* JADX INFO: renamed from: l */
    public static final FqName m26264l(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        FqName fqNameM25319n = DescriptorUtils.m25319n(declarationDescriptor);
        Intrinsics.m19858e(fqNameM25319n, "getFqNameSafe(...)");
        return fqNameM25319n;
    }

    /* JADX INFO: renamed from: m */
    public static final FqNameUnsafe m26265m(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        FqNameUnsafe fqNameUnsafeM25318m = DescriptorUtils.m25318m(declarationDescriptor);
        Intrinsics.m19858e(fqNameUnsafeM25318m, "getFqName(...)");
        return fqNameUnsafeM25318m;
    }

    /* JADX INFO: renamed from: n */
    public static final InlineClassRepresentation<KotlinType4> m26266n(ClassDescriptor classDescriptor) {
        ValueClassRepresentation<KotlinType4> valueClassRepresentationMo1818x0 = classDescriptor != null ? classDescriptor.mo1818x0() : null;
        if (valueClassRepresentationMo1818x0 instanceof InlineClassRepresentation) {
            return (InlineClassRepresentation) valueClassRepresentationMo1818x0;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final KotlinTypeRefiner m26267o(ModuleDescriptor moduleDescriptor) {
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        KotlinTypeRefiner3 kotlinTypeRefiner3 = (KotlinTypeRefiner3) moduleDescriptor.mo3428w(KotlinTypeRefiner2.m3058a());
        KotlinTypeRefiner4 kotlinTypeRefiner4 = kotlinTypeRefiner3 != null ? (KotlinTypeRefiner4) kotlinTypeRefiner3.m3083a() : null;
        return kotlinTypeRefiner4 instanceof KotlinTypeRefiner4.a ? ((KotlinTypeRefiner4.a) kotlinTypeRefiner4).m3169b() : KotlinTypeRefiner.a.f2460a;
    }

    /* JADX INFO: renamed from: p */
    public static final ModuleDescriptor m26268p(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        ModuleDescriptor moduleDescriptorM25312g = DescriptorUtils.m25312g(declarationDescriptor);
        Intrinsics.m19858e(moduleDescriptorM25312g, "getContainingModule(...)");
        return moduleDescriptorM25312g;
    }

    /* JADX INFO: renamed from: q */
    public static final MultiFieldValueClassRepresentation<KotlinType4> m26269q(ClassDescriptor classDescriptor) {
        ValueClassRepresentation<KotlinType4> valueClassRepresentationMo1818x0 = classDescriptor != null ? classDescriptor.mo1818x0() : null;
        if (valueClassRepresentationMo1818x0 instanceof MultiFieldValueClassRepresentation) {
            return (MultiFieldValueClassRepresentation) valueClassRepresentationMo1818x0;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static final Sequence2<DeclarationDescriptor> m26270r(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        return _Sequences.m6916n(m26271s(declarationDescriptor), 1);
    }

    /* JADX INFO: renamed from: s */
    public static final Sequence2<DeclarationDescriptor> m26271s(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        return C1583n.m6903i(declarationDescriptor, c.f21868e);
    }

    /* JADX INFO: renamed from: t */
    public static final CallableMemberDescriptor m26272t(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m19859f(callableMemberDescriptor, "<this>");
        if (!(callableMemberDescriptor instanceof PropertyAccessorDescriptor)) {
            return callableMemberDescriptor;
        }
        PropertyDescriptor2 propertyDescriptor2Mo5781z0 = ((PropertyAccessorDescriptor) callableMemberDescriptor).mo5781z0();
        Intrinsics.m19858e(propertyDescriptor2Mo5781z0, "getCorrespondingProperty(...)");
        return propertyDescriptor2Mo5781z0;
    }

    /* JADX INFO: renamed from: u */
    public static final ClassDescriptor m26273u(ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(classDescriptor, "<this>");
        for (KotlinType2 kotlinType2 : classDescriptor.mo1936r().mo2485J0().mo2520o()) {
            if (!KotlinBuiltIns.m4872b0(kotlinType2)) {
                ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
                if (DescriptorUtils.m25328w(classifierDescriptorMo1837q)) {
                    Intrinsics.m19857d(classifierDescriptorMo1837q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (ClassDescriptor) classifierDescriptorMo1837q;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m26274v(ModuleDescriptor moduleDescriptor) {
        KotlinTypeRefiner4 kotlinTypeRefiner4;
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        KotlinTypeRefiner3 kotlinTypeRefiner3 = (KotlinTypeRefiner3) moduleDescriptor.mo3428w(KotlinTypeRefiner2.m3058a());
        return (kotlinTypeRefiner3 == null || (kotlinTypeRefiner4 = (KotlinTypeRefiner4) kotlinTypeRefiner3.m3083a()) == null || !kotlinTypeRefiner4.m3168a()) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public static final ClassDescriptor m26275w(ModuleDescriptor moduleDescriptor, FqName topLevelClassFqName, LookupLocation2 location) {
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        Intrinsics.m19859f(topLevelClassFqName, "topLevelClassFqName");
        Intrinsics.m19859f(location, "location");
        topLevelClassFqName.m23564d();
        FqName fqNameM23565e = topLevelClassFqName.m23565e();
        Intrinsics.m19858e(fqNameM23565e, "parent(...)");
        MemberScope3 memberScope3Mo5775o = moduleDescriptor.mo3427r0(fqNameM23565e).mo5775o();
        Name2 name2M23567g = topLevelClassFqName.m23567g();
        Intrinsics.m19858e(name2M23567g, "shortName(...)");
        ClassifierDescriptor classifierDescriptorMo386e = memberScope3Mo5775o.mo386e(name2M23567g, location);
        if (classifierDescriptorMo386e instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo386e;
        }
        return null;
    }
}
