package p009A8;

import java.util.HashMap;
import java.util.List;
import p059F8.TypeUtils2;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p128M7.TypeParameterDescriptorImpl;

/* JADX INFO: renamed from: A8.t, reason: use source file name */
/* JADX INFO: compiled from: DescriptorSubstitutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class DescriptorSubstitutor {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m566a(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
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
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static TypeSubstitutor m567b(List<TypeParameterDescriptor> list, TypeSubstitution3 typeSubstitution3, DeclarationDescriptor declarationDescriptor, List<TypeParameterDescriptor> list2) {
        if (list == null) {
            m566a(0);
        }
        if (typeSubstitution3 == null) {
            m566a(1);
        }
        if (declarationDescriptor == null) {
            m566a(2);
        }
        if (list2 == null) {
            m566a(3);
        }
        TypeSubstitutor typeSubstitutorM568c = m568c(list, typeSubstitution3, declarationDescriptor, list2, null);
        if (typeSubstitutorM568c != null) {
            return typeSubstitutorM568c;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX INFO: renamed from: c */
    public static TypeSubstitutor m568c(List<TypeParameterDescriptor> list, TypeSubstitution3 typeSubstitution3, DeclarationDescriptor declarationDescriptor, List<TypeParameterDescriptor> list2, boolean[] zArr) {
        if (list == null) {
            m566a(5);
        }
        if (typeSubstitution3 == null) {
            m566a(6);
        }
        if (declarationDescriptor == null) {
            m566a(7);
        }
        if (list2 == null) {
            m566a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int i10 = 0;
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            TypeParameterDescriptorImpl typeParameterDescriptorImplM7976N0 = TypeParameterDescriptorImpl.m7976N0(declarationDescriptor, typeParameterDescriptor.getAnnotations(), typeParameterDescriptor.mo6907D(), typeParameterDescriptor.mo6911n(), typeParameterDescriptor.getName(), i10, SourceElement.f5860a, typeParameterDescriptor.mo6908b0());
            map.put(typeParameterDescriptor.mo4437h(), new TypeProjectionImpl(typeParameterDescriptorImplM7976N0.mo6912r()));
            map2.put(typeParameterDescriptor, typeParameterDescriptorImplM7976N0);
            list2.add(typeParameterDescriptorImplM7976N0);
            i10++;
        }
        TypeSubstitution2 typeSubstitution2M488j = TypeSubstitution2.m488j(map);
        TypeSubstitutor typeSubstitutorM541h = TypeSubstitutor.m541h(typeSubstitution3, typeSubstitution2M488j);
        TypeSubstitutor typeSubstitutorM541h2 = TypeSubstitutor.m541h(typeSubstitution3.m520h(), typeSubstitution2M488j);
        for (TypeParameterDescriptor typeParameterDescriptor2 : list) {
            TypeParameterDescriptorImpl typeParameterDescriptorImpl = (TypeParameterDescriptorImpl) map2.get(typeParameterDescriptor2);
            for (KotlinType2 kotlinType2 : typeParameterDescriptor2.getUpperBounds()) {
                ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
                KotlinType2 kotlinType2M549p = (((classifierDescriptorMo290r instanceof TypeParameterDescriptor) && TypeUtils2.m3304k((TypeParameterDescriptor) classifierDescriptorMo290r)) ? typeSubstitutorM541h : typeSubstitutorM541h2).m549p(kotlinType2, Variance.OUT_VARIANCE);
                if (kotlinType2M549p == null) {
                    return null;
                }
                if (kotlinType2M549p != kotlinType2 && zArr != null) {
                    zArr[0] = true;
                }
                typeParameterDescriptorImpl.m7980J0(kotlinType2M549p);
            }
            typeParameterDescriptorImpl.m7986S0();
        }
        return typeSubstitutorM541h;
    }
}
