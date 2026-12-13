package p133O6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes3;
import p080I7.TypeProjection;
import p125N7.TypeUtils2;
import p142P6.FunctionTypeKind;
import p142P6.FunctionTypeKindExtractor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p169S6.BuiltInAnnotationDescriptor;
import p170S7.collections;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p386n6._Collections;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p477w7.C7390m;
import p477w7.C7399v;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O6.g, reason: use source file name */
/* JADX INFO: compiled from: functionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class functionTypes {
    /* JADX INFO: renamed from: a */
    public static final int m4840a(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        AnnotationDescriptor annotationDescriptorMo1766f = kotlinType2.getAnnotations().mo1766f(StandardNames.a.f4094D);
        if (annotationDescriptorMo1766f == null) {
            return 0;
        }
        AbstractC7384g abstractC7384g = (AbstractC7384g) Maps2.m21987i(annotationDescriptorMo1766f.mo6136a(), StandardNames.f4076o);
        Intrinsics.m19857d(abstractC7384g, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((C7390m) abstractC7384g).mo25656b().intValue();
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType4 m4841b(KotlinBuiltIns builtIns, Annotations3 annotations, KotlinType2 kotlinType2, List<? extends KotlinType2> contextReceiverTypes, List<? extends KotlinType2> parameterTypes, List<Name2> list, KotlinType2 returnType, boolean z9) {
        Intrinsics.m19859f(builtIns, "builtIns");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.m19859f(parameterTypes, "parameterTypes");
        Intrinsics.m19859f(returnType, "returnType");
        List<TypeProjection> listM4846g = m4846g(kotlinType2, contextReceiverTypes, parameterTypes, list, returnType, builtIns);
        ClassDescriptor classDescriptorM4845f = m4845f(builtIns, parameterTypes.size() + contextReceiverTypes.size() + (kotlinType2 == null ? 0 : 1), z9);
        if (kotlinType2 != null) {
            annotations = m4860u(annotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            annotations = m4859t(annotations, builtIns, contextReceiverTypes.size());
        }
        return KotlinTypeFactory.m2531g(TypeAttributes3.m2644b(annotations), classDescriptorM4845f, listM4846g);
    }

    /* JADX INFO: renamed from: d */
    public static final Name2 m4843d(KotlinType2 kotlinType2) {
        String strMo25656b;
        Intrinsics.m19859f(kotlinType2, "<this>");
        AnnotationDescriptor annotationDescriptorMo1766f = kotlinType2.getAnnotations().mo1766f(StandardNames.a.f4096E);
        if (annotationDescriptorMo1766f == null) {
            return null;
        }
        Object objM21888N0 = _Collections.m21888N0(annotationDescriptorMo1766f.mo6136a().values());
        C7399v c7399v = objM21888N0 instanceof C7399v ? (C7399v) objM21888N0 : null;
        if (c7399v != null && (strMo25656b = c7399v.mo25656b()) != null) {
            if (!Name2.m23595l(strMo25656b)) {
                strMo25656b = null;
            }
            if (strMo25656b != null) {
                return Name2.m23594j(strMo25656b);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final List<KotlinType2> m4844e(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        m4855p(kotlinType2);
        int iM4840a = m4840a(kotlinType2);
        if (iM4840a == 0) {
            return Collections5.m22325m();
        }
        List<TypeProjection> listSubList = kotlinType2.mo2483H0().subList(0, iM4840a);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            KotlinType2 type = ((TypeProjection) it.next()).getType();
            Intrinsics.m19858e(type, "getType(...)");
            arrayList.add(type);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final ClassDescriptor m4845f(KotlinBuiltIns builtIns, int i9, boolean z9) {
        Intrinsics.m19859f(builtIns, "builtIns");
        ClassDescriptor classDescriptorM4920X = z9 ? builtIns.m4920X(i9) : builtIns.m4901C(i9);
        Intrinsics.m19856c(classDescriptorM4920X);
        return classDescriptorM4920X;
    }

    /* JADX INFO: renamed from: g */
    public static final List<TypeProjection> m4846g(KotlinType2 kotlinType2, List<? extends KotlinType2> contextReceiverTypes, List<? extends KotlinType2> parameterTypes, List<Name2> list, KotlinType2 returnType, KotlinBuiltIns builtIns) {
        Name2 name2;
        Intrinsics.m19859f(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.m19859f(parameterTypes, "parameterTypes");
        Intrinsics.m19859f(returnType, "returnType");
        Intrinsics.m19859f(builtIns, "builtIns");
        int i9 = 0;
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (kotlinType2 != null ? 1 : 0) + 1);
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(contextReceiverTypes, 10));
        Iterator<T> it = contextReceiverTypes.iterator();
        while (it.hasNext()) {
            arrayList2.add(TypeUtils2.m4665a((KotlinType2) it.next()));
        }
        arrayList.addAll(arrayList2);
        collections.m6154a(arrayList, kotlinType2 != null ? TypeUtils2.m4665a(kotlinType2) : null);
        for (Object obj : parameterTypes) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            KotlinType2 kotlinType2M4688x = (KotlinType2) obj;
            if (list == null || (name2 = list.get(i9)) == null || name2.m23600k()) {
                name2 = null;
            }
            if (name2 != null) {
                FqName fqName = StandardNames.a.f4096E;
                Name2 name3 = StandardNames.f4072k;
                String strM23597e = name2.m23597e();
                Intrinsics.m19858e(strM23597e, "asString(...)");
                kotlinType2M4688x = TypeUtils2.m4688x(kotlinType2M4688x, Annotations3.f5341b.m6143a(_Collections.m21881G0(kotlinType2M4688x.getAnnotations(), new BuiltInAnnotationDescriptor(builtIns, fqName, MapsJVM.m21983e(Tuples3.m21624a(name3, new C7399v(strM23597e))), false, 8, null))));
            }
            arrayList.add(TypeUtils2.m4665a(kotlinType2M4688x));
            i9 = i10;
        }
        arrayList.add(TypeUtils2.m4665a(returnType));
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static final FunctionTypeKind m4847h(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo1839w = kotlinType2.mo2485J0().mo1839w();
        if (classifierDescriptorMo1839w != null) {
            return m4848i(classifierDescriptorMo1839w);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final FunctionTypeKind m4848i(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        if ((declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.m4863B0(declarationDescriptor)) {
            return m4849j(DescriptorUtils2.m26265m(declarationDescriptor));
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final FunctionTypeKind m4849j(FqNameUnsafe fqNameUnsafe) {
        if (!fqNameUnsafe.m23577f() || fqNameUnsafe.m23576e()) {
            return null;
        }
        FunctionTypeKindExtractor functionTypeKindExtractorM5255a = FunctionTypeKindExtractor.f4471c.m5255a();
        FqName fqNameM23565e = fqNameUnsafe.m23583l().m23565e();
        Intrinsics.m19858e(fqNameM23565e, "parent(...)");
        String strM23597e = fqNameUnsafe.m23580i().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        return functionTypeKindExtractorM5255a.m5252b(fqNameM23565e, strM23597e);
    }

    /* JADX INFO: renamed from: k */
    public static final KotlinType2 m4850k(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        m4855p(kotlinType2);
        if (!m4858s(kotlinType2)) {
            return null;
        }
        return kotlinType2.mo2483H0().get(m4840a(kotlinType2)).getType();
    }

    /* JADX INFO: renamed from: l */
    public static final KotlinType2 m4851l(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        m4855p(kotlinType2);
        KotlinType2 type = ((TypeProjection) _Collections.m21934x0(kotlinType2.mo2483H0())).getType();
        Intrinsics.m19858e(type, "getType(...)");
        return type;
    }

    /* JADX INFO: renamed from: m */
    public static final List<TypeProjection> m4852m(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        m4855p(kotlinType2);
        List<TypeProjection> listMo2483H0 = kotlinType2.mo2483H0();
        return listMo2483H0.subList(m4840a(kotlinType2) + (m4853n(kotlinType2) ? 1 : 0), listMo2483H0.size() - 1);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m4853n(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return m4855p(kotlinType2) && m4858s(kotlinType2);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m4854o(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        FunctionTypeKind functionTypeKindM4848i = m4848i(declarationDescriptor);
        return Intrinsics.m19854a(functionTypeKindM4848i, FunctionTypeKind.a.f4467e) || Intrinsics.m19854a(functionTypeKindM4848i, FunctionTypeKind.d.f4470e);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m4855p(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo1839w = kotlinType2.mo2485J0().mo1839w();
        return classifierDescriptorMo1839w != null && m4854o(classifierDescriptorMo1839w);
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m4856q(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return Intrinsics.m19854a(m4847h(kotlinType2), FunctionTypeKind.a.f4467e);
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m4857r(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return Intrinsics.m19854a(m4847h(kotlinType2), FunctionTypeKind.d.f4470e);
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m4858s(KotlinType2 kotlinType2) {
        return kotlinType2.getAnnotations().mo1766f(StandardNames.a.f4092C) != null;
    }

    /* JADX INFO: renamed from: t */
    public static final Annotations3 m4859t(Annotations3 annotations3, KotlinBuiltIns builtIns, int i9) {
        Intrinsics.m19859f(annotations3, "<this>");
        Intrinsics.m19859f(builtIns, "builtIns");
        FqName fqName = StandardNames.a.f4094D;
        if (annotations3.mo1765T(fqName)) {
            return annotations3;
        }
        return Annotations3.f5341b.m6143a(_Collections.m21881G0(annotations3, new BuiltInAnnotationDescriptor(builtIns, fqName, MapsJVM.m21983e(Tuples3.m21624a(StandardNames.f4076o, new C7390m(i9))), false, 8, null)));
    }

    /* JADX INFO: renamed from: u */
    public static final Annotations3 m4860u(Annotations3 annotations3, KotlinBuiltIns builtIns) {
        Intrinsics.m19859f(annotations3, "<this>");
        Intrinsics.m19859f(builtIns, "builtIns");
        FqName fqName = StandardNames.a.f4092C;
        if (annotations3.mo1765T(fqName)) {
            return annotations3;
        }
        return Annotations3.f5341b.m6143a(_Collections.m21881G0(annotations3, new BuiltInAnnotationDescriptor(builtIns, fqName, Maps2.m21986h(), false, 8, null)));
    }
}
