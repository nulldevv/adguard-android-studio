package p080I7;

import java.util.HashMap;
import java.util.List;
import p125N7.TypeUtils2;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p187U6.TypeParameterDescriptorImpl;

/* JADX INFO: renamed from: I7.t, reason: use source file name */
/* JADX INFO: compiled from: DescriptorSubstitutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class DescriptorSubstitutor {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m2793a(int i9) {
        String str = i9 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i9 != 4 ? 3 : 2];
        switch (i9) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i9 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i9 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i9 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static TypeSubstitutor m2794b(List<TypeParameterDescriptor> list, TypeSubstitution3 typeSubstitution3, DeclarationDescriptor declarationDescriptor, List<TypeParameterDescriptor> list2) {
        if (list == null) {
            m2793a(0);
        }
        if (typeSubstitution3 == null) {
            m2793a(1);
        }
        if (declarationDescriptor == null) {
            m2793a(2);
        }
        if (list2 == null) {
            m2793a(3);
        }
        TypeSubstitutor typeSubstitutorM2795c = m2795c(list, typeSubstitution3, declarationDescriptor, list2, null);
        if (typeSubstitutorM2795c != null) {
            return typeSubstitutorM2795c;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX INFO: renamed from: c */
    public static TypeSubstitutor m2795c(List<TypeParameterDescriptor> list, TypeSubstitution3 typeSubstitution3, DeclarationDescriptor declarationDescriptor, List<TypeParameterDescriptor> list2, boolean[] zArr) {
        if (list == null) {
            m2793a(5);
        }
        if (typeSubstitution3 == null) {
            m2793a(6);
        }
        if (declarationDescriptor == null) {
            m2793a(7);
        }
        if (list2 == null) {
            m2793a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int i9 = 0;
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            TypeParameterDescriptorImpl typeParameterDescriptorImplM6673M0 = TypeParameterDescriptorImpl.m6673M0(declarationDescriptor, typeParameterDescriptor.getAnnotations(), typeParameterDescriptor.mo5791B(), typeParameterDescriptor.mo5795m(), typeParameterDescriptor.getName(), i9, SourceElement.f5097a, typeParameterDescriptor.mo5792e0());
            map.put(typeParameterDescriptor.mo1811h(), new TypeProjectionImpl(typeParameterDescriptorImplM6673M0.mo1936r()));
            map2.put(typeParameterDescriptor, typeParameterDescriptorImplM6673M0);
            list2.add(typeParameterDescriptorImplM6673M0);
            i9++;
        }
        TypeSubstitution2 typeSubstitution2M2715j = TypeSubstitution2.m2715j(map);
        TypeSubstitutor typeSubstitutorM2768h = TypeSubstitutor.m2768h(typeSubstitution3, typeSubstitution2M2715j);
        TypeSubstitutor typeSubstitutorM2768h2 = TypeSubstitutor.m2768h(typeSubstitution3.m2747h(), typeSubstitution2M2715j);
        for (TypeParameterDescriptor typeParameterDescriptor2 : list) {
            TypeParameterDescriptorImpl typeParameterDescriptorImpl = (TypeParameterDescriptorImpl) map2.get(typeParameterDescriptor2);
            for (KotlinType2 kotlinType2 : typeParameterDescriptor2.getUpperBounds()) {
                ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1839w();
                KotlinType2 kotlinType2M2776p = (((classifierDescriptorMo1837q instanceof TypeParameterDescriptor) && TypeUtils2.m4675k((TypeParameterDescriptor) classifierDescriptorMo1837q)) ? typeSubstitutorM2768h : typeSubstitutorM2768h2).m2776p(kotlinType2, Variance.OUT_VARIANCE);
                if (kotlinType2M2776p == null) {
                    return null;
                }
                if (kotlinType2M2776p != kotlinType2 && zArr != null) {
                    zArr[0] = true;
                }
                typeParameterDescriptorImpl.m6676J0(kotlinType2M2776p);
            }
            typeParameterDescriptorImpl.m6682S0();
        }
        return typeSubstitutorM2768h;
    }
}
