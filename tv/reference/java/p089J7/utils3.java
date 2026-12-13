package p089J7;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.TypeSubstitution2;
import p080I7.TypeUtils;
import p080I7.Variance;
import p134O7.CapturedTypeApproximation2;
import p160R6.DeclarationDescriptor;
import p447t7.DescriptorRenderer2;
import p467v7.CapturedTypeConstructor4;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J7.y, reason: use source file name */
/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utils3 {
    /* JADX INFO: renamed from: a */
    public static final KotlinType2 m3170a(KotlinType2 kotlinType2) {
        return CapturedTypeApproximation2.m4979a(kotlinType2).m4978d();
    }

    /* JADX INFO: renamed from: b */
    public static final String m3171b(TypeConstructor typeConstructor) {
        StringBuilder sb = new StringBuilder();
        m3172c("type: " + typeConstructor, sb);
        m3172c("hashCode: " + typeConstructor.hashCode(), sb);
        m3172c("javaClass: " + typeConstructor.getClass().getCanonicalName(), sb);
        for (DeclarationDescriptor declarationDescriptorMo1837q = typeConstructor.mo1837q(); declarationDescriptorMo1837q != null; declarationDescriptorMo1837q = declarationDescriptorMo1837q.mo1806b()) {
            m3172c("fqName: " + DescriptorRenderer2.f20820g.mo24802q(declarationDescriptorMo1837q), sb);
            m3172c("javaClass: " + declarationDescriptorMo1837q.getClass().getCanonicalName(), sb);
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static final StringBuilder m3172c(String str, StringBuilder sb) {
        Intrinsics.m19859f(str, "<this>");
        sb.append(str);
        Intrinsics.m19858e(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m19858e(sb, "append(...)");
        return sb;
    }

    /* JADX INFO: renamed from: d */
    public static final KotlinType2 m3173d(KotlinType2 subtype, KotlinType2 supertype, TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        Intrinsics.m19859f(subtype, "subtype");
        Intrinsics.m19859f(supertype, "supertype");
        Intrinsics.m19859f(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new utils2(subtype, null));
        TypeConstructor typeConstructorMo2485J0 = supertype.mo2485J0();
        while (!arrayDeque.isEmpty()) {
            utils2 utils2Var = (utils2) arrayDeque.poll();
            KotlinType2 kotlinType2M3154b = utils2Var.m3154b();
            TypeConstructor typeConstructorMo2485J1 = kotlinType2M3154b.mo2485J0();
            if (typeCheckingProcedureCallbacks.mo3156a(typeConstructorMo2485J1, typeConstructorMo2485J0)) {
                boolean zMo2486K0 = kotlinType2M3154b.mo2486K0();
                for (utils2 utils2VarM3153a = utils2Var.m3153a(); utils2VarM3153a != null; utils2VarM3153a = utils2VarM3153a.m3153a()) {
                    KotlinType2 kotlinType2M3154b2 = utils2VarM3153a.m3154b();
                    List<TypeProjection> listMo2483H0 = kotlinType2M3154b2.mo2483H0();
                    if (!(listMo2483H0 instanceof Collection) || !listMo2483H0.isEmpty()) {
                        Iterator<T> it = listMo2483H0.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                kotlinType2M3154b = TypeSubstitution2.f2300c.m2717a(kotlinType2M3154b2).m2744c().m2775n(kotlinType2M3154b, Variance.INVARIANT);
                                Intrinsics.m19856c(kotlinType2M3154b);
                                break;
                            }
                            Variance varianceMo2574a = ((TypeProjection) it.next()).mo2574a();
                            Variance variance = Variance.INVARIANT;
                            if (varianceMo2574a != variance) {
                                KotlinType2 kotlinType2M2775n = CapturedTypeConstructor4.m25480f(TypeSubstitution2.f2300c.m2717a(kotlinType2M3154b2), false, 1, null).m2744c().m2775n(kotlinType2M3154b, variance);
                                Intrinsics.m19858e(kotlinType2M2775n, "safeSubstitute(...)");
                                kotlinType2M3154b = m3170a(kotlinType2M2775n);
                                break;
                            }
                        }
                    } else {
                        kotlinType2M3154b = TypeSubstitution2.f2300c.m2717a(kotlinType2M3154b2).m2744c().m2775n(kotlinType2M3154b, Variance.INVARIANT);
                        Intrinsics.m19856c(kotlinType2M3154b);
                        break;
                    }
                    zMo2486K0 = zMo2486K0 || kotlinType2M3154b2.mo2486K0();
                }
                TypeConstructor typeConstructorMo2485J2 = kotlinType2M3154b.mo2485J0();
                if (typeCheckingProcedureCallbacks.mo3156a(typeConstructorMo2485J2, typeConstructorMo2485J0)) {
                    return TypeUtils.m2811p(kotlinType2M3154b, zMo2486K0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + m3171b(typeConstructorMo2485J2) + ", \n\nsupertype: " + m3171b(typeConstructorMo2485J0) + " \n" + typeCheckingProcedureCallbacks.mo3156a(typeConstructorMo2485J2, typeConstructorMo2485J0));
            }
            for (KotlinType2 kotlinType2 : typeConstructorMo2485J1.mo2520o()) {
                Intrinsics.m19856c(kotlinType2);
                arrayDeque.add(new utils2(kotlinType2, utils2Var));
            }
        }
        return null;
    }
}
