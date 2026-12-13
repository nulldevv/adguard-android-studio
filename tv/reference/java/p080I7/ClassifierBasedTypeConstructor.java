package p080I7;

import p098K7.ErrorUtils;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentDescriptor;
import p457u7.DescriptorUtils;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.m, reason: use source file name */
/* JADX INFO: compiled from: ClassifierBasedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ClassifierBasedTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: a */
    public int f2321a;

    /* JADX INFO: renamed from: c */
    public final boolean m2741c(ClassifierDescriptor first, ClassifierDescriptor second) {
        Intrinsics.m19859f(first, "first");
        Intrinsics.m19859f(second, "second");
        if (!Intrinsics.m19854a(first.getName(), second.getName())) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo1806b = first.mo1806b();
        for (DeclarationDescriptor declarationDescriptorMo1806b2 = second.mo1806b(); declarationDescriptorMo1806b != null && declarationDescriptorMo1806b2 != null; declarationDescriptorMo1806b2 = declarationDescriptorMo1806b2.mo1806b()) {
            if (declarationDescriptorMo1806b instanceof ModuleDescriptor) {
                return declarationDescriptorMo1806b2 instanceof ModuleDescriptor;
            }
            if (declarationDescriptorMo1806b2 instanceof ModuleDescriptor) {
                return false;
            }
            if (declarationDescriptorMo1806b instanceof PackageFragmentDescriptor) {
                return (declarationDescriptorMo1806b2 instanceof PackageFragmentDescriptor) && Intrinsics.m19854a(((PackageFragmentDescriptor) declarationDescriptorMo1806b).mo5767d(), ((PackageFragmentDescriptor) declarationDescriptorMo1806b2).mo5767d());
            }
            if ((declarationDescriptorMo1806b2 instanceof PackageFragmentDescriptor) || !Intrinsics.m19854a(declarationDescriptorMo1806b.getName(), declarationDescriptorMo1806b2.getName())) {
                return false;
            }
            declarationDescriptorMo1806b = declarationDescriptorMo1806b.mo1806b();
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2742d(ClassifierDescriptor classifierDescriptor) {
        return (ErrorUtils.m3456m(classifierDescriptor) || DescriptorUtils.m25297E(classifierDescriptor)) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo2614e(ClassifierDescriptor classifierDescriptor);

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
        ClassifierDescriptor classifierDescriptorMo1839w = mo1839w();
        ClassifierDescriptor classifierDescriptorMo1839w2 = typeConstructor.mo1839w();
        if (classifierDescriptorMo1839w2 != null && m2742d(classifierDescriptorMo1839w) && m2742d(classifierDescriptorMo1839w2)) {
            return mo2614e(classifierDescriptorMo1839w2);
        }
        return false;
    }

    public int hashCode() {
        int i9 = this.f2321a;
        if (i9 != 0) {
            return i9;
        }
        ClassifierDescriptor classifierDescriptorMo1839w = mo1839w();
        int iHashCode = m2742d(classifierDescriptorMo1839w) ? DescriptorUtils.m25318m(classifierDescriptorMo1839w).hashCode() : System.identityHashCode(this);
        this.f2321a = iHashCode;
        return iHashCode;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: q */
    public abstract ClassifierDescriptor mo1839w();
}
