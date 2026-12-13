package p256b7;

import java.util.Map;
import p133O6.StandardNames;
import p169S6.AnnotationDescriptor;
import p242a7.JvmAnnotationNames;
import p287d7.context6;
import p297e7.LazyJavaAnnotationDescriptor;
import p327h7.InterfaceC5524a;
import p327h7.InterfaceC5527d;
import p376m6.Tuples3;
import p386n6.Maps2;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b7.c, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaAnnotationMapper2 {

    /* JADX INFO: renamed from: a */
    public static final JavaAnnotationMapper2 f8319a = new JavaAnnotationMapper2();

    /* JADX INFO: renamed from: b */
    public static final Name2 f8320b;

    /* JADX INFO: renamed from: c */
    public static final Name2 f8321c;

    /* JADX INFO: renamed from: d */
    public static final Name2 f8322d;

    /* JADX INFO: renamed from: e */
    public static final Map<FqName, FqName> f8323e;

    static {
        Name2 name2M23594j = Name2.m23594j("message");
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        f8320b = name2M23594j;
        Name2 name2M23594j2 = Name2.m23594j("allowedTargets");
        Intrinsics.m19858e(name2M23594j2, "identifier(...)");
        f8321c = name2M23594j2;
        Name2 name2M23594j3 = Name2.m23594j("value");
        Intrinsics.m19858e(name2M23594j3, "identifier(...)");
        f8322d = name2M23594j3;
        f8323e = Maps2.m21989k(Tuples3.m21624a(StandardNames.a.f4102H, JvmAnnotationNames.f6973d), Tuples3.m21624a(StandardNames.a.f4110L, JvmAnnotationNames.f6975f), Tuples3.m21624a(StandardNames.a.f4115P, JvmAnnotationNames.f6978i));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ AnnotationDescriptor m10041f(JavaAnnotationMapper2 javaAnnotationMapper2, InterfaceC5524a interfaceC5524a, context6 context6Var, boolean z9, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        return javaAnnotationMapper2.m10046e(interfaceC5524a, context6Var, z9);
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationDescriptor m10042a(FqName kotlinName, InterfaceC5527d annotationOwner, context6 c9) {
        InterfaceC5524a interfaceC5524aMo7689f;
        Intrinsics.m19859f(kotlinName, "kotlinName");
        Intrinsics.m19859f(annotationOwner, "annotationOwner");
        Intrinsics.m19859f(c9, "c");
        if (Intrinsics.m19854a(kotlinName, StandardNames.a.f4174y)) {
            FqName DEPRECATED_ANNOTATION = JvmAnnotationNames.f6977h;
            Intrinsics.m19858e(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            InterfaceC5524a interfaceC5524aMo7689f2 = annotationOwner.mo7689f(DEPRECATED_ANNOTATION);
            if (interfaceC5524aMo7689f2 != null || annotationOwner.mo7690p()) {
                return new JavaAnnotationMapper4(interfaceC5524aMo7689f2, c9);
            }
        }
        FqName fqName = f8323e.get(kotlinName);
        if (fqName == null || (interfaceC5524aMo7689f = annotationOwner.mo7689f(fqName)) == null) {
            return null;
        }
        return m10041f(f8319a, interfaceC5524aMo7689f, c9, false, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public final Name2 m10043b() {
        return f8320b;
    }

    /* JADX INFO: renamed from: c */
    public final Name2 m10044c() {
        return f8322d;
    }

    /* JADX INFO: renamed from: d */
    public final Name2 m10045d() {
        return f8321c;
    }

    /* JADX INFO: renamed from: e */
    public final AnnotationDescriptor m10046e(InterfaceC5524a annotation, context6 c9, boolean z9) {
        Intrinsics.m19859f(annotation, "annotation");
        Intrinsics.m19859f(c9, "c");
        ClassId classIdMo7731j = annotation.mo7731j();
        if (Intrinsics.m19854a(classIdMo7731j, ClassId.m23550m(JvmAnnotationNames.f6973d))) {
            return new JavaAnnotationMapper6(annotation, c9);
        }
        if (Intrinsics.m19854a(classIdMo7731j, ClassId.m23550m(JvmAnnotationNames.f6975f))) {
            return new JavaAnnotationMapper5(annotation, c9);
        }
        if (Intrinsics.m19854a(classIdMo7731j, ClassId.m23550m(JvmAnnotationNames.f6978i))) {
            return new JavaAnnotationMapper(c9, annotation, StandardNames.a.f4115P);
        }
        if (Intrinsics.m19854a(classIdMo7731j, ClassId.m23550m(JvmAnnotationNames.f6977h))) {
            return null;
        }
        return new LazyJavaAnnotationDescriptor(c9, annotation, z9);
    }
}
