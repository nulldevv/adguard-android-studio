package p412m8;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.Modality;
import p098J7.PackageFragmentDescriptor;
import p098J7.TypeAliasDescriptor;
import p178R7.LookupLocation3;
import p334f7.Collections4;
import p334f7._Collections;
import p367i7.Comparisons;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p489t8.MemberScope2;
import p489t8.MemberScope3;
import p489t8.ResolutionScope;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m8.a, reason: use source file name */
/* JADX INFO: compiled from: SealedClassInheritorsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SealedClassInheritorsProvider extends SealedClassInheritorsProvider2 {

    /* JADX INFO: renamed from: a */
    public static final SealedClassInheritorsProvider f37435a = new SealedClassInheritorsProvider();

    /* JADX INFO: renamed from: m8.a$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(DescriptorUtils2.m37639l((ClassDescriptor) t10).m29865b(), DescriptorUtils2.m37639l((ClassDescriptor) t11).m29865b());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m35130b(ClassDescriptor classDescriptor, LinkedHashSet<ClassDescriptor> linkedHashSet, MemberScope3 memberScope3, boolean z9) {
        for (DeclarationDescriptor declarationDescriptor : ResolutionScope.a.m38221a(memberScope3, MemberScope2.f40029t, null, 2, null)) {
            if (declarationDescriptor instanceof ClassDescriptor) {
                ClassDescriptor classDescriptorMo6921q = (ClassDescriptor) declarationDescriptor;
                if (classDescriptorMo6921q.mo1436J()) {
                    Name2 name = classDescriptorMo6921q.getName();
                    Intrinsics3.m34266f(name, "getName(...)");
                    ClassifierDescriptor classifierDescriptorMo1456e = memberScope3.mo1456e(name, LookupLocation3.WHEN_GET_ALL_DESCRIPTORS);
                    classDescriptorMo6921q = classifierDescriptorMo1456e instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1456e : classifierDescriptorMo1456e instanceof TypeAliasDescriptor ? ((TypeAliasDescriptor) classifierDescriptorMo1456e).mo6921q() : null;
                }
                if (classDescriptorMo6921q != null) {
                    if (DescriptorUtils.m35204z(classDescriptorMo6921q, classDescriptor)) {
                        linkedHashSet.add(classDescriptorMo6921q);
                    }
                    if (z9) {
                        MemberScope3 memberScope3Mo6915s0 = classDescriptorMo6921q.mo6915s0();
                        Intrinsics3.m34266f(memberScope3Mo6915s0, "getUnsubstitutedInnerClassesScope(...)");
                        m35130b(classDescriptor, linkedHashSet, memberScope3Mo6915s0, z9);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Collection<ClassDescriptor> m35131a(ClassDescriptor sealedClass, boolean z9) {
        DeclarationDescriptor next;
        DeclarationDescriptor declarationDescriptorMo1427b;
        Intrinsics3.m34267g(sealedClass, "sealedClass");
        if (sealedClass.mo1448k() != Modality.SEALED) {
            return Collections4.m28624m();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z9) {
            Iterator<DeclarationDescriptor> it = DescriptorUtils2.m37645r(sealedClass).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(next instanceof PackageFragmentDescriptor));
            declarationDescriptorMo1427b = next;
        } else {
            declarationDescriptorMo1427b = sealedClass.mo1427b();
        }
        if (declarationDescriptorMo1427b instanceof PackageFragmentDescriptor) {
            m35130b(sealedClass, linkedHashSet, ((PackageFragmentDescriptor) declarationDescriptorMo1427b).mo6451p(), z9);
        }
        MemberScope3 memberScope3Mo6915s0 = sealedClass.mo6915s0();
        Intrinsics3.m34266f(memberScope3Mo6915s0, "getUnsubstitutedInnerClassesScope(...)");
        m35130b(sealedClass, linkedHashSet, memberScope3Mo6915s0, true);
        return _Collections.m28185S0(linkedHashSet, new a());
    }
}
