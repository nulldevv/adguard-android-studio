package p009A8;

import p029C8.ErrorUtils;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentDescriptor;
import p412m8.DescriptorUtils;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.m, reason: use source file name */
/* JADX INFO: compiled from: ClassifierBasedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ClassifierBasedTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: a */
    public int f404a;

    /* JADX INFO: renamed from: c */
    public final boolean m514c(ClassifierDescriptor first, ClassifierDescriptor second) {
        Intrinsics3.m34267g(first, "first");
        Intrinsics3.m34267g(second, "second");
        if (!Intrinsics3.m34262b(first.getName(), second.getName())) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo1427b = first.mo1427b();
        for (DeclarationDescriptor declarationDescriptorMo1427b2 = second.mo1427b(); declarationDescriptorMo1427b != null && declarationDescriptorMo1427b2 != null; declarationDescriptorMo1427b2 = declarationDescriptorMo1427b2.mo1427b()) {
            if (declarationDescriptorMo1427b instanceof ModuleDescriptor) {
                return declarationDescriptorMo1427b2 instanceof ModuleDescriptor;
            }
            if (declarationDescriptorMo1427b2 instanceof ModuleDescriptor) {
                return false;
            }
            if (declarationDescriptorMo1427b instanceof PackageFragmentDescriptor) {
                return (declarationDescriptorMo1427b2 instanceof PackageFragmentDescriptor) && Intrinsics3.m34262b(((PackageFragmentDescriptor) declarationDescriptorMo1427b).mo6879d(), ((PackageFragmentDescriptor) declarationDescriptorMo1427b2).mo6879d());
            }
            if ((declarationDescriptorMo1427b2 instanceof PackageFragmentDescriptor) || !Intrinsics3.m34262b(declarationDescriptorMo1427b.getName(), declarationDescriptorMo1427b2.getName())) {
                return false;
            }
            declarationDescriptorMo1427b = declarationDescriptorMo1427b.mo1427b();
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m515d(ClassifierDescriptor classifierDescriptor) {
        return (ErrorUtils.m1471m(classifierDescriptor) || DescriptorUtils.m35170E(classifierDescriptor)) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo384e(ClassifierDescriptor classifierDescriptor);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeConstructor) || obj.hashCode() != hashCode()) {
            return false;
        }
        TypeConstructor typeConstructor = (TypeConstructor) obj;
        if (typeConstructor.getParameters().size() != getParameters().size()) {
            return false;
        }
        ClassifierDescriptor classifierDescriptorMo290r = mo290r();
        ClassifierDescriptor classifierDescriptorMo290r2 = typeConstructor.mo290r();
        if (classifierDescriptorMo290r2 != null && m515d(classifierDescriptorMo290r) && m515d(classifierDescriptorMo290r2)) {
            return mo384e(classifierDescriptorMo290r2);
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f404a;
        if (i10 != 0) {
            return i10;
        }
        ClassifierDescriptor classifierDescriptorMo290r = mo290r();
        int iHashCode = m515d(classifierDescriptorMo290r) ? DescriptorUtils.m35191m(classifierDescriptorMo290r).hashCode() : System.identityHashCode(this);
        this.f404a = iHashCode;
        return iHashCode;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: r */
    public abstract ClassifierDescriptor mo290r();
}
