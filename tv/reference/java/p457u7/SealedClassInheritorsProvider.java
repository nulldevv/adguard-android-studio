package p457u7;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p017B7.MemberScope2;
import p017B7.MemberScope3;
import p017B7.ResolutionScope;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.Modality;
import p160R6.PackageFragmentDescriptor;
import p160R6.TypeAliasDescriptor;
import p232Z6.LookupLocation3;
import p386n6.Collections5;
import p386n6._Collections;
import p416q6.Comparisons3;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u7.a, reason: use source file name */
/* JADX INFO: compiled from: SealedClassInheritorsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SealedClassInheritorsProvider extends SealedClassInheritorsProvider2 {

    /* JADX INFO: renamed from: a */
    public static final SealedClassInheritorsProvider f21009a = new SealedClassInheritorsProvider();

    /* JADX INFO: renamed from: u7.a$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d(DescriptorUtils2.m26264l((ClassDescriptor) t9).m23562b(), DescriptorUtils2.m26264l((ClassDescriptor) t10).m23562b());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m25257b(ClassDescriptor classDescriptor, LinkedHashSet<ClassDescriptor> linkedHashSet, MemberScope3 memberScope3, boolean z9) {
        for (DeclarationDescriptor declarationDescriptor : ResolutionScope.a.m433a(memberScope3, MemberScope2.f312t, null, 2, null)) {
            if (declarationDescriptor instanceof ClassDescriptor) {
                ClassDescriptor classDescriptorMo1935p = (ClassDescriptor) declarationDescriptor;
                if (classDescriptorMo1935p.mo1790I()) {
                    Name2 name = classDescriptorMo1935p.getName();
                    Intrinsics.m19858e(name, "getName(...)");
                    ClassifierDescriptor classifierDescriptorMo386e = memberScope3.mo386e(name, LookupLocation3.WHEN_GET_ALL_DESCRIPTORS);
                    classDescriptorMo1935p = classifierDescriptorMo386e instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo386e : classifierDescriptorMo386e instanceof TypeAliasDescriptor ? ((TypeAliasDescriptor) classifierDescriptorMo386e).mo1935p() : null;
                }
                if (classDescriptorMo1935p != null) {
                    if (DescriptorUtils.m25331z(classDescriptorMo1935p, classDescriptor)) {
                        linkedHashSet.add(classDescriptorMo1935p);
                    }
                    if (z9) {
                        MemberScope3 memberScope3Mo5799w0 = classDescriptorMo1935p.mo5799w0();
                        Intrinsics.m19858e(memberScope3Mo5799w0, "getUnsubstitutedInnerClassesScope(...)");
                        m25257b(classDescriptor, linkedHashSet, memberScope3Mo5799w0, z9);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Collection<ClassDescriptor> m25258a(ClassDescriptor sealedClass, boolean z9) {
        DeclarationDescriptor next;
        DeclarationDescriptor declarationDescriptorMo1806b;
        Intrinsics.m19859f(sealedClass, "sealedClass");
        if (sealedClass.mo1813k() != Modality.SEALED) {
            return Collections5.m22325m();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z9) {
            Iterator<DeclarationDescriptor> it = DescriptorUtils2.m26270r(sealedClass).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(next instanceof PackageFragmentDescriptor));
            declarationDescriptorMo1806b = next;
        } else {
            declarationDescriptorMo1806b = sealedClass.mo1806b();
        }
        if (declarationDescriptorMo1806b instanceof PackageFragmentDescriptor) {
            m25257b(sealedClass, linkedHashSet, ((PackageFragmentDescriptor) declarationDescriptorMo1806b).mo1327o(), z9);
        }
        MemberScope3 memberScope3Mo5799w0 = sealedClass.mo5799w0();
        Intrinsics.m19858e(memberScope3Mo5799w0, "getUnsubstitutedInnerClassesScope(...)");
        m25257b(sealedClass, linkedHashSet, memberScope3Mo5799w0, true);
        return _Collections.m21893S0(linkedHashSet, new a());
    }
}
