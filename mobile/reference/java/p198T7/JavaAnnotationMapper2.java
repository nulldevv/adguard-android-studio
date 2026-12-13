package p198T7;

import java.util.Map;
import p068G7.StandardNames;
import p108K7.AnnotationDescriptor;
import p188S7.JvmAnnotationNames;
import p218V7.context4;
import p228W7.LazyJavaAnnotationDescriptor;
import p258Z7.InterfaceC2675a;
import p258Z7.InterfaceC2678d;
import p323e7.Tuples3;
import p334f7.Maps2;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T7.c, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaAnnotationMapper2 {

    /* JADX INFO: renamed from: a */
    public static final JavaAnnotationMapper2 f10130a = new JavaAnnotationMapper2();

    /* JADX INFO: renamed from: b */
    public static final Name2 f10131b;

    /* JADX INFO: renamed from: c */
    public static final Name2 f10132c;

    /* JADX INFO: renamed from: d */
    public static final Name2 f10133d;

    /* JADX INFO: renamed from: e */
    public static final Map<FqName, FqName> f10134e;

    static {
        Name2 name2M29897j = Name2.m29897j("message");
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        f10131b = name2M29897j;
        Name2 name2M29897j2 = Name2.m29897j("allowedTargets");
        Intrinsics3.m34266f(name2M29897j2, "identifier(...)");
        f10132c = name2M29897j2;
        Name2 name2M29897j3 = Name2.m29897j("value");
        Intrinsics3.m34266f(name2M29897j3, "identifier(...)");
        f10133d = name2M29897j3;
        f10134e = Maps2.m28281k(Tuples3.m27680a(StandardNames.a.f2768H, JvmAnnotationNames.f9409d), Tuples3.m27680a(StandardNames.a.f2776L, JvmAnnotationNames.f9411f), Tuples3.m27680a(StandardNames.a.f2781P, JvmAnnotationNames.f9414i));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ AnnotationDescriptor m11642f(JavaAnnotationMapper2 javaAnnotationMapper2, InterfaceC2675a interfaceC2675a, context4 context4Var, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return javaAnnotationMapper2.m11647e(interfaceC2675a, context4Var, z9);
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationDescriptor m11643a(FqName kotlinName, InterfaceC2678d annotationOwner, context4 c10) {
        InterfaceC2675a interfaceC2675aMo9700f;
        Intrinsics3.m34267g(kotlinName, "kotlinName");
        Intrinsics3.m34267g(annotationOwner, "annotationOwner");
        Intrinsics3.m34267g(c10, "c");
        if (Intrinsics3.m34262b(kotlinName, StandardNames.a.f2840y)) {
            FqName DEPRECATED_ANNOTATION = JvmAnnotationNames.f9413h;
            Intrinsics3.m34266f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            InterfaceC2675a interfaceC2675aMo9700f2 = annotationOwner.mo9700f(DEPRECATED_ANNOTATION);
            if (interfaceC2675aMo9700f2 != null || annotationOwner.mo9701o()) {
                return new JavaAnnotationMapper4(interfaceC2675aMo9700f2, c10);
            }
        }
        FqName fqName = f10134e.get(kotlinName);
        if (fqName == null || (interfaceC2675aMo9700f = annotationOwner.mo9700f(fqName)) == null) {
            return null;
        }
        return m11642f(f10130a, interfaceC2675aMo9700f, c10, false, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public final Name2 m11644b() {
        return f10131b;
    }

    /* JADX INFO: renamed from: c */
    public final Name2 m11645c() {
        return f10133d;
    }

    /* JADX INFO: renamed from: d */
    public final Name2 m11646d() {
        return f10132c;
    }

    /* JADX INFO: renamed from: e */
    public final AnnotationDescriptor m11647e(InterfaceC2675a annotation, context4 c10, boolean z9) {
        Intrinsics3.m34267g(annotation, "annotation");
        Intrinsics3.m34267g(c10, "c");
        ClassId classIdMo9742j = annotation.mo9742j();
        if (Intrinsics3.m34262b(classIdMo9742j, ClassId.m29853m(JvmAnnotationNames.f9409d))) {
            return new JavaAnnotationMapper6(annotation, c10);
        }
        if (Intrinsics3.m34262b(classIdMo9742j, ClassId.m29853m(JvmAnnotationNames.f9411f))) {
            return new JavaAnnotationMapper5(annotation, c10);
        }
        if (Intrinsics3.m34262b(classIdMo9742j, ClassId.m29853m(JvmAnnotationNames.f9414i))) {
            return new JavaAnnotationMapper(c10, annotation, StandardNames.a.f2781P);
        }
        if (Intrinsics3.m34262b(classIdMo9742j, ClassId.m29853m(JvmAnnotationNames.f9413h))) {
            return null;
        }
        return new LazyJavaAnnotationDescriptor(c10, annotation, z9);
    }
}
