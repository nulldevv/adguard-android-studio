package p019B8;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.TypeSubstitution2;
import p009A8.TypeUtils;
import p009A8.Variance;
import p069G8.CapturedTypeApproximation2;
import p098J7.DeclarationDescriptor;
import p401l8.DescriptorRenderer2;
import p423n8.CapturedTypeConstructor4;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B8.y, reason: use source file name */
/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utils3 {
    /* JADX INFO: renamed from: a */
    public static final KotlinType2 m984a(KotlinType2 kotlinType2) {
        return CapturedTypeApproximation2.m4038a(kotlinType2).m4037d();
    }

    /* JADX INFO: renamed from: b */
    public static final String m985b(TypeConstructor typeConstructor) {
        StringBuilder sb = new StringBuilder();
        m986c("type: " + typeConstructor, sb);
        m986c("hashCode: " + typeConstructor.hashCode(), sb);
        m986c("javaClass: " + typeConstructor.getClass().getCanonicalName(), sb);
        for (DeclarationDescriptor declarationDescriptorMo290r = typeConstructor.mo290r(); declarationDescriptorMo290r != null; declarationDescriptorMo290r = declarationDescriptorMo290r.mo1427b()) {
            m986c("fqName: " + DescriptorRenderer2.f37026g.mo34403q(declarationDescriptorMo290r), sb);
            m986c("javaClass: " + declarationDescriptorMo290r.getClass().getCanonicalName(), sb);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static final StringBuilder m986c(String str, StringBuilder sb) {
        Intrinsics3.m34267g(str, "<this>");
        sb.append(str);
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append('\n');
        Intrinsics3.m34266f(sb, "append(...)");
        return sb;
    }

    /* JADX INFO: renamed from: d */
    public static final KotlinType2 m987d(KotlinType2 subtype, KotlinType2 supertype, TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        Intrinsics3.m34267g(subtype, "subtype");
        Intrinsics3.m34267g(supertype, "supertype");
        Intrinsics3.m34267g(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new utils2(subtype, null));
        TypeConstructor typeConstructorMo253J0 = supertype.mo253J0();
        while (!arrayDeque.isEmpty()) {
            utils2 utils2Var = (utils2) arrayDeque.poll();
            KotlinType2 kotlinType2M968b = utils2Var.m968b();
            TypeConstructor typeConstructorMo253J1 = kotlinType2M968b.mo253J0();
            if (typeCheckingProcedureCallbacks.mo970a(typeConstructorMo253J1, typeConstructorMo253J0)) {
                boolean zMo254K0 = kotlinType2M968b.mo254K0();
                for (utils2 utils2VarM967a = utils2Var.m967a(); utils2VarM967a != null; utils2VarM967a = utils2VarM967a.m967a()) {
                    KotlinType2 kotlinType2M968b2 = utils2VarM967a.m968b();
                    List<TypeProjection> listMo251H0 = kotlinType2M968b2.mo251H0();
                    if (!(listMo251H0 instanceof Collection) || !listMo251H0.isEmpty()) {
                        Iterator<T> it = listMo251H0.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                kotlinType2M968b = TypeSubstitution2.f383c.m490a(kotlinType2M968b2).m517c().m548n(kotlinType2M968b, Variance.INVARIANT);
                                Intrinsics3.m34264d(kotlinType2M968b);
                                break;
                            }
                            Variance varianceMo344a = ((TypeProjection) it.next()).mo344a();
                            Variance variance = Variance.INVARIANT;
                            if (varianceMo344a != variance) {
                                KotlinType2 kotlinType2M548n = CapturedTypeConstructor4.m35455f(TypeSubstitution2.f383c.m490a(kotlinType2M968b2), false, 1, null).m517c().m548n(kotlinType2M968b, variance);
                                Intrinsics3.m34266f(kotlinType2M548n, "safeSubstitute(...)");
                                kotlinType2M968b = m984a(kotlinType2M548n);
                                break;
                            }
                        }
                    } else {
                        kotlinType2M968b = TypeSubstitution2.f383c.m490a(kotlinType2M968b2).m517c().m548n(kotlinType2M968b, Variance.INVARIANT);
                        Intrinsics3.m34264d(kotlinType2M968b);
                        break;
                    }
                    zMo254K0 = zMo254K0 || kotlinType2M968b2.mo254K0();
                }
                TypeConstructor typeConstructorMo253J2 = kotlinType2M968b.mo253J0();
                if (typeCheckingProcedureCallbacks.mo970a(typeConstructorMo253J2, typeConstructorMo253J0)) {
                    return TypeUtils.m584p(kotlinType2M968b, zMo254K0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + m985b(typeConstructorMo253J2) + ", \n\nsupertype: " + m985b(typeConstructorMo253J0) + " \n" + typeCheckingProcedureCallbacks.mo970a(typeConstructorMo253J2, typeConstructorMo253J0));
            }
            for (KotlinType2 kotlinType2 : typeConstructorMo253J1.mo288p()) {
                Intrinsics3.m34264d(kotlinType2);
                arrayDeque.add(new utils2(kotlinType2, utils2Var));
            }
        }
        return null;
    }
}
