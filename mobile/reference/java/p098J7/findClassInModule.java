package p098J7;

import java.util.List;
import p008A7.KDeclarationContainer;
import p129M8.C1287n;
import p129M8._Sequences;
import p178R7.LookupLocation3;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p412m8.ResolutionAnchorProvider2;
import p489t8.MemberScope3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J7.x, reason: use source file name */
/* JADX INFO: compiled from: findClassInModule.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class findClassInModule {

    /* JADX INFO: renamed from: J7.x$a */
    /* JADX INFO: compiled from: findClassInModule.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<ClassId, ClassId> {

        /* JADX INFO: renamed from: e */
        public static final a f5903e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ClassId invoke(ClassId p10) {
            Intrinsics3.m34267g(p10, "p0");
            return p10.m29857g();
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "getOuterClassId";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(ClassId.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
        }
    }

    /* JADX INFO: renamed from: J7.x$b */
    /* JADX INFO: compiled from: findClassInModule.kt */
    public static final class b extends Lambda implements Function1<ClassId, Integer> {

        /* JADX INFO: renamed from: e */
        public static final b f5904e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(ClassId it) {
            Intrinsics3.m34267g(it, "it");
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ClassDescriptor m6987a(ModuleDescriptor moduleDescriptor, ClassId classId) {
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        Intrinsics3.m34267g(classId, "classId");
        ClassifierDescriptor classifierDescriptorM6988b = m6988b(moduleDescriptor, classId);
        if (classifierDescriptorM6988b instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorM6988b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final ClassifierDescriptor m6988b(ModuleDescriptor moduleDescriptor, ClassId classId) {
        ClassifierDescriptor classifierDescriptorMo1456e;
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        Intrinsics3.m34267g(classId, "classId");
        ModuleDescriptor moduleDescriptorM35276a = ResolutionAnchorProvider2.m35276a(moduleDescriptor);
        if (moduleDescriptorM35276a == null) {
            FqName fqNameM29858h = classId.m29858h();
            Intrinsics3.m34266f(fqNameM29858h, "getPackageFqName(...)");
            PackageViewDescriptor packageViewDescriptorMo1430n0 = moduleDescriptor.mo1430n0(fqNameM29858h);
            List<Name2> listM29869f = classId.m29859i().m29869f();
            Intrinsics3.m34266f(listM29869f, "pathSegments(...)");
            MemberScope3 memberScope3Mo6892p = packageViewDescriptorMo1430n0.mo6892p();
            Object objM28214l0 = _Collections.m28214l0(listM29869f);
            Intrinsics3.m34266f(objM28214l0, "first(...)");
            classifierDescriptorMo1456e = memberScope3Mo6892p.mo1456e((Name2) objM28214l0, LookupLocation3.FROM_DESERIALIZATION);
            if (classifierDescriptorMo1456e == null) {
                return null;
            }
            for (Name2 name2 : listM29869f.subList(1, listM29869f.size())) {
                if (!(classifierDescriptorMo1456e instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope3 memberScope3Mo6915s0 = ((ClassDescriptor) classifierDescriptorMo1456e).mo6915s0();
                Intrinsics3.m34264d(name2);
                ClassifierDescriptor classifierDescriptorMo1456e2 = memberScope3Mo6915s0.mo1456e(name2, LookupLocation3.FROM_DESERIALIZATION);
                classifierDescriptorMo1456e = classifierDescriptorMo1456e2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1456e2 : null;
                if (classifierDescriptorMo1456e == null) {
                    return null;
                }
            }
        } else {
            FqName fqNameM29858h2 = classId.m29858h();
            Intrinsics3.m34266f(fqNameM29858h2, "getPackageFqName(...)");
            PackageViewDescriptor packageViewDescriptorMo1430n1 = moduleDescriptorM35276a.mo1430n0(fqNameM29858h2);
            List<Name2> listM29869f2 = classId.m29859i().m29869f();
            Intrinsics3.m34266f(listM29869f2, "pathSegments(...)");
            MemberScope3 memberScope3Mo6892p2 = packageViewDescriptorMo1430n1.mo6892p();
            Object objM28214l1 = _Collections.m28214l0(listM29869f2);
            Intrinsics3.m34266f(objM28214l1, "first(...)");
            ClassifierDescriptor classifierDescriptorMo1456e3 = memberScope3Mo6892p2.mo1456e((Name2) objM28214l1, LookupLocation3.FROM_DESERIALIZATION);
            if (classifierDescriptorMo1456e3 == null) {
                classifierDescriptorMo1456e3 = null;
                break;
            }
            for (Name2 name3 : listM29869f2.subList(1, listM29869f2.size())) {
                if (classifierDescriptorMo1456e3 instanceof ClassDescriptor) {
                    MemberScope3 memberScope3Mo6915s1 = ((ClassDescriptor) classifierDescriptorMo1456e3).mo6915s0();
                    Intrinsics3.m34264d(name3);
                    ClassifierDescriptor classifierDescriptorMo1456e4 = memberScope3Mo6915s1.mo1456e(name3, LookupLocation3.FROM_DESERIALIZATION);
                    classifierDescriptorMo1456e3 = classifierDescriptorMo1456e4 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1456e4 : null;
                    if (classifierDescriptorMo1456e3 != null) {
                    }
                }
                classifierDescriptorMo1456e3 = null;
            }
            if (classifierDescriptorMo1456e3 != null) {
                return classifierDescriptorMo1456e3;
            }
            FqName fqNameM29858h3 = classId.m29858h();
            Intrinsics3.m34266f(fqNameM29858h3, "getPackageFqName(...)");
            PackageViewDescriptor packageViewDescriptorMo1430n2 = moduleDescriptor.mo1430n0(fqNameM29858h3);
            List<Name2> listM29869f3 = classId.m29859i().m29869f();
            Intrinsics3.m34266f(listM29869f3, "pathSegments(...)");
            MemberScope3 memberScope3Mo6892p3 = packageViewDescriptorMo1430n2.mo6892p();
            Object objM28214l2 = _Collections.m28214l0(listM29869f3);
            Intrinsics3.m34266f(objM28214l2, "first(...)");
            classifierDescriptorMo1456e = memberScope3Mo6892p3.mo1456e((Name2) objM28214l2, LookupLocation3.FROM_DESERIALIZATION);
            if (classifierDescriptorMo1456e == null) {
                return null;
            }
            for (Name2 name4 : listM29869f3.subList(1, listM29869f3.size())) {
                if (!(classifierDescriptorMo1456e instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope3 memberScope3Mo6915s2 = ((ClassDescriptor) classifierDescriptorMo1456e).mo6915s0();
                Intrinsics3.m34264d(name4);
                ClassifierDescriptor classifierDescriptorMo1456e5 = memberScope3Mo6915s2.mo1456e(name4, LookupLocation3.FROM_DESERIALIZATION);
                classifierDescriptorMo1456e = classifierDescriptorMo1456e5 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1456e5 : null;
                if (classifierDescriptorMo1456e == null) {
                    return null;
                }
            }
        }
        return classifierDescriptorMo1456e;
    }

    /* JADX INFO: renamed from: c */
    public static final ClassDescriptor m6989c(ModuleDescriptor moduleDescriptor, ClassId classId, NotFoundClasses notFoundClasses) {
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        Intrinsics3.m34267g(classId, "classId");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        ClassDescriptor classDescriptorM6987a = m6987a(moduleDescriptor, classId);
        return classDescriptorM6987a != null ? classDescriptorM6987a : notFoundClasses.m6871d(classId, _Sequences.m8222F(_Sequences.m8239y(C1287n.m8213h(classId, a.f5903e), b.f5904e)));
    }

    /* JADX INFO: renamed from: d */
    public static final TypeAliasDescriptor m6990d(ModuleDescriptor moduleDescriptor, ClassId classId) {
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        Intrinsics3.m34267g(classId, "classId");
        ClassifierDescriptor classifierDescriptorM6988b = m6988b(moduleDescriptor, classId);
        if (classifierDescriptorM6988b instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorM6988b;
        }
        return null;
    }
}
