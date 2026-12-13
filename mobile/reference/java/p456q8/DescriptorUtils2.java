package p456q8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p008A7.KDeclarationContainer;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p019B8.KotlinTypeRefiner;
import p019B8.KotlinTypeRefiner2;
import p019B8.KotlinTypeRefiner3;
import p019B8.KotlinTypeRefiner4;
import p068G7.KotlinBuiltIns;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.ClassifierDescriptorWithTypeParameters;
import p098J7.DeclarationDescriptor;
import p098J7.InlineClassRepresentation;
import p098J7.ModuleDescriptor;
import p098J7.MultiFieldValueClassRepresentation;
import p098J7.PackageFragmentDescriptor;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.ValueClassRepresentation;
import p098J7.ValueParameterDescriptor;
import p108K7.AnnotationDescriptor;
import p109K8.DFS;
import p129M8.C1287n;
import p129M8.Sequence2;
import p129M8._Sequences;
import p178R7.LookupLocation2;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p412m8.DescriptorUtils;
import p489t8.MemberScope3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q8.c, reason: use source file name */
/* JADX INFO: compiled from: DescriptorUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorUtils2 {

    /* JADX INFO: renamed from: a */
    public static final Name2 f39473a;

    /* JADX INFO: renamed from: q8.c$a */
    /* JADX INFO: compiled from: DescriptorUtils.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<ValueParameterDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f39474e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ValueParameterDescriptor p10) {
            Intrinsics3.m34267g(p10, "p0");
            return Boolean.valueOf(p10.mo6937m0());
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        public final String getName() {
            return "declaresDefaultValue";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(ValueParameterDescriptor.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "declaresDefaultValue()Z";
        }
    }

    /* JADX INFO: renamed from: q8.c$b */
    /* JADX INFO: compiled from: DescriptorUtils.kt */
    public static final class b extends DFS.b<CallableMemberDescriptor, CallableMemberDescriptor> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref4<CallableMemberDescriptor> f39475a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1<CallableMemberDescriptor, Boolean> f39476b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Ref4<CallableMemberDescriptor> ref4, Function1<? super CallableMemberDescriptor, Boolean> function1) {
            this.f39475a = ref4;
            this.f39476b = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p109K8.DFS.b, p109K8.DFS.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo7241b(CallableMemberDescriptor current) {
            Intrinsics3.m34267g(current, "current");
            if (this.f39475a.f36707e == null && this.f39476b.invoke(current).booleanValue()) {
                this.f39475a.f36707e = current;
            }
        }

        @Override // p109K8.DFS.b, p109K8.DFS.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean mo6457c(CallableMemberDescriptor current) {
            Intrinsics3.m34267g(current, "current");
            return this.f39475a.f36707e == null;
        }

        @Override // p109K8.DFS.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public CallableMemberDescriptor mo6456a() {
            return this.f39475a.f36707e;
        }
    }

    /* JADX INFO: renamed from: q8.c$c */
    /* JADX INFO: compiled from: DescriptorUtils.kt */
    public static final class c extends Lambda implements Function1<DeclarationDescriptor, DeclarationDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final c f39477e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DeclarationDescriptor invoke(DeclarationDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo1427b();
        }
    }

    static {
        Name2 name2M29897j = Name2.m29897j("value");
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        f39473a = name2M29897j;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m37630c(ValueParameterDescriptor valueParameterDescriptor) {
        Intrinsics3.m34267g(valueParameterDescriptor, "<this>");
        Boolean boolM7239e = DFS.m7239e(CollectionsJVM.m28616e(valueParameterDescriptor), C10027a.f39471a, a.f39474e);
        Intrinsics3.m34266f(boolM7239e, "ifAny(...)");
        return boolM7239e.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final Iterable m37631d(ValueParameterDescriptor valueParameterDescriptor) {
        Collection<ValueParameterDescriptor> collectionMo1441e = valueParameterDescriptor.mo1441e();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo1441e, 10));
        Iterator<T> it = collectionMo1441e.iterator();
        while (it.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it.next()).mo1426a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final CallableMemberDescriptor m37632e(CallableMemberDescriptor callableMemberDescriptor, boolean z9, Function1<? super CallableMemberDescriptor, Boolean> predicate) {
        Intrinsics3.m34267g(callableMemberDescriptor, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        return (CallableMemberDescriptor) DFS.m7236b(CollectionsJVM.m28616e(callableMemberDescriptor), new C10028b(z9), new b(new Ref4(), predicate));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ CallableMemberDescriptor m37633f(CallableMemberDescriptor callableMemberDescriptor, boolean z9, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        return m37632e(callableMemberDescriptor, z9, function1);
    }

    /* JADX INFO: renamed from: g */
    public static final Iterable m37634g(boolean z9, CallableMemberDescriptor callableMemberDescriptor) {
        if (z9) {
            callableMemberDescriptor = callableMemberDescriptor != null ? callableMemberDescriptor.mo1426a() : null;
        }
        Collection<? extends CallableMemberDescriptor> collectionMo1441e = callableMemberDescriptor != null ? callableMemberDescriptor.mo1441e() : null;
        return collectionMo1441e == null ? Collections4.m28624m() : collectionMo1441e;
    }

    /* JADX INFO: renamed from: h */
    public static final FqName m37635h(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        FqNameUnsafe fqNameUnsafeM37640m = m37640m(declarationDescriptor);
        if (!fqNameUnsafeM37640m.m29880f()) {
            fqNameUnsafeM37640m = null;
        }
        if (fqNameUnsafeM37640m != null) {
            return fqNameUnsafeM37640m.m29886l();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final ClassDescriptor m37636i(AnnotationDescriptor annotationDescriptor) {
        Intrinsics3.m34267g(annotationDescriptor, "<this>");
        ClassifierDescriptor classifierDescriptorMo290r = annotationDescriptor.getType().mo253J0().mo290r();
        if (classifierDescriptorMo290r instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo290r;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinBuiltIns m37637j(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        return m37643p(declarationDescriptor).mo1431o();
    }

    /* JADX INFO: renamed from: k */
    public static final ClassId m37638k(ClassifierDescriptor classifierDescriptor) {
        DeclarationDescriptor declarationDescriptorMo1427b;
        ClassId classIdM37638k;
        if (classifierDescriptor == null || (declarationDescriptorMo1427b = classifierDescriptor.mo1427b()) == null) {
            return null;
        }
        if (declarationDescriptorMo1427b instanceof PackageFragmentDescriptor) {
            return new ClassId(((PackageFragmentDescriptor) declarationDescriptorMo1427b).mo6879d(), classifierDescriptor.getName());
        }
        if (!(declarationDescriptorMo1427b instanceof ClassifierDescriptorWithTypeParameters) || (classIdM37638k = m37638k((ClassifierDescriptor) declarationDescriptorMo1427b)) == null) {
            return null;
        }
        return classIdM37638k.m29856d(classifierDescriptor.getName());
    }

    /* JADX INFO: renamed from: l */
    public static final FqName m37639l(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        FqName fqNameM35192n = DescriptorUtils.m35192n(declarationDescriptor);
        Intrinsics3.m34266f(fqNameM35192n, "getFqNameSafe(...)");
        return fqNameM35192n;
    }

    /* JADX INFO: renamed from: m */
    public static final FqNameUnsafe m37640m(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        FqNameUnsafe fqNameUnsafeM35191m = DescriptorUtils.m35191m(declarationDescriptor);
        Intrinsics3.m34266f(fqNameUnsafeM35191m, "getFqName(...)");
        return fqNameUnsafeM35191m;
    }

    /* JADX INFO: renamed from: n */
    public static final InlineClassRepresentation<KotlinType4> m37641n(ClassDescriptor classDescriptor) {
        ValueClassRepresentation<KotlinType4> valueClassRepresentationMo4441t0 = classDescriptor != null ? classDescriptor.mo4441t0() : null;
        if (valueClassRepresentationMo4441t0 instanceof InlineClassRepresentation) {
            return (InlineClassRepresentation) valueClassRepresentationMo4441t0;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final KotlinTypeRefiner m37642o(ModuleDescriptor moduleDescriptor) {
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        KotlinTypeRefiner3 kotlinTypeRefiner3 = (KotlinTypeRefiner3) moduleDescriptor.mo1424A(KotlinTypeRefiner2.m872a());
        KotlinTypeRefiner4 kotlinTypeRefiner4 = kotlinTypeRefiner3 != null ? (KotlinTypeRefiner4) kotlinTypeRefiner3.m897a() : null;
        return kotlinTypeRefiner4 instanceof KotlinTypeRefiner4.a ? ((KotlinTypeRefiner4.a) kotlinTypeRefiner4).m983b() : KotlinTypeRefiner.a.f562a;
    }

    /* JADX INFO: renamed from: p */
    public static final ModuleDescriptor m37643p(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        ModuleDescriptor moduleDescriptorM35185g = DescriptorUtils.m35185g(declarationDescriptor);
        Intrinsics3.m34266f(moduleDescriptorM35185g, "getContainingModule(...)");
        return moduleDescriptorM35185g;
    }

    /* JADX INFO: renamed from: q */
    public static final MultiFieldValueClassRepresentation<KotlinType4> m37644q(ClassDescriptor classDescriptor) {
        ValueClassRepresentation<KotlinType4> valueClassRepresentationMo4441t0 = classDescriptor != null ? classDescriptor.mo4441t0() : null;
        if (valueClassRepresentationMo4441t0 instanceof MultiFieldValueClassRepresentation) {
            return (MultiFieldValueClassRepresentation) valueClassRepresentationMo4441t0;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static final Sequence2<DeclarationDescriptor> m37645r(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        return _Sequences.m8228n(m37646s(declarationDescriptor), 1);
    }

    /* JADX INFO: renamed from: s */
    public static final Sequence2<DeclarationDescriptor> m37646s(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        return C1287n.m8213h(declarationDescriptor, c.f39477e);
    }

    /* JADX INFO: renamed from: t */
    public static final CallableMemberDescriptor m37647t(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics3.m34267g(callableMemberDescriptor, "<this>");
        if (!(callableMemberDescriptor instanceof PropertyAccessorDescriptor)) {
            return callableMemberDescriptor;
        }
        PropertyDescriptor2 propertyDescriptor2Mo6897v0 = ((PropertyAccessorDescriptor) callableMemberDescriptor).mo6897v0();
        Intrinsics3.m34266f(propertyDescriptor2Mo6897v0, "getCorrespondingProperty(...)");
        return propertyDescriptor2Mo6897v0;
    }

    /* JADX INFO: renamed from: u */
    public static final ClassDescriptor m37648u(ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "<this>");
        for (KotlinType2 kotlinType2 : classDescriptor.mo6912r().mo253J0().mo288p()) {
            if (!KotlinBuiltIns.m3931b0(kotlinType2)) {
                ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
                if (DescriptorUtils.m35201w(classifierDescriptorMo290r)) {
                    Intrinsics3.m34265e(classifierDescriptorMo290r, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (ClassDescriptor) classifierDescriptorMo290r;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m37649v(ModuleDescriptor moduleDescriptor) {
        KotlinTypeRefiner4 kotlinTypeRefiner4;
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        KotlinTypeRefiner3 kotlinTypeRefiner3 = (KotlinTypeRefiner3) moduleDescriptor.mo1424A(KotlinTypeRefiner2.m872a());
        return (kotlinTypeRefiner3 == null || (kotlinTypeRefiner4 = (KotlinTypeRefiner4) kotlinTypeRefiner3.m897a()) == null || !kotlinTypeRefiner4.m982a()) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public static final ClassDescriptor m37650w(ModuleDescriptor moduleDescriptor, FqName topLevelClassFqName, LookupLocation2 location) {
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        Intrinsics3.m34267g(topLevelClassFqName, "topLevelClassFqName");
        Intrinsics3.m34267g(location, "location");
        topLevelClassFqName.m29867d();
        FqName fqNameM29868e = topLevelClassFqName.m29868e();
        Intrinsics3.m34266f(fqNameM29868e, "parent(...)");
        MemberScope3 memberScope3Mo6892p = moduleDescriptor.mo1430n0(fqNameM29868e).mo6892p();
        Name2 name2M29870g = topLevelClassFqName.m29870g();
        Intrinsics3.m34266f(name2M29870g, "shortName(...)");
        ClassifierDescriptor classifierDescriptorMo1456e = memberScope3Mo6892p.mo1456e(name2M29870g, location);
        if (classifierDescriptorMo1456e instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo1456e;
        }
        return null;
    }
}
