package p160R6;

import java.util.List;
import p017B7.MemberScope3;
import p079I6.KDeclarationContainer;
import p188U7.C1583n;
import p188U7._Sequences;
import p232Z6.LookupLocation3;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p457u7.ResolutionAnchorProvider2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: R6.x, reason: use source file name */
/* JADX INFO: compiled from: findClassInModule.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class findClassInModule {

    /* JADX INFO: renamed from: R6.x$a */
    /* JADX INFO: compiled from: findClassInModule.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<ClassId, ClassId> {

        /* JADX INFO: renamed from: e */
        public static final a f5140e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "getOuterClassId";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(ClassId.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final ClassId invoke(ClassId p9) {
            Intrinsics.m19859f(p9, "p0");
            return p9.m23554g();
        }
    }

    /* JADX INFO: renamed from: R6.x$b */
    /* JADX INFO: compiled from: findClassInModule.kt */
    public static final class b extends Lambda implements Function1<ClassId, Integer> {

        /* JADX INFO: renamed from: e */
        public static final b f5141e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(ClassId it) {
            Intrinsics.m19859f(it, "it");
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ClassDescriptor m5866a(ModuleDescriptor moduleDescriptor, ClassId classId) {
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        Intrinsics.m19859f(classId, "classId");
        ClassifierDescriptor classifierDescriptorM5867b = m5867b(moduleDescriptor, classId);
        if (classifierDescriptorM5867b instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorM5867b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final ClassifierDescriptor m5867b(ModuleDescriptor moduleDescriptor, ClassId classId) {
        ClassifierDescriptor classifierDescriptorMo386e;
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        Intrinsics.m19859f(classId, "classId");
        ModuleDescriptor moduleDescriptorM25403a = ResolutionAnchorProvider2.m25403a(moduleDescriptor);
        if (moduleDescriptorM25403a == null) {
            FqName fqNameM23555h = classId.m23555h();
            Intrinsics.m19858e(fqNameM23555h, "getPackageFqName(...)");
            PackageViewDescriptor packageViewDescriptorMo3427r0 = moduleDescriptor.mo3427r0(fqNameM23555h);
            List<Name2> listM23566f = classId.m23556i().m23566f();
            Intrinsics.m19858e(listM23566f, "pathSegments(...)");
            MemberScope3 memberScope3Mo5775o = packageViewDescriptorMo3427r0.mo5775o();
            Object objM21923m0 = _Collections.m21923m0(listM23566f);
            Intrinsics.m19858e(objM21923m0, "first(...)");
            classifierDescriptorMo386e = memberScope3Mo5775o.mo386e((Name2) objM21923m0, LookupLocation3.FROM_DESERIALIZATION);
            if (classifierDescriptorMo386e == null) {
                return null;
            }
            for (Name2 name2 : listM23566f.subList(1, listM23566f.size())) {
                if (!(classifierDescriptorMo386e instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope3 memberScope3Mo5799w0 = ((ClassDescriptor) classifierDescriptorMo386e).mo5799w0();
                Intrinsics.m19856c(name2);
                ClassifierDescriptor classifierDescriptorMo386e2 = memberScope3Mo5799w0.mo386e(name2, LookupLocation3.FROM_DESERIALIZATION);
                classifierDescriptorMo386e = classifierDescriptorMo386e2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo386e2 : null;
                if (classifierDescriptorMo386e == null) {
                    return null;
                }
            }
        } else {
            FqName fqNameM23555h2 = classId.m23555h();
            Intrinsics.m19858e(fqNameM23555h2, "getPackageFqName(...)");
            PackageViewDescriptor packageViewDescriptorMo3427r1 = moduleDescriptorM25403a.mo3427r0(fqNameM23555h2);
            List<Name2> listM23566f2 = classId.m23556i().m23566f();
            Intrinsics.m19858e(listM23566f2, "pathSegments(...)");
            MemberScope3 memberScope3Mo5775o2 = packageViewDescriptorMo3427r1.mo5775o();
            Object objM21923m1 = _Collections.m21923m0(listM23566f2);
            Intrinsics.m19858e(objM21923m1, "first(...)");
            ClassifierDescriptor classifierDescriptorMo386e3 = memberScope3Mo5775o2.mo386e((Name2) objM21923m1, LookupLocation3.FROM_DESERIALIZATION);
            if (classifierDescriptorMo386e3 == null) {
                classifierDescriptorMo386e3 = null;
                break;
            }
            for (Name2 name3 : listM23566f2.subList(1, listM23566f2.size())) {
                if (classifierDescriptorMo386e3 instanceof ClassDescriptor) {
                    MemberScope3 memberScope3Mo5799w1 = ((ClassDescriptor) classifierDescriptorMo386e3).mo5799w0();
                    Intrinsics.m19856c(name3);
                    ClassifierDescriptor classifierDescriptorMo386e4 = memberScope3Mo5799w1.mo386e(name3, LookupLocation3.FROM_DESERIALIZATION);
                    classifierDescriptorMo386e3 = classifierDescriptorMo386e4 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo386e4 : null;
                    if (classifierDescriptorMo386e3 != null) {
                    }
                }
                classifierDescriptorMo386e3 = null;
            }
            if (classifierDescriptorMo386e3 != null) {
                return classifierDescriptorMo386e3;
            }
            FqName fqNameM23555h3 = classId.m23555h();
            Intrinsics.m19858e(fqNameM23555h3, "getPackageFqName(...)");
            PackageViewDescriptor packageViewDescriptorMo3427r2 = moduleDescriptor.mo3427r0(fqNameM23555h3);
            List<Name2> listM23566f3 = classId.m23556i().m23566f();
            Intrinsics.m19858e(listM23566f3, "pathSegments(...)");
            MemberScope3 memberScope3Mo5775o3 = packageViewDescriptorMo3427r2.mo5775o();
            Object objM21923m2 = _Collections.m21923m0(listM23566f3);
            Intrinsics.m19858e(objM21923m2, "first(...)");
            classifierDescriptorMo386e = memberScope3Mo5775o3.mo386e((Name2) objM21923m2, LookupLocation3.FROM_DESERIALIZATION);
            if (classifierDescriptorMo386e == null) {
                return null;
            }
            for (Name2 name4 : listM23566f3.subList(1, listM23566f3.size())) {
                if (!(classifierDescriptorMo386e instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope3 memberScope3Mo5799w2 = ((ClassDescriptor) classifierDescriptorMo386e).mo5799w0();
                Intrinsics.m19856c(name4);
                ClassifierDescriptor classifierDescriptorMo386e5 = memberScope3Mo5799w2.mo386e(name4, LookupLocation3.FROM_DESERIALIZATION);
                classifierDescriptorMo386e = classifierDescriptorMo386e5 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo386e5 : null;
                if (classifierDescriptorMo386e == null) {
                    return null;
                }
            }
        }
        return classifierDescriptorMo386e;
    }

    /* JADX INFO: renamed from: c */
    public static final ClassDescriptor m5868c(ModuleDescriptor moduleDescriptor, ClassId classId, NotFoundClasses notFoundClasses) {
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        Intrinsics.m19859f(classId, "classId");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        ClassDescriptor classDescriptorM5866a = m5866a(moduleDescriptor, classId);
        return classDescriptorM5866a != null ? classDescriptorM5866a : notFoundClasses.m5759d(classId, _Sequences.m6910E(_Sequences.m6927y(C1583n.m6903i(classId, a.f5140e), b.f5141e)));
    }

    /* JADX INFO: renamed from: d */
    public static final TypeAliasDescriptor m5869d(ModuleDescriptor moduleDescriptor, ClassId classId) {
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        Intrinsics.m19859f(classId, "classId");
        ClassifierDescriptor classifierDescriptorM5867b = m5867b(moduleDescriptor, classId);
        if (classifierDescriptorM5867b instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorM5867b;
        }
        return null;
    }
}
