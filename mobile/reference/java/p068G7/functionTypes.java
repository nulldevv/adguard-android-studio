package p068G7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes3;
import p009A8.TypeProjection;
import p059F8.TypeUtils2;
import p078H7.FunctionTypeKind;
import p078H7.FunctionTypeKindExtractor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p108K7.BuiltInAnnotationDescriptor;
import p109K8.collections;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p434o8.C9880m;
import p434o8.C9889v;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G7.g, reason: use source file name */
/* JADX INFO: compiled from: functionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class functionTypes {
    /* JADX INFO: renamed from: a */
    public static final int m3899a(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        AnnotationDescriptor annotationDescriptorMo7216f = kotlinType2.getAnnotations().mo7216f(StandardNames.a.f2760D);
        if (annotationDescriptorMo7216f == null) {
            return 0;
        }
        AbstractC9874g abstractC9874g = (AbstractC9874g) Maps2.m28279i(annotationDescriptorMo7216f.mo7208a(), StandardNames.f2742o);
        Intrinsics3.m34265e(abstractC9874g, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((C9880m) abstractC9874g).mo36799b().intValue();
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType4 m3900b(KotlinBuiltIns builtIns, Annotations3 annotations, KotlinType2 kotlinType2, List<? extends KotlinType2> contextReceiverTypes, List<? extends KotlinType2> parameterTypes, List<Name2> list, KotlinType2 returnType, boolean z9) {
        Intrinsics3.m34267g(builtIns, "builtIns");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics3.m34267g(parameterTypes, "parameterTypes");
        Intrinsics3.m34267g(returnType, "returnType");
        List<TypeProjection> listM3905g = m3905g(kotlinType2, contextReceiverTypes, parameterTypes, list, returnType, builtIns);
        ClassDescriptor classDescriptorM3904f = m3904f(builtIns, parameterTypes.size() + contextReceiverTypes.size() + (kotlinType2 == null ? 0 : 1), z9);
        if (kotlinType2 != null) {
            annotations = m3919u(annotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            annotations = m3918t(annotations, builtIns, contextReceiverTypes.size());
        }
        return KotlinTypeFactory.m301g(TypeAttributes3.m415b(annotations), classDescriptorM3904f, listM3905g);
    }

    /* JADX INFO: renamed from: d */
    public static final Name2 m3902d(KotlinType2 kotlinType2) {
        String strMo36799b;
        Intrinsics3.m34267g(kotlinType2, "<this>");
        AnnotationDescriptor annotationDescriptorMo7216f = kotlinType2.getAnnotations().mo7216f(StandardNames.a.f2762E);
        if (annotationDescriptorMo7216f == null) {
            return null;
        }
        Object objM28180N0 = _Collections.m28180N0(annotationDescriptorMo7216f.mo7208a().values());
        C9889v c9889v = objM28180N0 instanceof C9889v ? (C9889v) objM28180N0 : null;
        if (c9889v != null && (strMo36799b = c9889v.mo36799b()) != null) {
            if (!Name2.m29898l(strMo36799b)) {
                strMo36799b = null;
            }
            if (strMo36799b != null) {
                return Name2.m29897j(strMo36799b);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final List<KotlinType2> m3903e(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        m3914p(kotlinType2);
        int iM3899a = m3899a(kotlinType2);
        if (iM3899a == 0) {
            return Collections4.m28624m();
        }
        List<TypeProjection> listSubList = kotlinType2.mo251H0().subList(0, iM3899a);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            KotlinType2 type = ((TypeProjection) it.next()).getType();
            Intrinsics3.m34266f(type, "getType(...)");
            arrayList.add(type);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final ClassDescriptor m3904f(KotlinBuiltIns builtIns, int i10, boolean z9) {
        Intrinsics3.m34267g(builtIns, "builtIns");
        ClassDescriptor classDescriptorM3979X = z9 ? builtIns.m3979X(i10) : builtIns.m3960C(i10);
        Intrinsics3.m34264d(classDescriptorM3979X);
        return classDescriptorM3979X;
    }

    /* JADX INFO: renamed from: g */
    public static final List<TypeProjection> m3905g(KotlinType2 kotlinType2, List<? extends KotlinType2> contextReceiverTypes, List<? extends KotlinType2> parameterTypes, List<Name2> list, KotlinType2 returnType, KotlinBuiltIns builtIns) {
        Name2 name2;
        Intrinsics3.m34267g(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics3.m34267g(parameterTypes, "parameterTypes");
        Intrinsics3.m34267g(returnType, "returnType");
        Intrinsics3.m34267g(builtIns, "builtIns");
        int i10 = 0;
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (kotlinType2 != null ? 1 : 0) + 1);
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(contextReceiverTypes, 10));
        Iterator<T> it = contextReceiverTypes.iterator();
        while (it.hasNext()) {
            arrayList2.add(TypeUtils2.m3294a((KotlinType2) it.next()));
        }
        arrayList.addAll(arrayList2);
        collections.m7228a(arrayList, kotlinType2 != null ? TypeUtils2.m3294a(kotlinType2) : null);
        for (Object obj : parameterTypes) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            KotlinType2 kotlinType2M3317x = (KotlinType2) obj;
            if (list == null || (name2 = list.get(i10)) == null || name2.m29903k()) {
                name2 = null;
            }
            if (name2 != null) {
                FqName fqName = StandardNames.a.f2762E;
                Name2 name3 = StandardNames.f2738k;
                String strM29900d = name2.m29900d();
                Intrinsics3.m34266f(strM29900d, "asString(...)");
                kotlinType2M3317x = TypeUtils2.m3317x(kotlinType2M3317x, Annotations3.f6132a.m7217a(_Collections.m28173G0(kotlinType2M3317x.getAnnotations(), new BuiltInAnnotationDescriptor(builtIns, fqName, MapsJVM.m28275e(Tuples3.m27680a(name3, new C9889v(strM29900d))), false, 8, null))));
            }
            arrayList.add(TypeUtils2.m3294a(kotlinType2M3317x));
            i10 = i11;
        }
        arrayList.add(TypeUtils2.m3294a(returnType));
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static final FunctionTypeKind m3906h(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r != null) {
            return m3907i(classifierDescriptorMo290r);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final FunctionTypeKind m3907i(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        if ((declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.m3922B0(declarationDescriptor)) {
            return m3908j(DescriptorUtils2.m37640m(declarationDescriptor));
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final FunctionTypeKind m3908j(FqNameUnsafe fqNameUnsafe) {
        if (!fqNameUnsafe.m29880f() || fqNameUnsafe.m29879e()) {
            return null;
        }
        FunctionTypeKindExtractor functionTypeKindExtractorM4458a = FunctionTypeKindExtractor.f3273c.m4458a();
        FqName fqNameM29868e = fqNameUnsafe.m29886l().m29868e();
        Intrinsics3.m34266f(fqNameM29868e, "parent(...)");
        String strM29900d = fqNameUnsafe.m29883i().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        return functionTypeKindExtractorM4458a.m4455b(fqNameM29868e, strM29900d);
    }

    /* JADX INFO: renamed from: k */
    public static final KotlinType2 m3909k(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        m3914p(kotlinType2);
        if (!m3917s(kotlinType2)) {
            return null;
        }
        return kotlinType2.mo251H0().get(m3899a(kotlinType2)).getType();
    }

    /* JADX INFO: renamed from: l */
    public static final KotlinType2 m3910l(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        m3914p(kotlinType2);
        KotlinType2 type = ((TypeProjection) _Collections.m28225w0(kotlinType2.mo251H0())).getType();
        Intrinsics3.m34266f(type, "getType(...)");
        return type;
    }

    /* JADX INFO: renamed from: m */
    public static final List<TypeProjection> m3911m(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        m3914p(kotlinType2);
        List<TypeProjection> listMo251H0 = kotlinType2.mo251H0();
        return listMo251H0.subList(m3899a(kotlinType2) + (m3912n(kotlinType2) ? 1 : 0), listMo251H0.size() - 1);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m3912n(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return m3914p(kotlinType2) && m3917s(kotlinType2);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m3913o(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        FunctionTypeKind functionTypeKindM3907i = m3907i(declarationDescriptor);
        return Intrinsics3.m34262b(functionTypeKindM3907i, FunctionTypeKind.a.f3269e) || Intrinsics3.m34262b(functionTypeKindM3907i, FunctionTypeKind.d.f3272e);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m3914p(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        return classifierDescriptorMo290r != null && m3913o(classifierDescriptorMo290r);
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m3915q(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return Intrinsics3.m34262b(m3906h(kotlinType2), FunctionTypeKind.a.f3269e);
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m3916r(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return Intrinsics3.m34262b(m3906h(kotlinType2), FunctionTypeKind.d.f3272e);
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m3917s(KotlinType2 kotlinType2) {
        return kotlinType2.getAnnotations().mo7216f(StandardNames.a.f2758C) != null;
    }

    /* JADX INFO: renamed from: t */
    public static final Annotations3 m3918t(Annotations3 annotations3, KotlinBuiltIns builtIns, int i10) {
        Intrinsics3.m34267g(annotations3, "<this>");
        Intrinsics3.m34267g(builtIns, "builtIns");
        FqName fqName = StandardNames.a.f2760D;
        if (annotations3.mo7215E0(fqName)) {
            return annotations3;
        }
        return Annotations3.f6132a.m7217a(_Collections.m28173G0(annotations3, new BuiltInAnnotationDescriptor(builtIns, fqName, MapsJVM.m28275e(Tuples3.m27680a(StandardNames.f2742o, new C9880m(i10))), false, 8, null)));
    }

    /* JADX INFO: renamed from: u */
    public static final Annotations3 m3919u(Annotations3 annotations3, KotlinBuiltIns builtIns) {
        Intrinsics3.m34267g(annotations3, "<this>");
        Intrinsics3.m34267g(builtIns, "builtIns");
        FqName fqName = StandardNames.a.f2758C;
        if (annotations3.mo7215E0(fqName)) {
            return annotations3;
        }
        return Annotations3.f6132a.m7217a(_Collections.m28173G0(annotations3, new BuiltInAnnotationDescriptor(builtIns, fqName, Maps2.m28278h(), false, 8, null)));
    }
}
